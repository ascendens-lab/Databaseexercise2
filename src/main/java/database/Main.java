package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static final String url = "jdbc:mysql://localhost:3307/vetclinic";

    static void main(){

        String username = System.getenv("MySQL_USER");
        String password = System.getenv("MySQL_PASSWORD");
        List<Pet> pets = new ArrayList<>();

//        Uppgift 7: JDBC

       try( Connection conn = DriverManager.getConnection(url, username, password);){

           String sql = "select * from pet";

           try (PreparedStatement statement = conn.prepareStatement(sql);
               ResultSet result = statement.executeQuery()) {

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
        IO.println("*****************************************************");

//       Uppgift 8.
       String petSearch = IO.readln("Kontrollera om det finns ett djur med ett visst namn. \n" + "Ange namnet: ");
        findPetsByName(petSearch);



       }
       record Pet (int id, String name, String species, int owner_id){
    }
//  Uppgift 8.
    public static void findPetsByName(String name){
        String username = System.getenv("MySQL_USER");
        String password = System.getenv("MySQL_PASSWORD");

        String pet = "SELECT * FROM pet WHERE pet_name = ?";

        try( Connection conn = DriverManager.getConnection(url, username, password);){
            PreparedStatement statement = conn.prepareStatement(pet);
            statement.setString(1,name);
           ResultSet result = statement.executeQuery();



           if(result.next()) {
               String species= result.getString("species");
               IO.println(name + " är en " + species.toLowerCase() + ".");

           } else {
               IO.print("Sökningen gav ingen träff.");
           }


    } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }



}
