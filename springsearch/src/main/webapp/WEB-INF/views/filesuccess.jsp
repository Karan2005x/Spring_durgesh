<%--
  Created by IntelliJ IDEA.
  User: karan
  Date: 10/15/25
  Time: 2:44 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>File Uploaded Result</title>
</head>
<body>
<h1>${msg }</h1>
<img alt="profile image" src="<c:url value="/resources/image/${filename }" />"/>
</body>
</html>
