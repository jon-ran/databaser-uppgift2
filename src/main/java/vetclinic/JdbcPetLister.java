package vetclinic;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcPetLister {

    public static void main(String[] args) {

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        // SQL SOM KÖRS:
        String sql = "SELECT * FROM pet";

        try (
                Connection connection =
                        DriverManager.getConnection(url, user, password);

                Statement statement = connection.createStatement();

                ResultSet resultSet = statement.executeQuery(sql)
        ) {

            System.out.println("Alla djur:");

            while (resultSet.next()) {

                System.out.println(
                        resultSet.getInt("pet_id") + " | " +
                                resultSet.getString("name") + " | " +
                                resultSet.getString("species") + " | " +
                                resultSet.getInt("owner_id")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        System.out.println("\nSökning efter Rex:");

        List<String> pets = findPetsByName("Rex");

        for (String pet : pets) {
            System.out.println(pet);
        }
    }

    public static List<String> findPetsByName(String name) {

        List<String> pets = new ArrayList<>();

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        String sql =
                "SELECT * FROM pet WHERE name = ?";

        try (
                Connection connection =
                        DriverManager.getConnection(url, user, password);

                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, name);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    String pet =
                            resultSet.getInt("pet_id") + " | " +
                                    resultSet.getString("name") + " | " +
                                    resultSet.getString("species") + " | " +
                                    resultSet.getInt("owner_id");

                    pets.add(pet);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pets;
    }
}
