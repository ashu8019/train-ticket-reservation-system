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
import com.trainbook.constants.ResponseCode;
import com.trainbook.constants.UserRole;
import com.trainbook.service.TrainService;
import com.trainbook.service.impl.TrainServiceImpl;
import com.trainbook.util.TrainUtil;

@Controller
@RequestMapping("/admincancletrain")
public class AdminCancelTrainController {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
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
		TrainUtil.validateUserAuthorization(req, UserRole.ADMIN);
		try {
			String trainNo = req.getParameter("trainno");
			String message = trainService.deleteTrainById(trainNo);
			if (ResponseCode.SUCCESS.toString().equalsIgnoreCase(message)) {
				RequestDispatcher rd = req.getRequestDispatcher("/CancleTrain.html");
				rd.include(req, res);
				pw.println("<div class='main'><p1 class='menu'>Train number " + trainNo
						+ " has been Deleted Successfully.</p1></div>");
			} else {
				RequestDispatcher rd = req.getRequestDispatcher("/CancleTrain.html");
				rd.include(req, res);
				pw.println("<div class='tab'><p1 class='menu'>Train No." + trainNo + " is Not Available !</p1></div>");
			}
		} catch (Exception e) {
			throw new TrainException(422, this.getClass().getName() + "_FAILED", e.getMessage());
		}

	}

}
