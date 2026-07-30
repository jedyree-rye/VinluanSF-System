/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnectionProductM {

    public static Connection getConnection(){

        Connection con = null;

        try {

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/glazedonutsdb",
                "root",
                "root"
            );

            System.out.println("Connected!");

        } catch(Exception e){

            System.out.println(e);

        }

        return con;
    }
}

