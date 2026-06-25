<html>
<head>
<title>View Schedule</title>
</head>

<body>

<form action="MainServlet" method="post">

<table>

<tr>
<td>Enter Source</td>
<td>
<input type="text" name="source">
</td>
</tr>

<tr>
<td>Enter Destination</td>
<td>
<input type="text" name="destination">
</td>
</tr>

</table>

<input type="hidden"
       name="operation"
       value="viewSchedule">

<input type="submit"
       value="Search Schedule">

</form>

</body>
</html>