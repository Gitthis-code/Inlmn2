package JPA;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pet")
public class Pet {

    @Id
    @Column(name = "pet_id")
    private int petId;

    @Column(name = "pet_name")
    String petName;

    String species;

    @Column(name = "owner_id")
    int ownerId;

    @Override
    public String toString() {
        return "Pet{" +
                "petId=" + petId +
                ", petName='" + petName + '\'' +
                ", species='" + species + '\'' +
                ", ownerId=" + ownerId +
                '}';
    }
}
