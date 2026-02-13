<%@ page import="java.sql.*" %>
<%@ page import="com.bloodbank.util.DBConnection" %>

<html>
<head>
    <title>Admin Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<h2 style="text-align:center;">Admin Login</h2>

<form method="post" style="width:300px; margin:50px auto;">
    Username:<br>
    <input type="text" name="username"><br><br>

    Password:<br>
    <input type="password" name="password"><br><br>

    <input type="submit" value="Login">
</form>

<%
if(request.getMethod().equals("POST")) {

    String username = request.getParameter("username");
    String password = request.getParameter("password");

    try {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM admin WHERE username=? AND password=?"
        );

        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {
            session.setAttribute("admin", username);
            response.sendRedirect("dashboard.jsp");
        } else {
            out.println("<p style='color:red;text-align:center;'>Invalid Credentials</p>");
        }

    } catch(Exception e) {
        out.println("Database Error: " + e.getMessage());
    }
}
%>

</body>
</html>
