<%@ page import="java.util.List" %>

<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Title is here</title>
</head>
<body>
    <h1>This is the demo</h1>
    <h2>This is the demo</h2>
    <h3>This is the demo</h3>

    <%
        String name = (String) request.getAttribute("name");
        Integer id = (Integer) request.getAttribute("id");
        List<String> friends = (List<String>) request.getAttribute("f");
    %>

    <h1>This site belongs to <%= name %></h1>
    <h1>Id is <%= id %></h1>

    <h2>Friends List:</h2>

    <%
        if (friends != null) {
            for (String s : friends) {
    %>
                <%= s %>
    <%
            }
        } else {
    %>
            No friends found
    <%
        }
    %>

</body>
</html>
