package org.JDBC.Driver;

import org.JDBC.Entity.Employee;
import org.JDBC.Service.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        Service service = new Service();
        System.out.println("WELCOME :)!!(:");
        while(flag){
            System.out.println("1. INSERT");
            System.out.println("2. UPDATE");
            System.out.println("3. DELETE");
            System.out.println("4. FETCHALL");
            System.out.println("5. EXIT");
            System.out.println("==================");
            System.out.println("Enter the Choice:");
            int choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter the Details:");
                    int id = sc.nextInt();
                    String name = sc.next();
                    int age = sc.nextInt();
                    int sal = sc.nextInt();
                    Employee employee = new Employee(id,name,age,sal);
                    if(service.insert(employee) != 0)
                        System.out.println("Data Saved");
                    else
                        System.out.println("Data not Saved");
                    break;
                case 2:
                    System.out.println("Enter age and id to update:");
                    service.update(sc.nextInt(),sc.nextInt());
                    break;
                case 3:
                    System.out.println("Enter id to delete:");
                    service.delete(sc.nextInt());
                    break;
                case 4:
                    List<Employee> list = service.fetchAll();
                    if(!list.isEmpty()){
                        for(Employee e : list){
                            System.out.println(e.getName());
                            System.out.println("===========");
                        }
                    }
                    break;
                case 5:
                    flag = false;
                    System.out.println("!!!==!!!");
                    break;
            }
        }
    }
}
