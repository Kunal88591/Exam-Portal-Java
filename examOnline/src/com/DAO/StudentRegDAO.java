/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DTO;

/**
 *
 * @author Asus
 */
import com.DB.DBConnection;
import java.sql.*;

public class StudentRegDAO {
    
    public static Connection insert(StudentRegDTO t1){
        int x = 0 ;
        Connection con1 = null;
        try{
           con1 = DBConnection.getConn();
           PreparedStatement ps = con1.prepareStatement("insert into studreg (sname , mob ,clgname , branch , uname , password ) values (?,?,?,?,?,?)");
           ps.setString(1 ,t1.getSname());
           ps.setString(2 ,t1.getMob());
           ps.setString(3 ,t1.getClgname());
           ps.setString(4 ,t1.getBranch());
           ps.setString(5 ,t1.getUname());
           ps.setString(6 ,t1.getPassword());
           x = ps.executeUpdate();
        } catch (Exception tt){
            System.out.println(tt);
        } return con1;
    } public int loginCheck(StudentRegDTO t1){
        int x = 0 ;
        Connection con1 =  null;
        try{
            con1 = DBConnection.getConn();
            PreparedStatement ps = con1.prepareStatement("select * from studReg where  unm = ? and pw = ? ");
            ps.setString(1, t1.getUname());
            ps.setString(2, t1.getPassword());
            
        } catch (Exception tt){
            System.out.println(tt);
        }
        
        
    
}
}
