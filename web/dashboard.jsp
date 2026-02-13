<%@ page import="java.sql.*" %>
<%@ page import="com.bloodbank.util.DBConnection" %>

<!DOCTYPE html>
<html>
<head>
    <title>Blood Stock Dashboard</title>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>

<h2 style="text-align:center;">Blood Stock Dashboard</h2>

<%
StringBuilder labels = new StringBuilder();
StringBuilder values = new StringBuilder();

try {
    Connection con = DBConnection.getConnection();
    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery("SELECT * FROM blood_stock");

    while(rs.next()){
        labels.append("'").append(rs.getString("blood_group")).append("',");
        values.append(rs.getInt("quantity")).append(",");
    }

    if(labels.length() > 0){
        labels.deleteCharAt(labels.length()-1);
        values.deleteCharAt(values.length()-1);
    }

    con.close();

} catch(Exception e){
    out.println("<h3 style='color:red;'>Database Error: " + e.getMessage() + "</h3>");
}
%>

<div style="width:70%; margin:40px auto;">
    <canvas id="stockChart"></canvas>
</div>

<script>
const ctx = document.getElementById('stockChart').getContext('2d');

new Chart(ctx, {
    type: 'bar',
    data: {
        labels: [<%= labels.toString() %>],
        datasets: [{
            label: 'Blood Units Available',
            data: [<%= values.toString() %>],
            backgroundColor: 'rgba(220, 53, 69, 0.7)'
        }]
    },
    options: {
        responsive: true,
        scales: {
            y: {
                beginAtZero: true
            }
        }
    }
});
</script>

<br>
<div style="text-align:center;">
    <a href="index.jsp">Back to Home</a>
</div>

</body>
</html>
