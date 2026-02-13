<%@ page import="java.util.List" %>
<%@ page import="com.bloodbank.dao.DonorDAO" %>
<%@ page import="com.bloodbank.model.Donor" %>

<html>
<head>
    <title>View Donors</title>
    <link rel="stylesheet" href="css/style.css">
</head>

<body>

<div class="navbar">
    Blood Bank - Donor List
</div>

<div class="container">

<h2>All Donors</h2>

<%
    /* =========================
       DELETE LOGIC (FIRST)
    ========================== */
    String deleteId = request.getParameter("delete");
    if(deleteId != null) {
        DonorDAO.deleteDonor(Integer.parseInt(deleteId));
        response.sendRedirect("viewDonors.jsp");
        return;
    }
%>

<!-- =========================
     SEARCH FORM
========================= -->
<form method="get" style="margin-bottom:20px;">
    <label><b>Search by Blood Group:</b></label>
    <input type="text" name="bg" placeholder="Enter O+ or A+">
    <button type="submit" class="btn">Search</button>
    <a href="viewDonors.jsp" class="btn">Reset</a>
</form>

<table>
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Age</th>
        <th>Blood Group</th>
        <th>Phone</th>
        <th>City</th>
        <th>Action</th>
    </tr>

<%
    String bloodGroup = request.getParameter("bg");
    List<Donor> donors;

    if(bloodGroup != null && !bloodGroup.trim().equals("")) {
        donors = DonorDAO.searchByBloodGroup(bloodGroup);
    } else {
        donors = DonorDAO.getAllDonors();
    }

    for(Donor d : donors) {
        String bg = d.getBloodGroup();
        String type = bg.replace("+","").replace("-","");
%>

<tr>
    <td><%= d.getDonorId() %></td>
    <td><%= d.getName() %></td>
    <td><%= d.getAge() %></td>

    <!-- BLOOD GROUP BADGE -->
    <td>
        <span class="badge badge-<%= type %>">
            <%= bg %>
        </span>
    </td>

    <td><%= d.getPhone() %></td>
    <td><%= d.getCity() %></td>

    <td>
        <a href="viewDonors.jsp?delete=<%= d.getDonorId() %>"
           class="btn"
           onclick="return confirm('Are you sure to delete this donor?')">
            Delete
        </a>
    </td>
</tr>

<%
    }
%>

</table>

<br><br>
<a href="index.jsp" class="btn">Back to Home</a>

</div>

</body>
</html>
