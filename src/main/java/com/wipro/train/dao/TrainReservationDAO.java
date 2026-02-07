package com.wipro.train.dao;

import com.wipro.train.bean.TrainReservationBean;
import com.wipro.train.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TrainReservationDAO {


    public String createRecord(TrainReservationBean trainBean) {
        String status = "FAIL";
        Connection con = null;
        PreparedStatement ps = null;
        try {
            con = DBUtil.getDBConnection();
            String sql = "INSERT INTO TRAINRES_TB (record_id, passenger_name, train_number, travel_date, seat_no, ticket_no, remarks) VALUES (?,?,?,?,?,?,?)";
            ps = con.prepareStatement(sql);
            ps.setString(1, trainBean.getRecordId());
            ps.setString(2, trainBean.getPassengerName());
            ps.setString(3, trainBean.getTrainNumber());
            ps.setDate(4, new java.sql.Date(trainBean.getTravelDate().getTime()));
            ps.setString(5, trainBean.getSeatNo());
            ps.setString(6, trainBean.getTicketNo());
            ps.setString(7, trainBean.getRemarks());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                status = "SUCCESS";
            } else {
                System.out.println("createRecord WARN: executeUpdate affected 0 rows.");
            }
        } catch (SQLException e) {
            System.out.println("SQL ERROR in createRecord: " + e.getMessage());
            e.printStackTrace();
            status = "FAIL";
        } catch (Exception e) {
            System.out.println("createRecord ERROR: " + e.getMessage());
            e.printStackTrace();
            status = "FAIL";
        } finally {
            try { if (ps != null) ps.close(); if (con != null) con.close(); } catch (Exception ignored) {}
        }
        return status;
    }

 
    public TrainReservationBean fetchRecord(String passengerName, java.util.Date travelDate) {
        TrainReservationBean bean = null;
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            con = DBUtil.getDBConnection();
            String sql = "SELECT * FROM TRAINRES_TB WHERE passenger_name=? AND travel_date=?";
            ps = con.prepareStatement(sql);
            ps.setString(1, passengerName);
            ps.setDate(2, new java.sql.Date(travelDate.getTime()));
            rs = ps.executeQuery();
            if (rs.next()) {
                bean = new TrainReservationBean();
                bean.setRecordId(rs.getString("record_id"));
                bean.setPassengerName(rs.getString("passenger_name"));
                bean.setTrainNumber(rs.getString("train_number"));
                bean.setTravelDate(rs.getDate("travel_date"));
                bean.setSeatNo(rs.getString("seat_no"));
                bean.setTicketNo(rs.getString("ticket_no"));
                bean.setRemarks(rs.getString("remarks"));
            }
        } catch (Exception e) {
            System.out.println("fetchRecord ERROR: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); if (ps != null) ps.close(); if (con != null) con.close(); } catch (Exception ignored) {}
        }
        return bean;
    }


    public List<TrainReservationBean> fetchAllRecords() {
        List<TrainReservationBean> list = new ArrayList<>();
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            con = DBUtil.getDBConnection();
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM TRAINRES_TB");
            while (rs.next()) {
                TrainReservationBean bean = new TrainReservationBean();
                bean.setRecordId(rs.getString("record_id"));
                bean.setPassengerName(rs.getString("passenger_name"));
                bean.setTrainNumber(rs.getString("train_number"));
                bean.setTravelDate(rs.getDate("travel_date"));
                bean.setSeatNo(rs.getString("seat_no"));
                bean.setTicketNo(rs.getString("ticket_no"));
                bean.setRemarks(rs.getString("remarks"));
                list.add(bean);
            }
        } catch (Exception e) {
            System.out.println("fetchAllRecords ERROR: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); if (st != null) st.close(); if (con != null) con.close(); } catch (Exception ignored) {}
        }
        return list;
    }
}