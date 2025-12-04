/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DAO;

/**
 *
 * @author Asus
 */
import com.DB.DBConnection;
import com.DTO.QueDTO;
import java.sql.*;
public class QueDAO {
    public int insert (QueDTO t1){
        int x = 0; 
                try{
                    Connection con  = DBConnection.getConn();
                    PreparedStatement ps =con.prepareStatement("insert into qbank(que ,a ,b,c,d,ans) values (?,?,?,?,?,?)");
                    ps.setString(1,t1.getQues());
                    ps.setString(2,t1.getOp1());
                    ps.setString(3,t1.getOp2());
                    ps.setString(4,t1.getOp3());
                    ps.setString(5,t1.getOp4());
                    ps.setString(6,t1.getAns());
                    QueDAO d1 = new QueDAO();
                    x = d1.insert((QueDTO) ps);
                    if(x!=0){
                        System.out.println("DATA Inserted");
                    }else {
                        System.out.println("no DATA Inserted");
                    }
                } catch(Exception tt ) {
                    System.out.println(tt);
                    
                } return x ; 
    }
    
}
