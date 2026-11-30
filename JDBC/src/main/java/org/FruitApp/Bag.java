package org.FruitApp;

import java.sql.*;
import java.util.Scanner;

public class Bag {
    private static String url="jdbc:postgresql://localhost:5432/school";
    private static String password="123";
    private static String username="postgres";
    static Scanner scanner = new Scanner(System.in);
    public void addFruit() throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection(url,username,password);
        String sql = "Insert into public.\"Bag\" values(?,?)";
        PreparedStatement pstm = con.prepareStatement(sql);
        String name = scanner.next();
        String taste = scanner.next();
        pstm.setString(1,name);
        pstm.setString(2,taste);
        int res = pstm.executeUpdate();
        if(res == 1){
            System.out.println("Updated");
        }else {
            System.out.println("Not Updated");
        }
    }
    public void search() throws Exception {
        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection(url,username,password);
        String sql = "SELECT name FROM public.\"Bag\" WHERE name = ?";
        PreparedStatement pstm = con.prepareStatement(sql);
        String name = scanner.next();
        pstm.setString(1,name);
        ResultSet res = pstm.executeQuery();
        if(res.next()){
            System.out.println("Found");
        }
        else {
            System.out.println("Not Found");
        }
    }

        public void remove() throws SQLException, ClassNotFoundException {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/product", "postgres", "1234");
            String sql ="delete from Bag where name=?";
            PreparedStatement pst=con.prepareStatement(sql);
            pst.setString(1,scanner.next());
            int n = pst.executeUpdate();
            if(n>0) System.out.println("Successfully Updated");
            else System.out.println("Failed");
        }
        public void display() throws SQLException, ClassNotFoundException {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/product", "postgres", "1234");
            String sql ="Select * from fruit";
            Statement st =con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                System.out.println("Items are "+rs.getString(1)+" "+rs.getString(2) );
            }
        }
    }
