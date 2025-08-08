/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package grocery.DAO;

import grocery.dbutil.DBConnection;
import grocery.pojo.EmployeePojo;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author kumar
 */
public class EmployeeDAO {

    public static String getEmpId() throws SQLException {
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select max(EMPID) from employees");
        rs.next();
        String eid = rs.getString(1);
        eid = eid.substring(1);
        String Eid = "E" + (Integer.parseInt(eid) + 1);
        return Eid;
    }

    public static boolean addEmployees(EmployeePojo emp) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("insert into employees values(?,?,?,?)");
        ps.setString(1, getEmpId());
        ps.setString(2, emp.getEmployeeName());
        ps.setString(3, emp.getJob());
        ps.setDouble(4, emp.getSalary());
        int ans = ps.executeUpdate();
        return ans > 0;
    }

    public static List<EmployeePojo> getAllEmployes() throws SQLException {
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select * from employees order by empid");
        ArrayList<EmployeePojo> empList = new ArrayList<>();
        while (rs.next()) {
            EmployeePojo emp = new EmployeePojo();
            emp.setEmployeeId(rs.getString(1));
            emp.setEmployeeName(rs.getString(2));
            emp.setJob(rs.getString(3));
            emp.setSalary(rs.getInt(4));
            empList.add(emp);
        }
        return empList;
    }

    public static List<String> getAllEmpId() throws SQLException {
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select empid from employees order by empid");
        ArrayList<String> allId = new ArrayList<>();
        while (rs.next()) {
            allId.add(rs.getString(1));
        }
        return allId;
    }

    public static EmployeePojo getEmpDetailsById(String Id) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("select * from employees where empid=?");
        ps.setString(1, Id);
        ResultSet rs = ps.executeQuery();
        EmployeePojo emp = new EmployeePojo();
        rs.next();
        emp.setEmployeeId(rs.getString(1));
        emp.setEmployeeName(rs.getString(2));
        emp.setJob(rs.getString(3));
        emp.setSalary(rs.getDouble(4));

        return emp;
    }

    public static boolean updateEmployees(EmployeePojo emp) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("update employees set empname=?,job=?,salary=? where empid=?");
        ps.setString(1, emp.getEmployeeName());
        ps.setString(2, emp.getJob());
        ps.setDouble(3, emp.getSalary());
        ps.setString(4, emp.getEmployeeId());
        int x = ps.executeUpdate();
        if (x == 0) {
            return false;
        } else {
            boolean result = UserDAO.isUserPresent(emp.getEmployeeId());
            if (result == false) {
                return true;
            }

            ps = conn.prepareStatement("update users set username=?,usertype=? where empid=?");
            ps.setString(1, emp.getEmployeeName());
            ps.setString(2, emp.getJob());
            ps.setString(4, emp.getEmployeeId());
            int y = ps.executeUpdate();
            return y == 1;
        }
    }

    public static boolean deleteEmployees(EmployeePojo emp) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("delete from employees where empid=?");
        ps.setString(1, emp.getEmployeeId());
        int x = ps.executeUpdate();
        return x == 1;
    }
}
