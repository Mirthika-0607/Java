
package org.example.MAPPING.BiDirectional.OneToMany_ManyToOne.Example1;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Operation {

    static EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");
    static EntityManager em = emf.createEntityManager();
    static EntityTransaction et = em.getTransaction();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        boolean flag = true;

        while(flag) {
            System.out.println("1. insert()\n" +
                    "2. removingEmployeeFromDepartment()\n" +
                    "3. addingEmployeeforExistingDepartment()\n" +
                    "4. TransferTheEmployeeToNewDepartment()\n" +
                    "5. deleteEmployeeInformationFromDatabase()\n" +
                    "6. Exit()\n");

            System.out.println("Enter your option:");
            int options = sc.nextInt();

            switch(options) {

                case 1:
                    et.begin();
                    insert();
                    break;

                case 2:
                    et.begin();
                    removingEmployeeFromDepartment();
                    break;

                case 3:
                    et.begin();
                    addingEmployeeforExistingDepartment();
                    break;

                case 4:
                    et.begin();
                    TransferTheEmployeeToNewDepartment();
                    break;

                case 5:
                    et.begin();
                    deleteEmployeeInformationFromDatabase();
                    break;

                case 6:
                    flag = false;
                    break;

                default:
                    System.out.println("Enter the correct option");
            }
        }
    }

    public static void insert(){
        et.begin();

        Department department=new Department();

        System.out.println("Enter Department ID:");
        department.setId(sc.nextInt());

        System.out.println("Enter Department Name:");
        department.setName(sc.next());

        Employee employee1 =new Employee();

        System.out.println("Enter Employee 1 ID and Name:");
        employee1.setId(sc.nextInt());
        employee1.setName(sc.next());
        employee1.setDepartment(department);

        Employee employee2 =new Employee();

        System.out.println("Enter Employee 2 ID and Name:");
        employee2.setId(sc.nextInt());
        employee2.setName(sc.next());
        employee2.setDepartment(department);

        Employee employee3 =new Employee();

        System.out.println("Enter Employee 3 ID and Name:");
        employee3.setId(sc.nextInt());
        employee3.setName(sc.next());
        employee3.setDepartment(department);

        List<Employee> employees=new ArrayList<Employee>();
        employees.add(employee1);
        employees.add(employee2);
        employees.add(employee3);

        department.setEmployees(employees);

        em.persist(department);
        em.persist(employee1);
        em.persist(employee2);
        em.persist(employee3);
        et.commit();
    }

    public static void removingEmployeeFromDepartment(){

        System.out.println("Enter Department ID:");
        Department department = em.find(Department.class, sc.nextInt());

        System.out.println("Enter Employee ID:");
        Employee employee = em.find(Employee.class, sc.nextInt());

        employee.setDepartment(null);
        department.getEmployees().remove(employee);

        et.commit();
    }

    public static void addingEmployeeforExistingDepartment(){

        System.out.println("Enter Existing Department ID:");
        Department department = em.find(Department.class, sc.nextInt());

        Employee employee = new Employee();

        System.out.println("Enter New Employee ID:");
        employee.setId(sc.nextInt());

        System.out.println("Enter New Employee Name:");
        employee.setName(sc.next());

        employee.setDepartment(department);

        department.getEmployees().add(employee);

        em.persist(employee);
        et.commit();

    }

    public static void TransferTheEmployeeToNewDepartment(){
        System.out.println("Enter Employee ID:");
        Employee employee = em.find(Employee.class, sc.nextInt());

        System.out.println("Enter Current Department ID:");
        Department department = em.find(Department.class,sc.nextInt());

        employee.setDepartment(null);
        department.getEmployees().remove(employee);

        System.out.println("Enter New Department ID:");
        Department department1 = em.find(Department.class,sc.nextInt());

        department1.getEmployees().add(employee);

        em.persist(employee);
        et.commit();
    }

    public static void deleteEmployeeInformationFromDatabase(){

        System.out.println("Enter Employee ID:");
        Employee employee = em.find(Employee.class, sc.nextInt());

        System.out.println("Enter Department ID:");
        Department department = em.find(Department.class,sc.nextInt());

        department.getEmployees().remove(employee);

        em.remove(employee);
        et.commit();
    }
}
