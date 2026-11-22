package mk.ukim.finki.wp.lab.bootstrap;


import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.League;
import mk.ukim.finki.wp.lab.model.Player;
import mk.ukim.finki.wp.lab.model.Team;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Team> teams = null;
    public static List<Player> players = null;
    public static List<League> leagues = null;

    @PostConstruct
    public void init() {
        leagues = new ArrayList<>();
        leagues.add(new League(1L, "Ligue 1", "France", "Top division of French football"));
        leagues.add(new League(2L, "La Liga", "Spain", "Top division of Spanish football"));
        leagues.add(new League(3L, "Premier League", "England", "Top division of English football"));

        teams = new ArrayList<>();
        teams.add(0, new Team(0L, "Paris Saint Germain", "Paris", new ArrayList<>(), leagues.get(0)));
        teams.add(1, new Team(1L, "Real Madrid", "Madrid", new ArrayList<>(), leagues.get(1)));
        teams.add(2, new Team(2L, "Atletico Madrid", "Madrid", new ArrayList<>(), leagues.get(1)));
        teams.add(3, new Team(3L, "Liverpool FC", "Liverpool", new ArrayList<>(), leagues.get(2)));
        teams.add(4, new Team(4L, "Manchester City", "Manchester", new ArrayList<>(), leagues.get(2)));

        players = new ArrayList<>();
        players.add(0, new Player("1000", "Cristiano", "Ronaldo","Left Wing", 7));
        players.add(1, new Player("1001", "Kylian", "Mbappe","Striker", 9));
        players.add(2, new Player("1002", "Kvicha", "Kvaratskhelia","Left Wing", 7));
        players.add(3, new Player("1003", "Vitor", "Ferreira","Mid Field", 17));
        players.add(4, new Player("1004", "Ousmane", "Dembele","Striker", 10));
        players.add(5, new Player("1005", "Achraf", "Hakimi","Right Back", 2));
        players.add(6, new Player("1006", "Fabian", "Ruiz","Mid Field", 8));
        players.add(7, new Player("1007", "Desire", "Doue","Right Wing", 14));
        players.add(8, new Player("1008", "Ferran", "Torres","Striker", 9));
        players.add(9, new Player("1009", "Neymar", "Jr","Left Wing", 10));
    }
}
