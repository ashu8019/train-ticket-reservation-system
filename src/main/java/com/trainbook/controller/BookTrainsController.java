package com.trainbook.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.trainbook.model.HistoryBean;
import com.trainbook.model.TrainBean;
import com.trainbook.model.TrainException;
import com.trainbook.constants.ResponseCode;
import com.trainbook.constants.UserRole;
import com.trainbook.service.BookingService;
import com.trainbook.service.TrainService;
import com.trainbook.service.impl.BookingServiceImpl;
import com.trainbook.service.impl.TrainServiceImpl;
import com.trainbook.util.TrainUtil;

@SuppressWarnings("serial")
@Controller
@RequestMapping("/booktrains")
public class BookTrainsController {

	private TrainService trainService = new TrainServiceImpl();
	private BookingService bookingService = new BookingServiceImpl();

	@PostMapping
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		PrintWriter pw = TrainUtil.getResponseWriter(res);
		res.setContentType("text/html");
		TrainUtil.validateUserAuthorization(req, UserRole.CUSTOMER);

		RequestDispatcher rd = req.getRequestDispatcher("/UserHome.html");
		rd.include(req, res);

		HttpSession session = req.getSession();

		try {
			String seatsValue = getBookingValue(req, session, "seats");
			String trainNo = getBookingValue(req, session, "trainnumber");
			String journeyDate = getBookingValue(req, session, "journeydate");
			String seatClass = getBookingValue(req, session, "class");

			if (seatsValue == null || trainNo == null || trainNo.isBlank()) {
				throw new TrainException("Booking details are missing. Please select a train and try again.");
			}

			int seat;
			try {
				seat = Integer.parseInt(seatsValue);
			} catch (NumberFormatException e) {
				throw new TrainException("The number of seats must be a whole number.");
			}
			if (seat <= 0) {
				throw new TrainException("The number of seats must be greater than zero.");
			}
			if (journeyDate == null || journeyDate.isBlank()) {
				journeyDate = LocalDate.now().toString();
			}
			if (seatClass == null || seatClass.isBlank()) {
				seatClass = "General";
			}

			String userMailId = TrainUtil.getCurrentUserEmail(req);

			LocalDate travelDate = LocalDate.parse(journeyDate);
			String displayDate = travelDate.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH));

			TrainBean train = trainService.getTrainById(trainNo);

			if (train != null) {
				int avail = train.getSeats();
				if (seat > avail) {
					pw.println("<div class='tab'><p1 class='menu red'>Only " + avail
							+ " Seats are Available in this Train!</p1></div>");

				} else if (seat <= avail) {
					avail = avail - seat;
					train.setSeats(avail);
					String responseCode = trainService.updateTrain(train);
					if (ResponseCode.SUCCESS.toString().equalsIgnoreCase(responseCode)) {

						HistoryBean bookingDetails = new HistoryBean();
						Double totalAmount = train.getFare() * seat;
						bookingDetails.setAmount(totalAmount);
						bookingDetails.setFrom_stn(train.getFrom_stn());
						bookingDetails.setTo_stn(train.getTo_stn());
						bookingDetails.setTr_no(trainNo);
						bookingDetails.setSeats(seat);
						bookingDetails.setMailId(userMailId);
						bookingDetails.setDate(travelDate.toString());

						HistoryBean transaction = bookingService.createHistory(bookingDetails);
						pw.println("<div class='tab'><p class='menu green'>" + seat
								+ " Seats Booked Successfully!<br/><br/> Your Transaction Id is: "
								+ transaction.getTransId() + "</p>" + "</div>");
						pw.println("<div class='tab'>" + "<p class='menu'>" + "<table>"
								+ "<tr><td>PNR No: </td><td colspan='3' style='color:blue;'>" + transaction.getTransId()
								+ "</td></tr><tr><td>Train Name: </td><td>" + train.getTr_name()
								+ "</td><td>Train No: </td><td>" + transaction.getTr_no()
								+ "</td></tr><tr><td>Booked From: </td><td>" + transaction.getFrom_stn()
								+ "</td><td>To Station: </td><td>" + transaction.getTo_stn() + "</td></tr>"
								+ "<tr><td>Date Of Journey:</td><td>" + displayDate
								+ "</td><td>Time(HH:MM):</td><td>11:23</td></tr><tr><td>Passangers: </td><td>"
								+ transaction.getSeats() + "</td><td>Class: </td><td>" + seatClass + "</td></tr>"
								+ "<tr><td>Booking Status: </td><td style='color:green;'>CNF/S10/35</td><td>Total Fare:</td><td>&#8377; "
								+ transaction.getAmount() + "</td></tr>" + "</table>" + "</p></div>");

					} else {
						pw.println(
								"<div class='tab'><p1 class='menu red'>Transaction Declined. Try Again !</p1></div>");

					}
				}
			} else {
				pw.println("<div class='tab'><p1 class='menu'>Invalid Train Number !</p1></div>");

			}

		} catch (TrainException e) {
			throw e;
		} catch (Exception e) {
			throw new TrainException(422, this.getClass().getName() + "_FAILED", e.getMessage());
		} finally {
			session.removeAttribute("seats");
			session.removeAttribute("trainnumber");
			session.removeAttribute("journeydate");
			session.removeAttribute("class");
		}
	}

	private String getBookingValue(HttpServletRequest req, HttpSession session, String key) {
		String requestValue = req.getParameter(key);
		if (requestValue != null && !requestValue.isBlank()) {
			return requestValue;
		}

		Object sessionValue = session.getAttribute(key);
		return sessionValue == null ? null : sessionValue.toString();
	}

}
