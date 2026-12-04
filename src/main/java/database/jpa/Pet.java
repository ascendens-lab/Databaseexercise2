package database.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pet")
public class Pet {

    @Id
    private Integer pet_id;
    private String pet_name;
    private String species;
    private Integer owner_id;

    public Integer getPet_id() {
        return pet_id;
    }

    public String getPet_name() {
      return pet_name;
    }

    public  String getSpecies(){
        return species;
    }
    public Integer getOwner_id() {
        return owner_id;
    }

}
