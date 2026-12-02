package com.trainbook.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.trainbook.constants.UserRole;
import com.trainbook.util.TrainUtil;

@SuppressWarnings("serial")
@Controller
@RequestMapping("/userlogout")
public class UserLogoutController {
	@GetMapping
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setContentType("text/html");
		PrintWriter pw = TrainUtil.getResponseWriter(res);

		if (TrainUtil.isLoggedIn(req, UserRole.CUSTOMER)) {
			TrainUtil.logout(req, res);
			RequestDispatcher rd = req.getRequestDispatcher("/UserLogin.html");
			rd.include(req, res);
			pw.println("<div class='tab'><p1 class='menu'>You have been successfully logged out !</p1></div>");
		} else {
			TrainUtil.logout(req, res);
			RequestDispatcher rd = req.getRequestDispatcher("/UserLogin.html");
			rd.include(req, res);

			pw.println("<div class='tab'><p1 class='menu'>You are Already Logged Out !</p1></div>");
		}
	}
}
