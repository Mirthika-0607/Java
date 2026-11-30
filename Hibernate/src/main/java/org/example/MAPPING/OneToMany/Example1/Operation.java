
package org.example.MAPPING.OneToMany.Example1;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.Scanner;

public class Operation {

    static EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");
    static EntityManager em = emf.createEntityManager();
    static EntityTransaction et = em.getTransaction();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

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

    public static void addNewEmpExistingDept() {
        et.begin();

        System.out.println("Enter Existing Department ID:");
        Department d = em.find(Department.class, sc.nextInt());

        Employee employee1 = new Employee();

        System.out.println("Enter New Employee ID:");
        employee1.setId(sc.nextInt());

        System.out.println("Enter Employee Name:");
        employee1.setName(sc.next());

        System.out.println("Enter Employee Salary:");
        employee1.setSalary(sc.nextInt());

        d.getEmployee().add(employee1);

        et.commit();

    }

    public static void changeEmpToOtherDept() {
        et.begin();

        System.out.println("Enter Employee ID:");
        Employee e = em.find(Employee.class, sc.nextInt());

        System.out.println("Enter Old Department ID:");
        Department oldDept = em.find(Department.class, sc.nextInt());

        System.out.println("Enter New Department ID:");
        Department newDept = em.find(Department.class, sc.nextInt());

        oldDept.getEmployee().remove(e);

        newDept.getEmployee().add(e);

        et.commit();
    }

    public static void breakEmpRelation() {
        et.begin();

        System.out.println("Enter Employee ID:");
        Employee e = em.find(Employee.class, sc.nextInt());

        System.out.println("Enter Department ID:");
        Department d = em.find(Department.class, sc.nextInt());

        d.getEmployee().remove(e);

        et.commit();
    }

    public static void RemoveEmp() {
        et.begin();

        System.out.println("Enter Employee ID:");
        Employee e = em.find(Employee.class, sc.nextInt());

        System.out.println("Enter Department ID:");
        Department d = em.find(Department.class, sc.nextInt());

        d.getEmployee().remove(e);

        em.remove(e);

        et.commit();
    }
}
