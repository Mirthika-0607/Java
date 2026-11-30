package org.example.JPQL_HQL;


import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;
import java.util.List;

public class SelectQuery {
    public static void main(String[] args) {
        EntityManagerFactory factory = Persistence.createEntityManagerFactory("girish");
        EntityManager manager = factory.createEntityManager();
        Query query = manager.createQuery("from Student s");
        List<Student> students = query.getResultList();
        for(Student student : students){
            System.out.println(student.getName());
        }
    }
}
