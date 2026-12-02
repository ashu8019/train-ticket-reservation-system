package com.trainbook.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.trainbook.constants.UserRole;
import com.trainbook.util.TrainUtil;

@Controller
@RequestMapping("/booktrainfwd")
public class BookTrainPageController {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@GetMapping
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		res.setContentType("text/html");
		TrainUtil.validateUserAuthorization(req, UserRole.CUSTOMER);
		
		RequestDispatcher rd = req.getRequestDispatcher("/BookTrains.html");
		rd.forward(req, res);

	}

}
