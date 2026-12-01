package Database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static final String url = "jdbc:mysql://localhost:3307/vetclinic";

    static void main(){

        String username = System.getenv("MySQL_USER");
        String password = System.getenv("MySQL_PASSWORD");
        List<Pet> pets = new ArrayList<>();

       try( Connection conn = DriverManager.getConnection(url, username, password);){

           String sql = "select * from pet";

           try (PreparedStatement statement = conn.prepareStatement(sql);
               ResultSet result = statement.executeQuery()) {


//           Convert each row into a java object
               while (result.next()){
           var pet1 = new Pet (
                   result.getInt("pet_id"),
                   result.getString("pet_name"),
                   result.getString("species"),
                   result.getInt("owner_id")
           );
                   pets.add(pet1);
               }


               }
           } catch (SQLException e) {
           e.printStackTrace();

       }
        pets.forEach(IO::println);

       }
       record Pet (int id, String name, String species, int owner_id){
    }
}
