package com.Utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseDataProvider {

    Connection con;
    Statement stmt;
    ResultSet rs;
    ConfigureDataProvider config;

    public DatabaseDataProvider() {

        try {
        	

        	config = new ConfigureDataProvider();

        	Class.forName("com.mysql.cj.jdbc.Driver");

        	con = DriverManager.getConnection(
        	        config.getDBUrl(),
        	        config.getDBUser(),
        	        config.getDBPassword());

        	stmt = con.createStatement();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public ResultSet getData() {

        try {
            rs = stmt.executeQuery("select * from testdata");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return rs;
    }
}