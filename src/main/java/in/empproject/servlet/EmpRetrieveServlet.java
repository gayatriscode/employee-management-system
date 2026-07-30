package in.empproject.servlet;

import in.empproject.dao.EmployeeDAO;
import in.empproject.dto.EmployeeDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/empRetrieve")
public class EmpRetrieveServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Forward directly to viewEmployee.jsp to show the empty form
        request.getRequestDispatcher("/viewEmployee.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String gender = request.getParameter("gender");
        String exp =  request.getParameter("exp");
        String dept =  request.getParameter("dept");

        EmployeeDTO empDTO = new EmployeeDTO();
        empDTO.setGender(gender);
        empDTO.setEmpDept(dept);
        if(exp != null && exp != "") {
            empDTO.setEmpExp(Integer.parseInt(exp));
        }

        EmployeeDAO empDAO = new EmployeeDAO();
        ArrayList<EmployeeDTO> employees =  empDAO.getEmployees(empDTO);
        request.setAttribute("employees", employees);

        request.getRequestDispatcher("/viewEmployee.jsp").forward(request, response);
    }

}
