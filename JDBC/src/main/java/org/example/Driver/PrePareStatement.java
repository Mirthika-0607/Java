package org.example.Driver;

import java.lang.reflect.Method;
import java.sql.*;
import java.util.Scanner;

public class PrePareStatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");

            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/school","postgres","123");
            System.out.println("Connetion Estabilshed");

            String sql1 = "INSERT  into student VALUES(?,?,?)";
            PreparedStatement pstm1 =  con.prepareStatement(sql1);
            System.out.println("PrePareStatement Created");

            System.out.println("Enter value:");
            pstm1.setInt(1,sc.nextInt());
            pstm1.setString(2,sc.next());
            pstm1.setInt(3,sc.nextInt());


            int rs1 = pstm1.executeUpdate();

            if(rs1 == 0){
                System.out.println("data is not saved");
            }
            else{
                System.out.println("data is saved");
            }

            String sql2 = "UPDATE student set age = ? where id = ?";
            PreparedStatement pstm2 =  con.prepareStatement(sql2);
            System.out.println("PrePareStatement Created");

            System.out.println("Enter value:");
            pstm2.setInt(1,sc.nextInt());
            pstm2.setInt(2,sc.nextInt());


            int rs2 = pstm2.executeUpdate();

            if(rs2 == 0){
                System.out.println("data is not saved");
            }
            else{
                System.out.println("data is saved");
            }

            System.out.println("SQL statement Executed");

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
