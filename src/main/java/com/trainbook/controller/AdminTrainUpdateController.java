package com.trainbook.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.trainbook.model.TrainBean;
import com.trainbook.model.TrainException;
import com.trainbook.service.TrainService;
import com.trainbook.service.impl.TrainServiceImpl;
import com.trainbook.util.TrainUtil;

@SuppressWarnings("serial")
@Controller
@RequestMapping("/adminupdatetrain")
public class AdminTrainUpdateController {

	private TrainService trainService = new TrainServiceImpl();

	/**
	 * 
	 * @param req
	 * @param res
	 * @throws IOException
	 * @throws ServletException
	 */
	@PostMapping
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		res.setContentType("text/html");
		PrintWriter pw = TrainUtil.getResponseWriter(res);

		try {
			String trainNo = req.getParameter("trainnumber");
			TrainBean train = trainService.getTrainById(trainNo);
			if (train != null) {
				RequestDispatcher rd = req.getRequestDispatcher("/AdminHome.html");
				rd.include(req, res);
				pw.println("<div class='tab'>Train Schedule Update</div>");
				pw.println("<div class='tab'>" + "<table><form action='updatetrainschedule' method='post'>"
						+ "<tr><td>Train No :</td><td><input type='text' name='trainno' value='" + train.getTr_no()
						+ "'></td></tr>" + "<tr><td>Train Name :</td><td><input type='text' name='trainname' value='"
						+ train.getTr_name() + "'></td></tr>"
						+ "<tr><td>From Station :</td><td><input type='text' name='fromstation' value='"
						+ train.getFrom_stn() + "'></td></tr>"
						+ "<tr><td>To Station :</td><td><input type='text' name='tostation' value='" + train.getTo_stn()
						+ "'></td></tr>"
						+ "<tr><td>Available seats:</td><td><input type='text' name='available' value='"
						+ train.getSeats() + "'></td></tr>"
						+ "<tr><td>Fare (INR) :</td><td><input type='text' name='fare' value='" + train.getFare()
						+ "'></td></tr>"
						+ "<tr><td></td><td><input type='submit' name='submit' value='Update Train Schedule'></td></tr>"
						+ "</form></table>" + "</div>");
			} else {
				RequestDispatcher rd = req.getRequestDispatcher("/AdminUpdateTrain.html");
				rd.include(req, res);
				pw.println("<div class='tab'>Train Not Available</div>");
			}
		} catch (Exception e) {
			throw new TrainException(422, this.getClass().getName() + "_FAILED", e.getMessage());

		}

	}

	@GetMapping
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		doPost(req, res);
	}

}
