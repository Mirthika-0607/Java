package org.example.Driver;

import java.lang.reflect.Method;
import java.sql.*;
import java.util.Scanner;

public class BatchExecution {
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

            System.out.println("Enter value to add:");
            pstm1.setInt(1,sc.nextInt());
            pstm1.setString(2,sc.next());
            pstm1.setInt(3,sc.nextInt());
            pstm1.addBatch();

            System.out.println("Enter value to add:");
            pstm1.setInt(1,sc.nextInt());
            pstm1.setString(2,sc.next());
            pstm1.setInt(3,sc.nextInt());
            pstm1.addBatch();

            System.out.println("Enter value to add:");
            pstm1.setInt(1,sc.nextInt());
            pstm1.setString(2,sc.next());
            pstm1.setInt(3,sc.nextInt());
            pstm1.addBatch();



            int[] rs1 = pstm1.executeBatch();
            boolean f = true;
            for(int i=0;i<rs1.length;i++){
                if(rs1[i] == 0){
                    f = false;
                    System.out.println("data is not saved");
                }
            }
            if(f){
                System.out.println("data is saved");
            }


            String sql2 = "UPDATE student set age = ? where id = ?";
            PreparedStatement pstm2 =  con.prepareStatement(sql2);
            System.out.println("PrePareStatement Created");

            System.out.println("Enter value update:");
            pstm2.setInt(1,sc.nextInt());
            pstm2.setInt(2,sc.nextInt());
            pstm2.addBatch();

            System.out.println("Enter value update:");
            pstm2.setInt(1,sc.nextInt());
            pstm2.setInt(2,sc.nextInt());
            pstm2.addBatch();

            System.out.println("Enter value update:");
            pstm2.setInt(1,sc.nextInt());
            pstm2.setInt(2,sc.nextInt());
            pstm2.addBatch();

            int[] rs2 = pstm2.executeBatch();
            f = true;
            for (int i=0;i<rs2.length;i++){
                if(rs2[i] == 0){
                    System.out.println("data is not saved");
                    f = false;
                }
            }
            if(f){
                System.out.println("data is saved");
            }

            String sql3 = "DELETE FROM student WHERE id = ?";
            PreparedStatement pstm3 =  con.prepareStatement(sql3);
            System.out.println("PrePareStatement Created");

            System.out.println("Enter value delete:");
            pstm3.setInt(1,sc.nextInt());
            pstm3.addBatch();

            System.out.println("Enter value delete:");
            pstm3.setInt(1,sc.nextInt());
            pstm3.addBatch();

            System.out.println("Enter value delete:");
            pstm3.setInt(1,sc.nextInt());
            pstm3.addBatch();

            int[] rs3 = pstm3.executeBatch();
            f = true;
            for (int i=0;i<rs3.length;i++){
                if(rs3[i] == 0){
                    System.out.println("data is not saved");
                    f = false;
                }
            }
            if(f){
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
