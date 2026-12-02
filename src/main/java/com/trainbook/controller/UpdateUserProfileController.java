package com.trainbook.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.trainbook.model.TrainException;
import com.trainbook.model.UserBean;
import com.trainbook.constants.UserRole;
import com.trainbook.service.UserService;
import com.trainbook.service.impl.UserServiceImpl;
import com.trainbook.util.TrainUtil;

@SuppressWarnings("serial")
@Controller
@RequestMapping("/updateuserprofile")
public class UpdateUserProfileController {
	private UserService userService = new UserServiceImpl(UserRole.CUSTOMER);

	@PostMapping
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		res.setContentType("text/html");
		PrintWriter pw = TrainUtil.getResponseWriter(res);

		TrainUtil.validateUserAuthorization(req, UserRole.CUSTOMER);

		UserBean ub = TrainUtil.getCurrentCustomer(req);

		String fName = req.getParameter("firstname");
		String lName = req.getParameter("lastname");
		String addR = req.getParameter("address");
		long phNo = Long.parseLong(req.getParameter("phone"));
		String mailId = req.getParameter("mail");

		ub.setFName(fName);
		ub.setLName(lName);
		ub.setAddr(addR);
		ub.setPhNo(phNo);
		ub.setMailId(mailId);

		try {
			String message = userService.updateUser(ub);
			if ("SUCCESS".equalsIgnoreCase(message)) {

				RequestDispatcher rd = req.getRequestDispatcher("/UserHome.html");
				rd.include(req, res);
				pw.println("<div class='tab'>" + "		<p1 class='menu'>" + "	Hello " + ub.getFName()
						+ " ! Welcome to our new NITRTC Website" + "		</p1>" + "	</div>");
				pw.println("<div class='main'><p1 class='menu'><a href='viewuserprofile'>view Profile</a></p1>"
						+ "<p1 class='menu'><a href='edituserprofile'>Edit Profile</a></p1>"
						+ "<p1 class='menu'><a href='changeuserpassword'>Change Password</a></p1>" + "</div>");
				pw.println("<div class='tab'>Your Profile has Been Successfully Updated</div>");
			} else {
				RequestDispatcher rd = req.getRequestDispatcher("/UserHome.html");
				rd.include(req, res);
				pw.println("<div class='main'><p1 class='menu'><a href='viewuserprofile'>view Profile</a></p1>"
						+ "<p1 class='menu'><a href='edituserprofile'>Edit Profile</a></p1>"
						+ "<p1 class='menu'><a href='changeuserpassword'>Change Password</a></p1>" + "</div>");
				pw.println("<div class='tab'>Please Enter the valid Information</div>");
			}
		} catch (Exception e) {
			throw new TrainException(422, this.getClass().getName() + "_FAILED", e.getMessage());

		}

	}

}
