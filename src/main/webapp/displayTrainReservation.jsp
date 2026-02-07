<%@ page language="java" import="com.wipro.train.bean.TrainReservationBean" %>
<html>
<head><title>Reservation Details</title></head>
<body>
    <h2>Reservation Details</h2>
    <%
        String message = (String) request.getAttribute("message");
        TrainReservationBean bean = (TrainReservationBean) request.getAttribute("trainBean");
        if (message != null) {
    %>
        <p><%= message %></p>
    <%
        } else if (bean != null) {
    %>
        <p>Record ID: <%= bean.getRecordId() %></p>
        <p>Passenger Name: <%= bean.getPassengerName() %></p>
        <p>Train Number: <%= bean.getTrainNumber() %></p>
        <p>Travel Date: <%= bean.getTravelDate() %></p>
        <p>Seat No: <%= bean.getSeatNo() %></p>
        <p>Ticket No: <%= bean.getTicketNo() %></p>
        <p>Remarks: <%= bean.getRemarks() %></p>
    <%
        }
    %>
</body>
</html>