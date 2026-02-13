<%@ page import="com.bloodbank.model.Donor" %>
<%@ page import="com.bloodbank.dao.DonorDAO" %>

<!DOCTYPE html>
<html>
<head>
    <title>Add Donor - Blood Bank</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<!-- ================= SIDEBAR ================= -->
<div class="sidebar">
    <h2>Blood Bank</h2>
    <a href="index.jsp">Dashboard</a>
    <a href="viewDonors.jsp">View Donors</a>
    <a href="dashboard.jsp">Stock Dashboard</a>
    <a href="adminLogin.jsp">Admin</a>
</div>

<!-- ================= MAIN CONTENT ================= -->
<div class="main">

    <div class="card">

        <h2>➕ Add New Donor</h2>

        <form method="post">

            <label>Full Name</label><br>
            <input type="text" name="name" placeholder="Enter donor name" required><br>

            <label>Age</label><br>
            <input type="number" name="age" placeholder="Enter age" min="18" max="65" required><br>

            <label>Blood Group</label><br>
            <select name="bloodGroup" required>
                <option value="">Select Blood Group</option>
                <option>O+</option>
                <option>O-</option>
                <option>A+</option>
                <option>A-</option>
                <option>B+</option>
                <option>B-</option>
                <option>AB+</option>
                <option>AB-</option>
            </select><br><br>

            <label>Phone Number</label><br>
            <input type="text" name="phone" placeholder="Enter phone number" required><br>

            <label>City</label><br>
            <input type="text" name="city" placeholder="Enter city" required><br>

            <button type="submit" class="btn">Add Donor</button>

        </form>

    </div>

</div>

<!-- ================= BACKEND LOGIC ================= -->
<%
if(request.getMethod().equalsIgnoreCase("POST")) {

    try {
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String bloodGroup = request.getParameter("bloodGroup");
        String phone = request.getParameter("phone");
        String city = request.getParameter("city");

        Donor donor = new Donor(name, age, bloodGroup, phone, city);
        boolean status = DonorDAO.addDonor(donor);

        if(status){
            response.sendRedirect("success.jsp");
        } else {
            response.sendRedirect("error.jsp");
        }

    } catch(Exception e){
        response.sendRedirect("error.jsp");
    }
}
%>

</body>
</html>
