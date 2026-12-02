package com.trainbook.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.util.HtmlUtils;

import com.trainbook.model.TrainException;
import com.trainbook.util.TrainUtil;

@ControllerAdvice
public class TrainExceptionHandler {

	@ExceptionHandler(TrainException.class)
	public void handleTrainException(TrainException exception, HttpServletRequest request,
			HttpServletResponse response) throws IOException, ServletException {
		int statusCode = exception.getStatusCode();

		boolean sessionExpired = statusCode == HttpServletResponse.SC_UNAUTHORIZED;
		if (sessionExpired) {
			response.sendRedirect(request.getContextPath() + "/UserLogin.html");
			return;
		}

		response.setStatus(statusCode);
		response.setContentType("text/html;charset=UTF-8");
		request.getRequestDispatcher("/error.html").include(request, response);

		PrintWriter writer = TrainUtil.getResponseWriter(response);
		writer.println("<div style='margin-top:20%; text-align:center;'>"
				+ "<p class='menu' style='color:red'>" + HtmlUtils.htmlEscape(exception.getErrorCode())
				+ "</p><br><p class='menu'>" + HtmlUtils.htmlEscape(exception.getMessage()) + "</p></div>");
	}
}
