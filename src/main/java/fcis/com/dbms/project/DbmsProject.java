package fcis.com.dbms.project;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DbmsProject {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("LostFoundPU");
        EntityManager em = emf.createEntityManager();
        System.out.println("Tables created");
        em.close();
        emf.close();
    }
}