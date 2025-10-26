/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarymanagementsystem;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


//whenever we call this class it automatically connects to the database


public class Connect {
    public static Connection Connection() throws SQLException{
        Connection con=null;
        try{
        con=DriverManager.getConnection("jdbc:mysql://localhost:3306/lms","root","APPU12");
        }catch(SQLException ex){
            Logger.getLogger(Connect.class.getName()).log(Level.SEVERE,null,ex);
        }
        return con;
    }
}
