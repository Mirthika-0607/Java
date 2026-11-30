package org.example.Basic1;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Test {
    public static void main(String[] argv) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Trainer trainer = new Trainer();
        trainer.setId(101);
        trainer.setName("mm");
        trainer.setMno(0);
        trainer.setSal(0);
        trainer.setGender("F");
        System.out.println("program is executing");

        et.begin();
        em.persist(trainer);
        et.commit();
        em.close();
        emf.close();
    }
}
