/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package grocery.DAO;

import Utility.UserProfile;
import grocery.dbutil.DBConnection;
import grocery.pojo.ProductPojo;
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
public class OrderDAO {

    public static String getOrderId() throws SQLException {
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select max(order_ID) from orders");
        rs.next();
        String orderid = rs.getString(1);
        if (orderid == null) {
            return "O-101";
        }
        orderid = orderid.substring(2);
        String Orderid = "O-" + (Integer.parseInt(orderid) + 1);
        return Orderid;
    }

    public static boolean addOrder(ArrayList<ProductPojo> al, String ordid) throws SQLException {
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement("insert orders into values(?,?,?,?)");
        int count = 0;
        for (ProductPojo p : al) {
            ps.setString(1, ordid);
            ps.setString(2, p.getProductId());
            ps.setInt(3, p.getQuantity());
            ps.setString(4, UserProfile.userId);
            count = count + ps.executeUpdate();
        }
        return count == al.size();
    }
}
