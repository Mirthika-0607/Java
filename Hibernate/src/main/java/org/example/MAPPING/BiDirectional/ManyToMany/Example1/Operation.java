package org.example.MAPPING.BiDirectional.ManyToMany.Example1;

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
        boolean flag = true;
        while (flag) {
            System.out.println("1. insert()\n" +
                    "2. Exit()\n");

            int options = sc.nextInt();
            switch (options) {
                case 1:
                    et.begin();
                    insert();
                    break;
                case 2:
                    flag = false;
                    break;

                default:
                    System.out.println("Enter the correct option");

            }
        }
    }
    public static void insert(){
        System.out.println("Enter course1 Id, Name, Duration");
        Course course1 = new Course();
        course1.setId(sc.nextInt());
        course1.setcName(sc.next());
        course1.setDuration(sc.nextInt());

        System.out.println("Enter course2 Id, Name, Duration");
        Course course2 = new Course();
        course2.setId(sc.nextInt());
        course2.setcName(sc.next());
        course2.setDuration(sc.nextInt());

        System.out.println("Enter course3 Id, Name, Duration");
        Course course3 = new Course();
        course3.setId(sc.nextInt());
        course3.setcName(sc.next());
        course3.setDuration(sc.nextInt());

        System.out.println("Enter student1 Id, Name");
        Student student1 = new Student();
        student1.setId(sc.nextInt());
        student1.setName(sc.next());

        System.out.println("Enter student2 Id, Name");
        Student student2 = new Student();
        student2.setId(sc.nextInt());
        student2.setName(sc.next());

        System.out.println("Enter student3 Id, Name");
        Student student3 = new Student();
        student3.setId(sc.nextInt());
        student3.setName(sc.next());

        // Add Course in Student
        course1.getStudents().add(student1);
        course1.getStudents().add(student2);

        course2.getStudents().add(student1);
        course2.getStudents().add(student3);

        course3.getStudents().add(student2);
        course3.getStudents().add(student3);

        // Add Student in Course
        student1.getCourses().add(course1);
        student1.getCourses().add(course2);

        student2.getCourses().add(course1);
        student2.getCourses().add(course3);

        student3.getCourses().add(course2);
        student3.getCourses().add(course3);

        em.persist(student1);
        em.persist(student2);
        em.persist(student3);

        em.persist(course1);
        em.persist(course2);
        em.persist(course3);

        et.commit();

    }


}
