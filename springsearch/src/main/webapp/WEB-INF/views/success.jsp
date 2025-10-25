<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Submission Successful</title>
</head>
<body>
<h2>Form Submitted Successfully</h2>
<p>Name: ${student.name}</p>
<p>ID: ${student.id}</p>
<p>DOB: ${student.dob}</p>
<p>Gender: ${student.gender}</p>
<p>Type: ${student.type}</p>
<hr>
<p>Courses:
    <ul>
        <c:forEach var="course" items="${student.courses}">
            <li>${course}</li>
        </c:forEach>
    </ul>
</p>
<h1>Address street is ${student.address.street}</h1>
<h1>Address City is ${student.address.city}</h1>
</body>
</html>




