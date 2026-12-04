package vetclinic;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class JpaPetLister {

    public static void main(String[] args) {

        Map<String, Object> properties = new HashMap<>();

        properties.put(
                "jakarta.persistence.jdbc.url",
                System.getenv("DB_URL")
        );

        properties.put(
                "jakarta.persistence.jdbc.user",
                System.getenv("DB_USER")
        );

        properties.put(
                "jakarta.persistence.jdbc.password",
                System.getenv("DB_PASSWORD")
        );

        properties.put(
                "jakarta.persistence.jdbc.driver",
                "com.mysql.cj.jdbc.Driver"
        );

        properties.put("hibernate.show_sql", "true");
        properties.put("hibernate.format_sql", "true");

        EntityManagerFactory factory = null;

        try {

            factory = Persistence.createEntityManagerFactory(
                    "vetclinicPU", properties
            );

            EntityManager entityManager =
                    factory.createEntityManager();

            try {

                List<Pet> pets = entityManager.createQuery(
                        "SELECT p FROM Pet p",
                        Pet.class
                ).getResultList();

                /*

                SQL SOM KÖRS:

                select
                p1_0.pet_id,
                        p1_0.name,
                        p1_0.owner_id,
                        p1_0.species
                from
                pet p1_0


                SKILLNADER:

                - JDBC använder vanlig SQL direkt.
                - JPA använder JPQL som Hibernate översätter till SQL.
                - Båda hämtar samma information från databasen.

                */


                System.out.println("Alla djur med JPA/Hibernate:");

                for (Pet pet : pets) {
                    System.out.println(pet);
                }

            } finally {
                entityManager.close();
            }

        } finally {
            if (factory != null) {
                factory.close();
            }
        }
    }
}
