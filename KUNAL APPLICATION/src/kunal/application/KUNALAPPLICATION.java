/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kunal.application;
import java.sql.*;

/**
 *
 * @author Asus
 */
public class KUNALAPPLICATION {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try {
        Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver open ");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/students","root","");
            System.out.println("CONNECTION OPEN");
            Statement stmt = con.createStatement();
            ResultSet rs =  stmt.executeQuery("select * from student");
            
            while(rs.next()){
                System.out.println(rs.getString(2));
                System.out.println(rs.getString(3));
            }
            }catch(Exception tt){
            System.out.println(tt);
            }
        
    }
    
}
