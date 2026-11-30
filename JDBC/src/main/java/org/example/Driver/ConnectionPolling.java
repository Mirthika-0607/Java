package org.example.Driver;

import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPolling {
    private static String url="jdbc:postgresql://localhost:5432/school";
    private static String password="123";
    private static String username="postgres";
    private static Connection con;
    static List<Connection> list=new ArrayList<Connection>();
    static {
        try{
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");
            con = DriverManager.getConnection(url,username,password);
            System.out.println("Connection created");
            for(int i=1;i<=5;i++){
                list.add(con);
                System.out.println("connection"+i+"created");
            }

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
    public static Connection getconnection() throws SQLException {
        if(!list.isEmpty()){
            return con;
        }
        else {
            return   DriverManager.getConnection("jdbc:postgresql://localhost:5432/school","postgres","123");
        }

    }
    public static void receiceConnection(Connection con){
        list.add(con);
    }
    public static void main(String[] args) throws SQLException {
        System.out.println(list.size());
        Connection c=getconnection();
        receiceConnection(c);
        System.out.println(list.size());


    }
}