package org.example.Driver;

import java.lang.reflect.Method;
import java.sql.*;

public class Driver {
    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("Driver loaded");

            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/school","postgres","123");
            System.out.println("Connetion Estabilshed");

            Statement stm = con.createStatement();
            System.out.println("Statement Created");

//            EXECUTE METHOD
//            String sql1 = "INSERT  into student VALUES(101,'MIR',21)";
//            stm.execute(sql1);
//
//            String sql2 = "DELETE FROM student WHERE id = 101";
//            stm.execute(sql2);



//            EXECUTE UPDATE METHOD
//            String sql3 = "DELETE FROM student where id = 104";
//            int res = stm.executeUpdate(sql3);
//            if(res == 0){
//                System.out.println("Data is not Updated !!");
//            }
//            else{
//                System.out.println("Data is Updated !! row = "+ res);
//            }

//            EXECUTE QUERY
            String sql4 = "SELECT * FROM student";
            ResultSet rs = stm.executeQuery(sql4);

            while(rs.next()){
                System.out.print(rs.getInt(1)+"\t");
                System.out.print(rs.getString(2)+"\t");
                System.out.print(rs.getInt(3)+"\t");
                System.out.println();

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
