<html>
<body>
<% String name = (String)request.getAttribute("name");%>
<% Integer id = (Integer)request.getAttribute("id");%>
<h1>Welcome <%= name %></h1>
<h1><%= id %></h1>
</body>
</html>