package com.wipro.train.servlets;

import com.wipro.train.bean.TrainReservationBean;
import com.wipro.train.service.Administrator;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private Administrator admin = new Administrator();

   
    public String addRecord(HttpServletRequest request) {
        String passengerName = request.getParameter("passengerName");
        String trainNumber = request.getParameter("trainNumber");
        String dateStr = request.getParameter("travelDate");

        
        if (passengerName == null || passengerName.trim().isEmpty() ||
            trainNumber == null || trainNumber.trim().isEmpty() ||
            dateStr == null || dateStr.trim().isEmpty()) {
            System.out.println("Validation failed: Required fields missing");
            return "Invalid Input";   

        TrainReservationBean bean = new TrainReservationBean();
        try {
            bean.setPassengerName(passengerName);
            bean.setTrainNumber(trainNumber);

           
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date travelDate = sdf.parse(dateStr);
            bean.setTravelDate(travelDate);

            bean.setSeatNo(request.getParameter("seatNo"));
            bean.setTicketNo(request.getParameter("ticketNo"));
            bean.setRemarks(request.getParameter("remarks"));
            String recordId = admin.generateRecordID(bean.getPassengerName(), bean.getTravelDate());
            bean.setRecordId(recordId);

        } catch (Exception e) {
            System.out.println("Error in addRecord: " + e.getMessage());
            e.printStackTrace();
            return "FAIL";
        }

        String status = admin.addRecord(bean);
        System.out.println("DAO createRecord status = " + status);
        return status;
    }

    public TrainReservationBean viewRecord(HttpServletRequest request) {
        TrainReservationBean bean = null;
        try {
            String passengerName = request.getParameter("passengerName");
            String dateStr = request.getParameter("travelDate");

            if (passengerName == null || passengerName.trim().isEmpty() ||
                dateStr == null || dateStr.trim().isEmpty()) {
                System.out.println("Validation failed: Required fields missing for viewRecord");
                return null;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date travelDate = sdf.parse(dateStr);

            bean = admin.viewRecord(passengerName, travelDate);
        } catch (Exception e) {
            System.out.println("Error in viewRecord: " + e.getMessage());
            e.printStackTrace();
        }
        return bean;
    }
    public List<TrainReservationBean> viewAllRecords(HttpServletRequest request) {
        return admin.viewAllRecords();
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");
        System.out.println("MainServlet doPost triggered Operation = " + operation);

        if ("newRecord".equals(operation)) {
            String result = addRecord(request);
            System.out.println("addRecord() result = " + result);
            if ("FAIL".equals(result) || "Invalid Input".equals(result)) {
                response.sendRedirect("error.html");
            } else {
                response.sendRedirect("success.html");
            }

        } else if ("viewRecord".equals(operation)) {
            TrainReservationBean bean = viewRecord(request);
            if (bean == null) {
                request.setAttribute("message", "No matching records exist! Please try again.");
            } else {
                request.setAttribute("trainBean", bean);
            }
            RequestDispatcher rd = request.getRequestDispatcher("displayTrainReservation.jsp");
            rd.forward(request, response);

        } else if ("viewAllRecords".equals(operation)) {
            List<TrainReservationBean> list = viewAllRecords(request);
            if (list == null || list.isEmpty()) {
                request.setAttribute("message", "No records available!");
            } else {
                request.setAttribute("trainList", list);
            }
            RequestDispatcher rd = request.getRequestDispatcher("displayAllTrainReservations.jsp");
            rd.forward(request, response);

        } else {
            System.out.println("Unknown operation: " + operation);
            response.sendRedirect("error.html");
        }
    }
}