<%@ page language="java" import="java.util.List, com.wipro.train.bean.TrainReservationBean" %>
<html>
<head><title>All Reservations</title></head>
<body>
    <h2>All Reservations</h2>
    <%
        String message = (String) request.getAttribute("message");
        List<TrainReservationBean> list = (List<TrainReservationBean>) request.getAttribute("trainList");
        if (message != null) {
    %>
        <p><%= message %></p>
    <%
        } else if (list != null) {
            for (TrainReservationBean bean : list) {
    %>
        <hr>
        <p>Record ID: <%= bean.getRecordId() %></p>
        <p>Passenger Name: <%= bean.getPassengerName() %></p>
        <p>Train Number: <%= bean.getTrainNumber() %></p>
        <p>Travel Date: <%= bean.getTravelDate() %></p>
        <p>Seat No: <%= bean.getSeatNo() %></p>
        <p>Ticket No: <%= bean.getTicketNo() %></p>
        <p>Remarks: <%= bean.getRemarks() %></p>
    <%
            }
        }
    %>
</body>
</html>