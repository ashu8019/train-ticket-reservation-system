package com.trainbook.util;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpServletResponse;

import com.trainbook.model.TrainException;
import com.trainbook.model.UserBean;
import com.trainbook.constants.ResponseCode;
import com.trainbook.constants.UserRole;
import com.trainbook.service.UserService;
import com.trainbook.service.impl.UserServiceImpl;

public class TrainUtil {

	public static PrintWriter getResponseWriter(HttpServletResponse response) throws IOException {
		response.setCharacterEncoding(StandardCharsets.UTF_8.name());
		return new PrintWriter(response.getOutputStream(), true, StandardCharsets.UTF_8);
	}

	public static Optional<String> readCookie(HttpServletRequest request, String key) {
		Cookie[] cookies = request.getCookies();
		if (cookies == null) {
			return Optional.empty();
		}
		return Arrays.stream(cookies).filter(c -> key.equals(c.getName())).map(Cookie::getValue).findAny();
	}

	public static String login(HttpServletRequest request, HttpServletResponse response, UserRole userRole,
			String username, String password) {
		UserService userService = new UserServiceImpl(userRole);
		String responseCode = ResponseCode.UNAUTHORIZED.toString();
		try {
			UserBean user = userService.loginUser(username, password);

			// Add the user details to the ServletContext with key as role name
			request.getServletContext().setAttribute(userRole.toString(), user);

			HttpSession session = request.getSession();
			session.setAttribute("uName", user.getFName());
			session.setAttribute("mailid", user.getMailId());

			String sessionCookieName = "sessionIdFor" + userRole;
			String sessionId = UUID.randomUUID().toString();
			session.setAttribute(sessionCookieName, sessionId);
			Cookie cookie = new Cookie(sessionCookieName, sessionId);

			// set the max age for the cookie
			cookie.setMaxAge(600); // Expires after 10 MIN

			// add the cookie to the response
			response.addCookie(cookie);

			// set the responseCode to success
			responseCode = ResponseCode.SUCCESS.toString();

		} catch (TrainException e) {
			responseCode += " : " + e.getMessage();
		}

		return responseCode;
	}

	public static boolean isLoggedIn(HttpServletRequest request, UserRole userRole) {
		String sessionCookieName = "sessionIdFor" + userRole;
		Optional<String> sessionId = readCookie(request, sessionCookieName);
		HttpSession session = request.getSession(false);
		return sessionId.isPresent() && session != null
				&& sessionId.get().equals(session.getAttribute(sessionCookieName));
	}

	public static void validateUserAuthorization(HttpServletRequest request, UserRole userRole) throws TrainException {
		if (!isLoggedIn(request, userRole)) {
			throw new TrainException(ResponseCode.SESSION_EXPIRED);
		}
	}

	public static boolean logout(HttpServletRequest request, HttpServletResponse response) {
		HttpSession session = request.getSession(false);
		if (session != null) {
			session.invalidate();
		}

		// Set the max age to 0 for the admin and customer cookies
		Cookie cookie = new Cookie("sessionIdFor" + UserRole.ADMIN.toString(), UUID.randomUUID().toString());
		cookie.setMaxAge(0);

		Cookie cookie2 = new Cookie("sessionIdFor" + UserRole.CUSTOMER.toString(), UUID.randomUUID().toString());
		cookie2.setMaxAge(0);

		response.addCookie(cookie);
		response.addCookie(cookie2);

		return true;
	}

	public static String getCurrentUserName(HttpServletRequest req) {
		HttpSession session = req.getSession(false);
		return session == null ? null : (String) session.getAttribute("uName");
	}

	public static String getCurrentUserEmail(HttpServletRequest req) {
		HttpSession session = req.getSession(false);
		return session == null ? null : (String) session.getAttribute("mailid");
	}

	public static UserBean getCurrentCustomer(HttpServletRequest req) {
		return (UserBean) req.getServletContext().getAttribute(UserRole.CUSTOMER.toString());
	}
}
