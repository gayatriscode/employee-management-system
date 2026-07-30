<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Registration</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: inline-block;
            width: 120px;
            font-weight: bold;
        }
        input[type="text"], input[type="email"], input[type="number"], select {
            width: 250px;
            padding: 6px;
        }
        .status-message {
            margin-bottom: 20px;
            padding: 10px;
            width: 370px;
            border-radius: 4px;
            font-weight: bold;
        }
        .success {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        .error {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
    </style>
</head>
<body>

    <h2>Add New Employee</h2>

    <%-- Display Success / Error Message if present --%>
    <%
        String status = (String) request.getAttribute("status");
        if (status != null) {
            boolean isSuccess = status.contains("Successfully");
    %>
        <div class="status-message <%= isSuccess ? "success" : "error" %>">
            <%= status %>
        </div>
    <%
        }
    %>

    <%-- Form submitting POST request to your EmpInsertServlet --%>
    <form action="empRegister" method="post">

        <div class="form-group">
            <label for="name">Employee Name:</label>
            <input type="text" id="name" name="name" required />
        </div>

        <div class="form-group">
            <label>Gender:</label>
            <input type="radio" id="male" name="gender" value="Male" required />
            <label for="male" style="width: auto; font-weight: normal;">Male</label>

            <input type="radio" id="female" name="gender" value="Female" />
            <label for="female" style="width: auto; font-weight: normal;">Female</label>
        </div>

        <div class="form-group">
            <label for="dept">Department:</label>
            <select id="dept" name="dept" required>
                <option value="">-- Select Department --</option>
                <option value="IT">IT</option>
                <option value="HR">HR</option>
                <option value="Finance">Finance</option>
                <option value="Marketing">Marketing</option>
            </select>
        </div>

        <div class="form-group">
            <label for="email">Email ID:</label>
            <input type="email" id="email" name="email" required />
        </div>

        <div class="form-group">
            <label for="exp">Experience (Yrs):</label>
            <input type="number" id="exp" name="exp" min="0" max="50" required />
        </div>

        <div class="form-group">
            <input type="submit" value="Add Employee" style="width: 120px; padding: 8px; cursor: pointer;" />
        </div>

    </form>

    <a href="empRetrieve" style="display: inline-block; padding: 10px 15px; background-color: #007bff; color: white; text-decoration: none; border-radius: 4px;">
        View Employees
    </a>

</body>
</html>