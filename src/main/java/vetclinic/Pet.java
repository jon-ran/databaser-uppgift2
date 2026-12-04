package vetclinic;

import jakarta.persistence.*;

@Entity
@Table(name = "pet")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pet_id")
    private int petId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "species")
    private String species;

    @Column(name = "owner_id")
    private int ownerId;

    public Pet() {
    }

    public int getPetId() {
        return petId;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getOwnerId() {
        return ownerId;
    }

    @Override
    public String toString() {
        return petId + " | " + name + " | " +
                species + " | Ägare ID: " + ownerId;
    }
}

