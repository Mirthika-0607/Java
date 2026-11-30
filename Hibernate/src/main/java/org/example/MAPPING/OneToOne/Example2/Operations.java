
package org.example.MAPPING.OneToOne.Example2;

import javax.persistence.*;
import java.util.Scanner;

public class Operations {

    static EntityManagerFactory factory = Persistence.createEntityManagerFactory("girish");
    static EntityManager manager = factory.createEntityManager();
    static EntityTransaction transaction = manager.getTransaction();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        boolean flag = true;

        while(flag) {
            System.out.println("\nEnter the number:");
            System.out.println("1. Insert()");
            System.out.println("2. deleteCar()");
            System.out.println("3. deleteEngine()");
            System.out.println("4. changeEngineTAnotherCar()");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    transaction.begin();
                    Insert();
                    break;

                case 2:
                    transaction.begin();
                    deleteCar();
                    break;

                case 3:
                    transaction.begin();
                    deleteEngine();
                    break;

                case 4:
                    transaction.begin();
                    changeEngineTAnotherCar();
                    break;

                case 5:
                    flag = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        manager.close();
        factory.close();
        sc.close();
    }

    public static void Insert() {

        Car car = new Car();

        System.out.println("Enter Car ID:");
        car.setId(sc.nextInt());

        System.out.println("Enter Car Name:");
        car.setName(sc.next());

        Engine engine = new Engine();

        System.out.println("Enter Engine ID:");
        engine.setEid(sc.nextInt());

        System.out.println("Enter Engine Type:");
        engine.seteType(sc.next());

        car.setEid(engine);

        manager.persist(engine);
        manager.persist(car);

        transaction.commit();

        System.out.println("Car and Engine inserted successfully!");
    }

    public static void changeEngineTAnotherCar() {

        System.out.println("Enter Existing Car ID:");
        ChangeEngineFKNull(sc.nextInt());

        Car c2 = new Car();

        System.out.println("Enter New Car ID:");
        c2.setId(sc.nextInt());

        System.out.println("Enter New Car Name:");
        c2.setName(sc.next());

        System.out.println("Enter Existing Engine ID:");
        Engine engine = manager.find(Engine.class, sc.nextInt());

        if(engine == null) {
            System.out.println("Engine not found!");
            transaction.rollback();
            return;
        }

        c2.setEid(engine);

        manager.persist(c2);

        transaction.commit();

        System.out.println("Engine assigned to another car successfully!");
    }

    public static void deleteCar() {

        System.out.println("Enter Car ID to delete:");
        Car car = manager.find(Car.class, sc.nextInt());

        if(car != null) {
            manager.remove(car);
            transaction.commit();
            System.out.println("Car deleted successfully!");
        } else {
            System.out.println("Car not found!");
            transaction.rollback();
        }
    }

    public static void deleteEngine() {

        // Find the car which contains that engine and make the engine as null

        System.out.println("Enter Car ID:");
        Car car = manager.find(Car.class, sc.nextInt());

        if(car != null) {
            car.setEid(null);
        } else {
            System.out.println("Car not found!");
            transaction.rollback();
            return;
        }

        transaction.commit();

        transaction.begin();

        System.out.println("Enter Engine ID to delete:");
        Engine engine = manager.find(Engine.class, sc.nextInt());

        if(engine != null) {
            manager.remove(engine);
            transaction.commit();
            System.out.println("Engine deleted successfully!");
        } else {
            System.out.println("Engine not found!");
            transaction.rollback();
        }
    }

    public static void interChangeTheEngine(){
        System.out.println("Enter Existing Car1 ID:");
        Car c1 = manager.find(Car.class, sc.nextInt());


        System.out.println("Enter Existing Car2 ID:");
        Car c2 = manager.find(Car.class, sc.nextInt());

        if(c1 != null && c2 != null) {
            Engine temp = c1.getEid();
            c1.setEid(c2.getEid());
            c2.setEid(temp);
            System.out.println("Exchange done!!");
        }
        else{
            System.out.println("Car is missing!!");
        }

        transaction.commit();

    }

    public static Engine ChangeEngineFKNull(int id){
        Car c1 = manager.find(Car.class, id);
        Engine e = null;
        if(c1 != null) {
            e = c1.getEid();
            c1.setEid(null);
        } else {
            System.out.println("Existing Car not found!");
            transaction.rollback();

        }
        return e;
    }
}
