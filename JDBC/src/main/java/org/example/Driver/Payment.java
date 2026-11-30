package org.example.Driver;

import java.sql.*;

public class Payment {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Payment","postgres","123");

            con.setAutoCommit(false);

            String sql1 = "INSERT INTO flight VALUES(1,'Air-Asia','BLR','BBSR')";
            Statement stm1 = con.createStatement();
            stm1.execute(sql1);

            String sql2 = "INSERT INTO passenger VALUES(1,'Mir',21,2101)";
            Statement stm2 = con.createStatement();
            stm2.execute(sql2);
            Savepoint savepoint =con.setSavepoint();

            String sql3 = "INSERT INTO payment VALUES(1,'Mir',2)";
            Statement stm3 = con.createStatement();
            stm3.execute(sql3);

            if(PaymentTest.status()){
                con.commit();
            }
            else{
                con.rollback(savepoint);
            }
        }
        catch (ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
