package org.example.Driver;

import java.lang.reflect.Method;
import java.sql.*;
import java.util.Scanner;

public class MetaData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");

            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/school","postgres","123");
            System.out.println("Connetion Estabilshed");

            DatabaseMetaData databaseMetaData = con.getMetaData();
            System.out.println(databaseMetaData.getDatabaseProductName());
            System.out.println(databaseMetaData.getDatabaseProductVersion());
            System.out.println(databaseMetaData.getDriverName());
            System.out.println(databaseMetaData.getDriverVersion());
            System.out.println(databaseMetaData.getSchemas());


            String sql1 = "SELECT * FROM student";
            PreparedStatement pstm1 =  con.prepareStatement(sql1);
            System.out.println("PrePareStatement Created");

            ResultSet resultSet = pstm1.executeQuery();
            
            ResultSetMetaData resultSetMetaData = resultSet.getMetaData();
            System.out.println(resultSetMetaData.getColumnCount());
            System.out.println(resultSetMetaData.getColumnName(1));
            System.out.println(resultSetMetaData.getColumnName(2));
            System.out.println(resultSetMetaData.getColumnType(1));
            System.out.println(resultSetMetaData.getColumnType(2));

            con.close();
            System.out.println("Connection closed");
        }
        catch (ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}
