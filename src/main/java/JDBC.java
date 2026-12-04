import java.sql.*;


public class JDBC {

    static final String url = "jdbc:mysql://localhost:3306/vetclinic";

    static void main() throws SQLException {

        String username = System.getenv("MYSQL_USER");
        String password = System.getenv("MYSQL_PASS");


        try (Connection conn = DriverManager.getConnection(url, username, password)) {

            String Sql = "select pet_id, pet_name, species, owner_id from pet";

            try (Statement statement = conn.createStatement();
                 ResultSet result = statement.executeQuery(Sql)) {


                while (result.next()) {
                    System.out.println(result.getInt(1) + ": " + result.getString(2)
                            + " " + result.getString(3) + " " + result.getInt(4));
                }

            }

        } catch (SQLException e) {
            System.out.println("SQLError: " + e.getErrorCode());
        }

        IO.println();
        String userInput = IO.readln("Vilket djur vill du hitta?");

        findPetsByName(userInput);
    }

    static void findPetsByName(String name) throws SQLException {

        String username = System.getenv("MYSQL_USER");
        String password = System.getenv("MYSQL_PASS");
        try (Connection conn = DriverManager.getConnection(url, username, password)) {

            String Sql = "select pet_id, pet_name, species, owner_id from pet where pet_name = '" + name + "'";

            try (Statement statement = conn.createStatement();
                 ResultSet result = statement.executeQuery(Sql)) {


                while (result.next()) {
                    System.out.println(result.getInt(1) + ": " + result.getString(2)
                            + " " + result.getString(3) + " " + result.getInt(4));
                }

            }

        } catch (SQLException e) {
            System.out.println("SQLError: " + e.getErrorCode());
        }
    }


}