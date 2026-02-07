<%@ page language="java" %>
<html>
<head><title>View All Reservations</title></head>
<body>
    <h2>View All Reservations</h2>
    <form action="MainServlet" method="post">
        <input type="hidden" name="operation" value="viewAllRecords">
        <input type="submit" value="Show All">
    </form>
</body>
</html>