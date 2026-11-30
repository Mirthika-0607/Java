package org.example.Basic2;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Operations {
    public static void insert(){
        Product product = new Product();
        product.setId(101);
        product.setBrand("Samsung");
        product.setName("Mobile1");
        product.setQuantity(10);

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        et.begin();
        em.persist(product);
        et.commit();
        em.close();
        emf.close();
    }
}
