package com.trainbook.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.trainbook.constants.UserRole;
import com.trainbook.model.TrainException;
import com.trainbook.util.TrainUtil;

@Controller
@RequestMapping("/payment")
public class BookTrainPaymentController {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@GetMapping
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
		TrainUtil.validateUserAuthorization(req, UserRole.CUSTOMER);
		res.sendRedirect(req.getContextPath() + "/userviewtrainfwd");
	}

	@PostMapping
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
		res.setContentType("text/html");
		TrainUtil.validateUserAuthorization(req, UserRole.CUSTOMER);

		int seat;
		try {
			seat = Integer.parseInt(req.getParameter("seats"));
		} catch (NumberFormatException e) {
			throw new TrainException("The number of seats must be a whole number.");
		}
		String trainNo = req.getParameter("trainnumber");
		String journeyDate = req.getParameter("journeydate");
		String seatClass = req.getParameter("class");
		if (seat <= 0 || trainNo == null || trainNo.isBlank() || journeyDate == null || journeyDate.isBlank()
				|| seatClass == null || seatClass.isBlank()) {
			throw new TrainException("Booking details are incomplete. Please select a train and try again.");
		}

		HttpSession session = req.getSession();
		session.setAttribute("seats", seat);
		session.setAttribute("trainnumber", trainNo);
		session.setAttribute("journeydate", journeyDate);
		session.setAttribute("class", seatClass);
		String paymentUrl = req.getContextPath() + "/Payment.html?seats=" + seat + "&trainnumber="
				+ URLEncoder.encode(trainNo, StandardCharsets.UTF_8) + "&journeydate="
				+ URLEncoder.encode(journeyDate, StandardCharsets.UTF_8) + "&class="
				+ URLEncoder.encode(seatClass, StandardCharsets.UTF_8);
		res.sendRedirect(paymentUrl);

	}
}
