<%@ page language="java" %>
<html>
<head><title>View Train Reservation</title></head>
<body>
    <h2>View Train Reservation</h2>
    <form action="MainServlet" method="post">
        <input type="hidden" name="operation" value="viewRecord">
        Passenger Name: <input type="text" name="passengerName"><br>
        Travel Date: <input type="date" name="travelDate"><br>
        <input type="submit" value="Search">
    </form>
</body>
</html>