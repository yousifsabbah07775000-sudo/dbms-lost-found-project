package fcis.com.dbms.project;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {
        // "LostFoundPU" is the persistence unit name in persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("LostFoundPU");
        EntityManager em = emf.createEntityManager();

        try {
            DataSeeder.seed(em);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
