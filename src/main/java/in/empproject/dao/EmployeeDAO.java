package in.empproject.dao;

import in.empproject.dto.EmployeeDTO;
import in.empproject.util.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class EmployeeDAO {

    private static final String INSER_SQL = "INSERT INTO emp_dtls(emp_name, emp_email, gender, emp_dept, emp_exp) VALUES(?,?,?,?,?)";

    public boolean createEmployee(EmployeeDTO  empDTO) {
        boolean isSaved = false;
        try {
            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(INSER_SQL);
            ps.setString(1, empDTO.getEmpName());
            ps.setString(3, empDTO.getGender());
            ps.setString(2, empDTO.getEmpEmail());
            ps.setString(4, empDTO.getEmpDept());
            ps.setInt(5, empDTO.getEmpExp());
            isSaved =  ps.executeUpdate() > 0;
            return isSaved;

        }catch(Exception e) {
            e.printStackTrace();
        }

        return isSaved;
    }

    public ArrayList<EmployeeDTO> getEmployees(EmployeeDTO  empDTO) {

        StringBuilder SELECT_SQL =  new StringBuilder("SELECT * FROM emp_dtls WHERE 1 = 1");
        ArrayList<EmployeeDTO> employees = new ArrayList<>();
        try {
            if(empDTO.getEmpDept() != null && !empDTO.getEmpDept().isEmpty()) {
                SELECT_SQL.append(" AND emp_dept = ?");
            }
            if(empDTO.getGender() != null && !empDTO.getGender().isEmpty()) {
                SELECT_SQL.append(" AND gender = ?");
            }
            if(empDTO.getEmpExp() != null) {
                SELECT_SQL.append(" AND emp_exp = ?");
            }

            Connection con = ConnectionFactory.getConnection();
            PreparedStatement ps = con.prepareStatement(SELECT_SQL.toString());
            int index = 1;

            if(empDTO.getEmpDept() != null && !empDTO.getEmpDept().isEmpty()) {
                ps.setString(index++, empDTO.getEmpDept());
            }
            if(empDTO.getGender() != null && !empDTO.getGender().isEmpty()) {
                ps.setString(index++, empDTO.getGender());
            }
            if(empDTO.getEmpExp() != null) {
                ps.setInt(index, empDTO.getEmpExp());
            }

            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                EmployeeDTO employeeDTO = new EmployeeDTO();
                employeeDTO.setEmpId(rs.getInt("emp_id"));
                employeeDTO.setEmpName(rs.getString("emp_name"));
                employeeDTO.setEmpEmail(rs.getString("emp_email"));
                employeeDTO.setEmpDept(rs.getString("emp_dept"));
                employeeDTO.setGender(rs.getString("gender"));
                employeeDTO.setEmpExp(rs.getInt("emp_exp"));

                employees.add(employeeDTO);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return employees;
    }

}
