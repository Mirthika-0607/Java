package org.JDBC.Service;

import org.JDBC.Entity.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Service {
    private static Connection con;
    static {
        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/employee", "postgres", "123");
        }
        catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public int insert(Employee e){
        int res = 0;
        String sql = "INSERT INTO emp_details VALUES (?,?,?,?)";
        try {
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1,e.getId());
            pstm.setString(2, e.getName());
            pstm.setInt(3,e.getAge());
            pstm.setInt(4,e.getSalary());
            res = pstm.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return res;
    }
    public List<Employee> fetchAll(){
        String sql = "SELECT * FROM emp_details";
        List<Employee> list = new ArrayList<>();
        try {
            Statement stm = con.createStatement();
            ResultSet rs = stm.executeQuery(sql);
            while(rs.next()){
                Employee employee = new Employee(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getInt(4));
                list.add(employee);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
    public int update(int age, int id){
        String sql = "UPDATE emp_details SET age = ? WHERE id = ?";
        int res = 0;
        try {
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1,age);
            pstm.setInt(2, id);
            res = pstm.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return res;
    }
    public int delete(int id){
        String sql = "DELETE FROM emp_details WHERE id = ?";
        int res = 0;
        try {
            PreparedStatement pstm = con.prepareStatement(sql);
            pstm.setInt(1, id);
            res = pstm.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return res;
    }
}