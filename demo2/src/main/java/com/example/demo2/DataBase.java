package com.example.demo2;


import java.sql.Connection;
import java.sql.DriverManager;



public class DataBase {
    public static Connection connectDB() {
        try {
          Class.forName("com.mysql.cj.jdbc.Driver");

          Connection connect =DriverManager.getConnection("jdbc:mysql://localhost:3306/petshop"
                  ,"root"
                  , "Duy12345");
          return connect;


        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
