import JPA.Pet;

import java.sql.*;
import java.util.List;


public class JDBC {

    static final String url = "jdbc:mysql://localhost:3306/vetclinic";

    static void main() throws SQLException {



        findPetsByName("Boonie");

        String username = System.getenv("MYSQL_USER");
        String password = System.getenv("MYSQL_PASS");


        try (Connection conn = DriverManager.getConnection(url, username, password)) {

            String Sql = "select * from pet";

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

    static void findPetsByName(String name) throws SQLException {

        String username = System.getenv("MYSQL_USER");
        String password = System.getenv("MYSQL_PASS");

        String sql = "select * from pet where pet_name = ?";

        //String searchedPetName = IO.readln("Vilket djur letar du efter?");

        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            //pstmt.setString(1, searchedPetName);
            pstmt.setString(1, name);

            try (ResultSet rslt = pstmt.executeQuery()) {
                while (rslt.next()) {
                    int id = rslt.getInt("pet_id");
                    String petName = rslt.getString("pet_name");
                    String species = rslt.getString("species");
                    int ownerId = rslt.getInt("owner_id");

                    System.out.println("ID: " + id + ", name: " + petName + ", Species: " + species + ", OwnerId: " + ownerId);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}