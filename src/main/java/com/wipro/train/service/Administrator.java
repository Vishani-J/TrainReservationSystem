package com.wipro.train.service;

import com.wipro.train.bean.TrainReservationBean;
import com.wipro.train.dao.TrainReservationDAO;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Administrator {

    private TrainReservationDAO dao = new TrainReservationDAO();

   
    public String generateRecordID(String passengerName, Date travelDate) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
            String datePart = sdf.format(travelDate);
            String namePart = passengerName.substring(0, Math.min(2, passengerName.length())).toUpperCase();
            return datePart + namePart + System.currentTimeMillis();
        } catch (Exception e) {
            System.out.println("generateRecordID ERROR: " + e.getMessage());
            e.printStackTrace();
          
            return "R" + System.currentTimeMillis();
        }
    }


    public String addRecord(TrainReservationBean bean) {
        try {
            return dao.createRecord(bean);
        } catch (Exception e) {
            System.out.println("Administrator addRecord ERROR: " + e.getMessage());
            e.printStackTrace();
            return "FAIL";
        }
    }

    
    public TrainReservationBean viewRecord(String passengerName, Date travelDate) {
        try {
            return dao.fetchRecord(passengerName, travelDate);
        } catch (Exception e) {
            System.out.println("Administrator viewRecord ERROR: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    
    public List<TrainReservationBean> viewAllRecords() {
        try {
            return dao.fetchAllRecords();
        } catch (Exception e) {
            System.out.println("Administrator viewAllRecords ERROR: " + e.getMessage());
            e.printStackTrace();
            return List.of();
        }
    }
}