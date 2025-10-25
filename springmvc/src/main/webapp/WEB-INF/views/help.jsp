<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Help page</title>
</head>
<body>
<h1>This is the Help Page</h1>
<h1>Sorry we are not able to help you...</h1>
<h1>..................BYE..................</h1>
<%
String name = (String) request.getAttribute("name");
Integer rollno = (Integer) request.getAttribute("rollno");
%>
<h1> Hello my name is ${name }
</h1>
<h1> My rollno is ${rollno}
</h1>
<hr>
${marks }

<hr>

<c:forEach var="item" items="${marks }" >
<h1>${item }</h1>
<h1><c:out value="${item }"></c:out></h1>
</c:forEach>
</body>
</html>
