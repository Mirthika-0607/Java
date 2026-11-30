package org.example.CRUD2;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.Scanner;

public class Bag {
    static Scanner sc = new Scanner(System.in);
    static EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");
    static EntityManager em = emf.createEntityManager();
    static EntityTransaction et = em.getTransaction();
    public void insert(){
        System.out.println("Enter the id name and taste");
        int id = sc.nextInt();
        String name = sc.next();
        String taste = sc.next();
        Fruit fruit = new Fruit();
        fruit.setId(id);
        fruit.setName(name);
        fruit.setTaste(taste);
        et.begin();
        em.persist(fruit);
        et.commit();

    }

    public void search(){
        System.out.println("Enter the fruit id to search");
        int id = sc.nextInt();
        Fruit fruit = em.find(Fruit.class,id);
        if(fruit != null){
            System.out.println("Fruit is available"+fruit.getName());
        }
        else{
            System.out.println("Fruit is not found");
        }
    }

    public void remove(){
        System.out.println("Enter the fruit id to search");
        int id = sc.nextInt();
        Fruit fruit = em.find(Fruit.class,id);
        if(fruit != null){
            System.out.println("Fruit is available"+fruit.getName());
            et.begin();
            em.remove(fruit);
            et.commit();
        }
        else{
            System.out.println("Fruit is not found");
        }
    }
}
