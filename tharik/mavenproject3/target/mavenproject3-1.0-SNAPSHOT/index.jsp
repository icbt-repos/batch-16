<%-- 
    Document   : index
    Created on : Nov 29, 2026, 1:57:53 PM
    Author     : ICBT
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1><%
            
            String name  = "John";
            
            if (request.getParameter("name") != null) {
                name = request.getParameter("name").toString();
            }
            
            out.print("Hello " + name);
            
            %></h1>
    </body>
</html>
