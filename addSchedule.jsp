<%@ page language="java" %>

<html>
<head>
<title>Add Schedule</title>
</head>

<body>

<h3>Enter Schedule Details</h3>

<form action="MainServlet" method="post">

<table>

<tr>
<td>Source</td>
<td><input type="text" name="source"></td>
</tr>

<tr>
<td>Destination</td>
<td><input type="text" name="destination"></td>
</tr>

<tr>
<td>Start Time</td>
<td><input type="text" name="startTime"></td>
</tr>

<tr>
<td>Arrival Time</td>
<td><input type="text" name="arrivalTime"></td>
</tr>

</table>

<input type="hidden"
       name="operation"
       value="newSchedule">

<input type="submit"
       value="Create Schedule">

</form>

</body>
</html>