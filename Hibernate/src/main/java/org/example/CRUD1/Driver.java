package org.example.CRUD1;

import javax.persistence.*;
import java.util.List;
import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        System.out.println("Welcome!!!");
        boolean flag = true;
        Scanner sc = new Scanner(System.in);
        while(flag){
            System.out.println("Enter a number: \n 1. save \n 2. update \n 3.delete \n 4. fetechById \n 5.FetchAll \n 6.Exit");
            int num = sc.nextInt();
            switch(num){
                case 1:
                    save();
                    break;
                case 2:
                    update();
                    break;
                case 3:
                    delete();
                    break;
                case 4:
                    fetchbyId();
                    break;
                case 5:
                    fetchAll();
                    break;
                case 6:
                    flag = false;
                    break;
            }
        }
    }
    public static void save(){
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("girish");
        EntityManager manager = factory.createEntityManager();
        Teacher tch = new Teacher();
        tch.setId(101);
        tch.setName("Mirthika");
        tch.setAge(21);
        EntityTransaction transaction = manager.getTransaction();
        transaction.begin();
        manager.persist(tch);
        transaction.commit();
        System.out.println("Saved");
    }
    public static void update(){
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("girish");
        EntityManager manager = factory.createEntityManager();
        Teacher tch = manager.find(Teacher.class,101);
        if(tch != null) {
            tch.setAge(22);
        }
        EntityTransaction transaction = manager.getTransaction();
        transaction.begin();
        manager.merge(tch);
        transaction.commit();
        System.out.println("Updated");
    }
    public static void delete(){
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("girish");
        EntityManager manager = factory.createEntityManager();
        Teacher tch = manager.find(Teacher.class,101);
        EntityTransaction transaction = manager.getTransaction();
        transaction.begin();
        manager.remove(tch);
        transaction.commit();
        System.out.println("Deleted");
    }
    public static void fetchbyId(){
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("girish");
        EntityManager manager = factory.createEntityManager();
        Teacher tch = manager.find(Teacher.class,101);
        if(tch != null){
            System.out.println("Id is "+tch.getName());
        }
        else {
            System.out.println("No Such data is present");
        }
    }
    public static void fetchAll(){
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("girish");
        EntityManager manager = factory.createEntityManager();
        Teacher tch = manager.find(Teacher.class,101);
        Query query = manager.createQuery("Select t from Teacher t");
        List<Teacher> teachers = query.getResultList();
        for(Teacher ths : teachers){
            System.out.println(ths.getName());
        }
    }
}
