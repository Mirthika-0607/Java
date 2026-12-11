package org.example.MAPPING.Fetch;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.List;
import java.util.Scanner;

public class Operation {
    static EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");
    static EntityManager em = emf.createEntityManager();
    static EntityTransaction et = em.getTransaction();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // insert();
        //fetchLazy();
        fetchEager();
    }

    public static void insert() {
        et.begin();

        Department department1 = new Department();

        System.out.println("Enter Department Name:");
        department1.setName(sc.next());

        System.out.println("Enter Department ID:");
        department1.setId(sc.nextInt());

        Employee employee1 = new Employee();

        System.out.println("Enter Employee 1 ID:");
        employee1.setId(sc.nextInt());

        System.out.println("Enter Employee 1 Name:");
        employee1.setName(sc.next());

        System.out.println("Enter Employee 1 Salary:");
        employee1.setSalary(sc.nextInt());

        Employee employee2 = new Employee();

        System.out.println("Enter Employee 2 ID:");
        employee2.setId(sc.nextInt());

        System.out.println("Enter Employee 2 Name:");
        employee2.setName(sc.next());

        System.out.println("Enter Employee 2 Salary:");
        employee2.setSalary(sc.nextInt());

        Employee employee3 = new Employee();

        System.out.println("Enter Employee 3 ID:");
        employee3.setId(sc.nextInt());

        System.out.println("Enter Employee 3 Name:");
        employee3.setName(sc.next());

        System.out.println("Enter Employee 3 Salary:");
        employee3.setSalary(sc.nextInt());

        department1.getEmployee().add(employee1);
        department1.getEmployee().add(employee2);
        department1.getEmployee().add(employee3);

        em.persist(department1);
        et.commit();

    }

    public static void fetchEager() {
        System.out.println("Enter the DepartmentID:");
        Department department = em.find(Department.class, sc.nextInt());
        em.close();
        List<Employee> emp = department.getEmployee();
        for (Employee e : emp) {
            System.out.println(e.getId()); // We can access bcs the employee is preloaded in Eager}
        }
    }
        public static void fetchLazy () {
            System.out.println("Enter the DepartmentID:");
            Department department = em.find(Department.class, sc.nextInt());
            em.close();
            List<Employee> emp = department.getEmployee();
            for (Employee e : emp) {
                System.out.println(e.getId()); // LazyInitializationException => we cant access the employee after the connection got closed becasue the depatment data only will be loaded at that time
                // if we want to access the emp data it should be in Eager state or else the connection should not be get closed
            }
        }
    }
