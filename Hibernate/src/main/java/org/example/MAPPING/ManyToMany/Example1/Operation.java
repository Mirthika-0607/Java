package org.example.MAPPING.ManyToMany.Example1;

import javax.persistence.*;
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
        while(flag){
            System.out.println("1. insert()\n" +
                    "2. addNewCourseToExistingStudent()\n" +
                    "3. ExistingStudentToExistingCourse()\n" +
                    "4. Exit()\n" +
                    "5. fetchAllTheCourseOfTheStudent()\n" +
                    "6. removeParticularSubFromExistingStudent()\n" +
                    "7. createNewStudentWithExixtingSubject()\n" +
                    "8. removeStudent()\n" +
                    "9. removeSubject()\n");
            int options = sc.nextInt();
            switch (options){

                case 1:
                    et.begin();
                    insert();
                    break;
                case 2:
                    et.begin();
                    addNewCourseToExistingStudent();
                    break;
                case 3:
                    et.begin();
                    ExistingStudentToExistingCourse();
                    break;
                case 4:
                    flag = false;
                    break;
                case 5:
                    fetchAllTheCourseOfTheStudent();
                    break;
                case 6:
                    et.begin();
                    removeParticularSubFromExistingStudent();
                    break;
                case 7:
                    et.begin();
                    createNewStudentWithExixtingSubject();
                    break;
                case 8:
                    et.begin();
                    removeStudent();
                    break;
                case 9:
                    et.begin();
                    removeSubject();
                    break;
                default:
                    System.out.println("Enter the correct option");

            }
        }
    }

    public static void insert(){


        System.out.println("Enter Course 1 ID, Name and Duration:");
        Course course1 = new Course();
        course1.setId(sc.nextInt());
        course1.setcName(sc.next());
        course1.setDuration(sc.nextInt());

        System.out.println("Enter Course 2 ID, Name and Duration:");
        Course course2 = new Course();
        course2.setId(sc.nextInt());
        course2.setcName(sc.next());
        course2.setDuration(sc.nextInt());

        System.out.println("Enter Course 3 ID, Name and Duration:");
        Course course3 = new Course();
        course3.setId(sc.nextInt());
        course3.setcName(sc.next());
        course3.setDuration(sc.nextInt());

        System.out.println("Enter Student 1 ID and Name:");
        Student student1 = new Student();
        student1.setId(sc.nextInt());
        student1.setName(sc.next());

        List<Course> courses1 = new ArrayList<>();
        courses1.add(course1);
        courses1.add(course2);
        student1.setCourses(courses1);

        System.out.println("Enter Student 2 ID and Name:");
        Student student2 = new Student();
        student2.setId(sc.nextInt());
        student2.setName(sc.next());

        List<Course> courses2 = new ArrayList<>();
        courses2.add(course1);
        courses2.add(course3);
        student2.setCourses(courses2);

        em.persist(course1);
        em.persist(course2);
        em.persist(course3);

        em.persist(student1);
        em.persist(student2);

        et.commit();
    }

    public static void addNewCourseToExistingStudent(){


        System.out.println("Enter Existing Student ID:");
        Student student = em.find(Student.class,sc.nextInt());

        // New Subject
        System.out.println("Enter New Course ID, Name and Duration:");
        Course course = new Course();
        course.setId(sc.nextInt());
        course.setcName(sc.next());
        course.setDuration(sc.nextInt());
        em.persist(course);
        student.getCourses().add(course);

        et.commit();
    }

    public static void ExistingStudentToExistingCourse(){


        System.out.println("Enter Existing Course ID:");
        Course course = em.find(Course.class,sc.nextInt());

        System.out.println("Enter Existing Student ID:");
        Student student = em.find(Student.class,sc.nextInt());

        student.getCourses().add(course);

        et.commit();
    }

    public static void createNewStudentWithExixtingSubject(){
        System.out.println("Enter Existing Course ID:");
        Course course = em.find(Course.class,sc.nextInt());

        Student student = new Student();

        System.out.println("Enter New Student ID and Name:");
        student.setId(sc.nextInt());
        student.setName(sc.next());

        student.getCourses().add(course);
        em.persist(student);

        et.commit();
    }

    public static void removeParticularSubFromExistingStudent(){


        System.out.println("Enter Course ID to Remove:");
        Course course = em.find(Course.class,sc.nextInt());

        System.out.println("Enter Student ID:");
        Student student = em.find(Student.class,sc.nextInt());

        student.getCourses().remove(course);

        et.commit();
    }

    public static void fetchAllTheCourseOfTheStudent(){

        System.out.println("Enter Student ID to Fetch Courses:");
        Student student = em.find(Student.class,sc.nextInt());

        if(student != null){
            List<Course> courses = student.getCourses();
            courses.forEach(e -> System.out.println(e.getcName()));
        }
    }

    public static void removeStudent(){

        System.out.println("Enter StudentID to Remove:");
        Student student = em.find(Student.class,sc.nextInt());

        if(student != null){
            em.remove(student);
        }
        et.commit();
    }

    public static void removeAllSubFromParticularStudent(){

        System.out.println("Enter the student ID to remove All Course:");
        Student student = em.find(Student.class,sc.nextInt());

        if(student != null){
            student.getCourses().clear();
        }
        et.commit();

    }

    public static void removeSubject(){

        System.out.println("Enter the Subject ID:");
        Course course = em.find(Course.class,sc.nextInt());

        Query query = em.createQuery("from Student s");

        List<Student> students = query.getResultList();
        for(Student student : students){
            if(student.getCourses().contains(course)){
                student.getCourses().remove(course);
            }
        }

        em.remove(course);
        et.commit();
    }


}
