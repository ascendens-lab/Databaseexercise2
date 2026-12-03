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

    @Override
    public String toString() {
        return "Pet{" +
                "pet_id=" + pet_id +
                ", pet_name='" + pet_name + '\'' +
                ", species='" + species + '\'' +
                ", owner_id=" + owner_id +
                '}';


    }

}
