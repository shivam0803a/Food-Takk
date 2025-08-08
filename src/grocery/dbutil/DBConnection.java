/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package grocery.dbutil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author kumar
 */
public class DBConnection {
    private static Connection conn;
    static{
         try{
        conn=DriverManager.getConnection("jdbc:oracle:thin:@//Shivam:1521/xe", "c##grocery", "c##grocery");
        JOptionPane.showMessageDialog(null,"Connection Open");
    }catch(SQLException ex){
        JOptionPane.showMessageDialog(null, "Connection Dined");
        ex.printStackTrace();
    }
   
}
    
    public static Connection getConnection(){
        return conn;
    } 
    
    public static void closeConnection(){
        try{
            conn.close();
            JOptionPane.showMessageDialog(null, "Connection Close");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "Unable To close Connection");
            ex.printStackTrace();
        }
    }
}
