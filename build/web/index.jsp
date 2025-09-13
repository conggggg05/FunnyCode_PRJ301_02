<%-- 
    Document   : index
    Created on : Sep 8, 2025, 10:01:10 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
        String error = (String) request.getAttribute("err");
        Double result = (Double) request.getAttribute("res");
        %>
        <h2>Calculate Application</h2>
        <form action="process">
            Number 1: <input type="text" name="num1" value="" /> <br>
            Number 2: <input type="text" name="num2" value="" /> <br>
            <select name="pheptinh">
                <option value ="+">Add</option>
                <option value ="-">Subtract</option>
                <option value ="x">Multiply</option>
                <option value =":">Divide</option>
            </select>
            <input type="submit" value="CALCULATE" /> <br>
        </form>
        
        <% if(error != null && !error.isEmpty()) { %>
        <p> <%= error %> </p>
        
        <%} else if (result != null){ %>
        <p>Result: <%= result %></p>
        <%}%>

    </body>
</html>
