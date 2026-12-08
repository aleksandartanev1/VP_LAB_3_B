package mk.ukim.finki.wp.lab.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long playerId;

    private String firstName;
    private String lastName;
    private String position;
    private int jerseyNumber;

    // the team this player plays for (null = no team); owner of the relation
    @ManyToOne
    private Team team;

    // no playerId: the database generates it
    public Player(String firstName, String lastName, String position, int jerseyNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.jerseyNumber = jerseyNumber;
    }
}
