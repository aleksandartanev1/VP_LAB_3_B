package mk.ukim.finki.wp.lab.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;


@Data
@AllArgsConstructor
public class Team {
    Long id;
    String name;
    String city;
    List<Player> players;
    private League league;

    // Constructor used when creating a new team: the id is generated automatically
    public Team(String name, String city, List<Player> players, League league) {
        this.id = (long) (Math.random() * 1000);
        this.name = name;
        this.city = city;
        this.players = players;
        this.league = league;
    }
}
