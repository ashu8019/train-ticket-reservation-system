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

import com.trainbook.constants.ResponseCode;
import com.trainbook.constants.UserRole;
import com.trainbook.util.TrainUtil;

@Controller
@RequestMapping("/userlogin")
public class UserLoginController {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@PostMapping
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		res.setContentType("text/html");
		String uName = req.getParameter("uname");
		String pWord = req.getParameter("pword");

		String responseMsg = TrainUtil.login(req, res, UserRole.CUSTOMER, uName, pWord);
		if (ResponseCode.SUCCESS.toString().equalsIgnoreCase(responseMsg)) {
			res.sendRedirect(req.getContextPath() + "/userhome");
			return;
		} else {
			PrintWriter pw = TrainUtil.getResponseWriter(res);
			RequestDispatcher rd = req.getRequestDispatcher("/UserLogin.html");
			rd.include(req, res);
			pw.println("<div class='tab'><p1 class='menu'>" + responseMsg + "</p1></div>");
		}

	}

}
