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

//import com.trainbook.model.UserBean;

@SuppressWarnings("serial")
@Controller
@RequestMapping("/changeuserpassword")
public class ChangeUserPasswordController {
	@GetMapping
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		res.setContentType("text/html");
		PrintWriter pw = TrainUtil.getResponseWriter(res);
		TrainUtil.validateUserAuthorization(req, UserRole.CUSTOMER);

		RequestDispatcher rd = req.getRequestDispatcher("/UserHome.html");
		rd.include(req, res);
		pw.println("<div class='tab'>" + "		<p1 class='menu'>" + "	Hello " + TrainUtil.getCurrentUserName(req)
				+ " ! Welcome to our new NITRTC Website" + "		</p1>" + "	</div>");
		pw.println("<div class='main'><p1 class='menu'><a href='viewuserprofile'>View Profile</a></p1>&nbsp;"
				+ "<p1 class='menu'><a href='edituserprofile'>Edit Profile</a></p1>&nbsp;"
				+ "<p1 class='menu'><a href='changeuserpassword'>Change Password</a></p1>" + "</div>");
		pw.println("<div class='tab'>Password Change</div>");
		pw.println("<div class='tab'>" + "<table><form action='changeuserpwd' method='post'>"
				+ "<tr><td>User Name :</td><td><input type='text' name='username' placeholder='Enter Your MailId'></td></tr>"
				+ "<tr><td>Old Password :</td><td><input type='password' name='oldpassword'></td></tr>"
				+ "<tr><td>New Password :</td><td><input type='password' name='newpassword'></td></tr>"
				+ "<tr><td></td><td><input type='submit' name='submit' value='Change Password'></td></tr>"
				+ "</form></table>" + "</div>");

	}

}
