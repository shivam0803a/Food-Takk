/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package grocery.DAO;

import grocery.dbutil.DBConnection;
import grocery.pojo.ReceptionistPojo;
import grocery.pojo.UserPojo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author kumar
 */
public class ReceptionistDAO {

    public static Map<String, String> getNonRegisteredReceptionists() throws SQLException {
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select empid,empname from employees where job='Receptionist' and empid not in (select empid from users where usertype='Receptionist')");
        HashMap<String, String> receptionistList = new HashMap<>();
        while (rs.next()) {
            String id = rs.getString(1);
            String name = rs.getString(2);
            receptionistList.put(id, name);
        }
        return receptionistList;
    }

    public static boolean addReceptionist(UserPojo user) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps=conn.prepareStatement("insert into users values(?,?,?,?,?)");
        ps.setString(1, user.getUserId());
        ps.setString(2, user.getEmpId());
        ps.setString(3, user.getPassword());
        ps.setString(4, user.getUserType());
        ps.setString(5, user.getUserName());
        int ans=ps.executeUpdate();
        return ans==1;
    }
    
    public static List<ReceptionistPojo> getAllReceptionistDetails() throws SQLException{
        Connection conn = DBConnection.getConnection();
        Statement st=conn.createStatement();
        ResultSet rs=st.executeQuery("select users.empid,empname,userid,job,salary from users,employees where usertype='Receptionist' and users.empid=employees.empid order by empid");
        ArrayList<ReceptionistPojo> al=new ArrayList<>();
        while(rs.next()){
            ReceptionistPojo rp=new ReceptionistPojo();
            rp.setEmpId(rs.getString("empid"));
            rp.setEmpName(rs.getString("empname"));
            rp.setUserId(rs.getString("userid"));
            rp.setJob(rs.getString("job"));
            rp.setSalary(rs.getDouble("salary"));
            al.add(rp);
        }
        return al;
    } 
    
    public static Map<String,String> getAllReceptionistId() throws SQLException{
        Connection conn = DBConnection.getConnection();
        Statement st=conn.createStatement();
        ResultSet rs=st.executeQuery("select userid,username from users where usertype='Receptionist'");
        HashMap<String,String> receptionistList=new HashMap<>();
        while(rs.next()){
            String id=rs.getString(1);
            String name=rs.getString(2);
            receptionistList.put(id, name);
        }
        return receptionistList;
    }
    
    public static boolean updatePassword(String userid,String pwd) throws SQLException{
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps=conn.prepareStatement("update users set password=? where userid=?");
        ps.setString(1, pwd);
        ps.setString(2, userid);
        int ans=ps.executeUpdate();
        return ans==1;
    }
    
    public static List<String> getAllReceptionistUserId() throws SQLException{
        Connection conn=DBConnection.getConnection();
        Statement st=conn.createStatement();
        ResultSet rs=st.executeQuery("select userid from users where usertype='Receptionist' order by userid");
        ArrayList<String> resUserId=new ArrayList<>();
        while(rs.next()){
            String id=rs.getString(1);
            resUserId.add(id);
        }
        return resUserId;
    } 
  
    public static boolean deleteReceptionist(String userid) throws SQLException{
       Connection conn=DBConnection.getConnection();
       PreparedStatement ps=conn.prepareStatement("delete from users where userid=?");
       ps.setString(1, userid);
       return ps.executeUpdate()==1;
    }
}
