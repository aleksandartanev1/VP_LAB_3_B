package mk.ukim.finki.wp.lab.bootstrap;


import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.League;
import mk.ukim.finki.wp.lab.model.Player;
import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.repository.LeagueRepository;
import mk.ukim.finki.wp.lab.repository.PlayerRepository;
import mk.ukim.finki.wp.lab.repository.TeamRepository;
import org.springframework.stereotype.Component;

@Component
public class DataHolder {
    private final LeagueRepository leagueRepository;
    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;

    public DataHolder(LeagueRepository leagueRepository,
                      TeamRepository teamRepository,
                      PlayerRepository playerRepository) {
        this.leagueRepository = leagueRepository;
        this.teamRepository = teamRepository;
        this.playerRepository = playerRepository;
    }

    @PostConstruct
    public void init() {

        if (leagueRepository.count() == 0) {
            leagueRepository.save(new League("Ligue 1", "France", "Top division of French football"));
            leagueRepository.save(new League("La Liga", "Spain", "Top division of Spanish football"));
            leagueRepository.save(new League("Premier League", "England", "Top division of English football"));
        }

        if (teamRepository.count() == 0) {
            League ligue1 = leagueRepository.findByName("Ligue 1").orElseThrow();
            League laLiga = leagueRepository.findByName("La Liga").orElseThrow();
            League premierLeague = leagueRepository.findByName("Premier League").orElseThrow();

            teamRepository.save(new Team("Paris Saint Germain", "Paris", ligue1));
            teamRepository.save(new Team("Real Madrid", "Madrid", laLiga));
            teamRepository.save(new Team("Atletico Madrid", "Madrid", laLiga));
            teamRepository.save(new Team("Liverpool FC", "Liverpool", premierLeague));
            teamRepository.save(new Team("Manchester City", "Manchester", premierLeague));
        }

        if (playerRepository.count() == 0) {
            playerRepository.save(new Player("Cristiano", "Ronaldo", "Left Wing", 7));
            playerRepository.save(new Player("Kylian", "Mbappe", "Striker", 9));
            playerRepository.save(new Player("Kvicha", "Kvaratskhelia", "Left Wing", 7));
            playerRepository.save(new Player("Vitor", "Ferreira", "Mid Field", 17));
            playerRepository.save(new Player("Ousmane", "Dembele", "Striker", 10));
            playerRepository.save(new Player("Achraf", "Hakimi", "Right Back", 2));
            playerRepository.save(new Player("Fabian", "Ruiz", "Mid Field", 8));
            playerRepository.save(new Player("Desire", "Doue", "Right Wing", 14));
            playerRepository.save(new Player("Ferran", "Torres", "Striker", 9));
            playerRepository.save(new Player("Neymar", "Jr", "Left Wing", 10));
        }
    }
}
