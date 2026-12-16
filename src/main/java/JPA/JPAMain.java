package JPA;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;

import java.sql.PreparedStatement;
import java.util.List;

public class JPAMain {

    static void main() {
        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(Pet.class)
                .property("hibernate.show_sql", "true")
                .property("hibernate.format_sql", "true")
                .property("hibernate.highlight_sql", "true")
                .property("jakarta.persistence.jdbc.url", System.getenv("MYSQL_URL"))
                .property("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"))
                .property("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));

        String sql = "select a from Pet a";


        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config);
             EntityManager em = emf.createEntityManager()) {


            List<Pet> pets = em.createQuery(sql, Pet.class)
                    .getResultList();

            pets.forEach(System.out::println);
        }
    }



}
