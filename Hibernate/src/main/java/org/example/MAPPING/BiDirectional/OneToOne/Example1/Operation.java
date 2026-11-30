package org.example.MAPPING.BiDirectional.OneToOne.Example1;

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
                    "2. Exit()\n" +
                    "3. AddExistingEngineToNewCar()");
            int options = sc.nextInt();
            switch (options) {
                case 1:
                    et.begin();
                    insert();
                    break;
                case 2:
                    flag = false;
                    break;
                case 3:
                    addExistingEngineToNewCar();
                    break;

                default:
                    System.out.println("Enter the correct option");

            }
        }
    }
    public static void insert(){
        et.begin();
        Car car = new Car();
        System.out.println("Enter Car Id, Company, Type:");
        car.setId(sc.nextInt());
        car.setCompany(sc.next());
        car.setType(sc.next());


        Engine engine = new Engine();
        System.out.println("Enter Engine Id, Type:");
        engine.setId(sc.nextInt());
        engine.setType(sc.next());
        engine.setCar(car);

        car.setEngine(engine);

        em.persist(car);
        em.persist(engine);

        et.commit();
    }

    public static void addExistingEngineToNewCar(){
        et.begin();
        System.out.println("Enter Engine ID");
        Engine engine = em.find(Engine.class,sc.nextInt());

        System.out.println("Enter Car ID");
        Car car1 = em.find(Car.class,sc.nextInt());

        engine.setCar(null);
        car1.setEngine(null);

        //em.flush(); --> to refresh the data object with the database

        Car car2 = new Car();
        System.out.println("Enter Car Id, Company, Type:");
        car2.setId(sc.nextInt());
        car2.setCompany(sc.next());
        car2.setType(sc.next());
        car2.setEngine(engine);

        em.persist(car2);
        et.commit();

    }
}
