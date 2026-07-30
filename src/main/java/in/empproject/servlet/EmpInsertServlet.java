package in.empproject.servlet;

import in.empproject.dao.EmployeeDAO;
import in.empproject.dto.EmployeeDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/empRegister")
public class EmpInsertServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        //Capturing form data
        String name = request.getParameter("name");
        String gender = request.getParameter("gender");
        String dept =  request.getParameter("dept");
        String email = request.getParameter("email");
        Integer exp = Integer.valueOf(request.getParameter("exp"));

        //Setting data to DTO object
        EmployeeDTO empDTO = new EmployeeDTO();
        empDTO.setEmpName(name);
        empDTO.setGender(gender);
        empDTO.setEmpDept(dept);
        empDTO.setEmpEmail(email);
        empDTO.setEmpExp(exp);

        //Calling DAO class method to add employee
        EmployeeDAO empDAO = new EmployeeDAO();
        boolean success = empDAO.createEmployee(empDTO);

        String status = null;

        if (success) {
            status = "Employee is added Successfully";
        }else{
            status = "Failed to add Employee";
        }
        request.setAttribute("status", status);
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}
