package org.sheriff;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.sheriff.Entitiy.Product;

public class ProductTest {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Product yogurt = new Product("Yogurt");
            Product lipton = new Product("Lipton");
            Product bunnyBear = new Product("Bunny Ice Cream");

            em.persist(yogurt);
            em.persist(lipton);
            em.persist(bunnyBear);

            em.getTransaction().commit();
        } finally {
            em.close();
            emf.close();
        }
    }
}
