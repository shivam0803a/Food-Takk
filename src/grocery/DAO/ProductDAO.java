/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package grocery.DAO;

import grocery.dbutil.DBConnection;
import grocery.pojo.ProductPojo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kumar
 */
public class ProductDAO {
    public static String getProductId() throws SQLException {
        Connection conn = DBConnection.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select max(P_ID) from products");
        rs.next();
        String productid = rs.getString(1);
        if(productid==null)
            return "P101";
        productid = productid.substring(1);
        String Productid = "P" + (Integer.parseInt(productid) + 1);
        return Productid;
    }
    
    public static boolean addProduct(ProductPojo p) throws SQLException{
        Connection conn=DBConnection.getConnection();
        PreparedStatement ps=conn.prepareStatement("insert into products values(?,?,?,?,?,?,?,'Y')");
        ps.setString(1, getProductId());
        ps.setString(2, p.getProductName());
        ps.setString(3, p.getProductCompanyName());
        ps.setDouble(4, p.getProductPrice());
        ps.setDouble(5, p.getOurPrice());
        ps.setInt(6, p.getProductTax());
        ps.setInt(7, p.getQuantity());
        return ps.executeUpdate()==1;
    } 
    
    public static List<ProductPojo> getProductDetails() throws SQLException{
        Connection conn=DBConnection.getConnection();
        Statement st=conn.createStatement();
        ResultSet rs=st.executeQuery("select * from products where status='Y' order by p_id");
        ArrayList<ProductPojo> products=new ArrayList<>();
        while(rs.next()){
            ProductPojo p=new ProductPojo();
            p.setProductId(rs.getString(1));
            p.setProductName(rs.getString(2));
            p.setProductCompanyName(rs.getString(3));
            p.setProductPrice(rs.getDouble(4));
            p.setOurPrice(rs.getDouble(5));
            p.setProductTax(rs.getInt(6));
            p.setQuantity(rs.getInt(7));
            products.add(p);
        }
        return products;
    }
    
    public static boolean deleteProducts(String pid) throws SQLException{
       Connection conn=DBConnection.getConnection();
       PreparedStatement ps=conn.prepareStatement("update products set status='N' where p_id=?");
       ps.setString(1, pid);
       return ps.executeUpdate()==1;
    }
    
    public static boolean updateProduct(ProductPojo p) throws SQLException{
        Connection conn=DBConnection.getConnection();
        PreparedStatement ps=conn.prepareStatement("update products set p_name=?,p_companyname=?,p_price=?,our_price=?,p_tax=?,QUANTITY=? where p_id=?");
        ps.setString(1, p.getProductName());
        ps.setString(2, p.getProductCompanyName());
        ps.setDouble(3, p.getProductPrice());
        ps.setDouble(4, p.getOurPrice());
        ps.setInt(5, p.getProductTax());
        ps.setInt(6, p.getQuantity());
        ps.setString(7, p.getProductId());
        return ps.executeUpdate()==1;
    }
    
    public static ProductPojo getAllDetailsByProductId(String pid) throws SQLException{
        Connection conn=DBConnection.getConnection();
        PreparedStatement ps=conn.prepareStatement("select * from products where p_id=? and status='Y'");
        ps.setString(1, pid);
        ResultSet rs=ps.executeQuery();
        ProductPojo product=null;
        if(rs.next()){
            product=new ProductPojo();
            product.setProductId(rs.getString(1));
            product.setProductName(rs.getString(2));
            product.setProductCompanyName(rs.getString(3));
            product.setProductPrice(rs.getDouble(4));
            product.setOurPrice(rs.getDouble(5));
            product.setProductTax(rs.getInt(6));
            product.setQuantity(rs.getInt(6));
        }
        return product;
    }
    
    public static boolean updateStocks(List<ProductPojo> productList) throws SQLException{
        Connection conn=DBConnection.getConnection();
        PreparedStatement ps=conn.prepareStatement("update products set quantity=quantity-? where p_id=?");
        int x=0;
        for(ProductPojo p:productList){
            ps.setInt(1, p.getQuantity());
            ps.setString(2, p.getProductId());
            int rows=ps.executeUpdate();
            if(rows!=0)
                x++;
        }
        return x==productList.size();
    }
}
