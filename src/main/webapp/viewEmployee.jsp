<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="in.empproject.dto.EmployeeDTO" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Employees</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        .filter-container {
            background-color: #f8f9fa;
            border: 1px solid #ddd;
            padding: 20px;
            border-radius: 6px;
            width: 80%;
            margin-bottom: 25px;
        }
        .filter-group { display: inline-block; margin-right: 20px; margin-bottom: 10px; }
        label { font-weight: bold; margin-right: 5px; }
        select, input[type="number"] { padding: 6px; border: 1px solid #ccc; border-radius: 4px; }
        .btn-search {
            background-color: #007bff;
            color: white;
            border: none;
            padding: 7px 18px;
            border-radius: 4px;
            cursor: pointer;
            font-weight: bold;
        }
        .btn-search:hover { background-color: #0056b3; }
        table { width: 85%; border-collapse: collapse; margin-top: 15px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #343a40; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
    </style>

</head>
<body>

    <!-- Link to navigate back to Add Employee page -->
    <div>
        <a href="index.jsp" class="nav-link">&larr; Add New Employee</a>
    </div>

    <h2>Employee Directory</h2>

    <!-- Filter Form -->
    <div class="filter-container">
        <form action="empRetrieve" method="post">

            <!-- Gender Filter -->
            <div class="filter-group">
                <label for="gender">Gender:</label>
                <select id="gender" name="gender">
                    <option value="">-- Select --</option>
                    <option value="Male">Male</option>
                    <option value="Female">Female</option>
                </select>
            </div>

            <!-- Department Filter -->
            <div class="filter-group">
                <label for="dept">Department:</label>
                <select id="dept" name="dept">
                    <option value="">-- Select --</option>
                    <option value="IT">IT</option>
                    <option value="HR">HR</option>
                    <option value="Finance">Finance</option>
                    <option value="Marketing">Marketing</option>
                </select>
            </div>

            <!-- Experience Filter -->
            <div class="filter-group">
                <label for="exp">Experience (Yrs):</label>
                <input type="number" id="exp" name="exp" min="0" placeholder="Years" style="width: 80px;" />
            </div>

            <!-- Search Button -->
            <div class="filter-group">
                <input type="submit" value="Search" class="btn-search" />
            </div>

        </form>
    </div>

    <!-- Employee Results Table -->
    <h3>Results</h3>

    <%
        ArrayList<EmployeeDTO> employees = (ArrayList<EmployeeDTO>) request.getAttribute("employees");
        if (employees != null && !employees.isEmpty()) {
    %>
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Department</th>
                    <th>Gender</th>
                    <th>Experience</th>
                </tr>
            </thead>
            <tbody>
                <% for (EmployeeDTO emp : employees) { %>
                    <tr>
                        <td><%= emp.getEmpId() %></td>
                        <td><%= emp.getEmpName() %></td>
                        <td><%= emp.getEmpEmail() %></td>
                        <td><%= emp.getEmpDept() %></td>
                        <td><%= emp.getGender() %></td>
                        <td><%= emp.getEmpExp() %> Yrs</td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    <%
        } else if (employees != null) {
    %>
        <p style="color: #666; font-style: italic;">No employee records match your search criteria.</p>
    <%
        } else {
    %>
        <p style="color: #666; font-style: italic;">Select filters above and click <strong>Search</strong> to display employees.</p>
    <%
        }
    %>

</body>
</html>