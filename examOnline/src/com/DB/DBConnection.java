/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DB;

/**
 *
 * @author Asus
 */
import java.sql.*;

public class DBConnection implements DBConfig {
    public static Connection getConn(){
        Connection con = null;
        try{
            Class.forName(Driver);
            con = DriverManager.getConnection( URL,USERNAME , Password);
            
        } catch (Exception tt ) {
            System.out.println(tt);
           
        }  return con;
    }
}
