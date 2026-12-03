package database.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;


public class JPAMain {
    static void main(){


    PersistenceConfiguration config = new PersistenceConfiguration("mysql")
            .managedClass(Pet.class)
            .property("hibernate.show_sql", true)
            .property("jakarta.persistence.jdbc.url", System.getenv("My_SQL"))
            .property("jakarta.persistence.jdbc.user", System.getenv("SQL_USER"))
            .property("jakarta.persistence.jdbc.password", System.getenv("MySQL_PASSWORD"));



    try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config);
         EntityManager em = emf.createEntityManager()) {


        var pets = em.createQuery(
                "select a from Pet a "
                ,Pet.class)
                .getResultList();

        pets.forEach(IO::println);


    }


    }


}
