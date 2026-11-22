package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.League;
import mk.ukim.finki.wp.lab.model.Player;
import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.repository.LeagueRepository;
import mk.ukim.finki.wp.lab.repository.PlayerRepository;
import mk.ukim.finki.wp.lab.repository.TeamRepository;
import mk.ukim.finki.wp.lab.service.TeamService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TeamServiceImpl implements TeamService {
    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;
    private final LeagueRepository leagueRepository;

    public TeamServiceImpl(TeamRepository teamRepository,
                           PlayerRepository playerRepository,
                           LeagueRepository leagueRepository) {
        this.teamRepository = teamRepository;
        this.playerRepository = playerRepository;
        this.leagueRepository = leagueRepository;
    }

    @Override
    public List<Team> listTeams() {
        return teamRepository.findall();
    }

    @Override
    public Team findById(Long id) {
        return teamRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("ID NOT FOUND"));
    }

    @Override
    public Team addPlayerToTeam(Long teamId, String playerId) {
        if (playerId == null || playerId.isBlank()) {
            throw new IllegalArgumentException("Please select a player");
        }
        Team team = teamRepository.findById(teamId).orElseThrow(() -> new IllegalArgumentException("TEAM ID DOES NOT EXIST"));
        Player player = playerRepository.findByPlayerId(playerId).orElseThrow(() -> new IllegalArgumentException("PLAYER ID DOES NOT EXIST"));

        teamRepository.findall().stream()
                .filter(t -> t.getPlayers().contains(player))
                .findFirst()
                .ifPresent(t -> {
                    throw new IllegalArgumentException("Player already plays for " + t.getName());
                });

        boolean jerseyTaken = team.getPlayers().stream().anyMatch(p -> p.getJerseyNumber() == player.getJerseyNumber());

        if (jerseyTaken) {
            throw new IllegalArgumentException("Jersey number " + player.getJerseyNumber() + " is already taken in this team");
        }

        team.getPlayers().add(player);
        return teamRepository.save(team);
    }

    @Override
    public Team create(String name, String city, Long leagueId) {
        validate(name, city);
        League league = findLeague(leagueId);

        Team team = new Team(name, city, new ArrayList<>(), league);
        // make sure the generated id is not already used by another team
        while (teamRepository.findById(team.getId()).isPresent()) {
            team.setId((long) (Math.random() * 1000));
        }
        return teamRepository.save(team);
    }

    @Override
    public Team update(Long id, String name, String city, Long leagueId) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Team with id " + id + " does not exist"));
        validate(name, city);
        League league = findLeague(leagueId);

        team.setName(name);
        team.setCity(city);
        team.setLeague(league);
        // the team's players stay unchanged
        return teamRepository.save(team);
    }

    @Override
    public void deleteById(Long id) {
        teamRepository.deleteById(id);
    }

    private void validate(String name, String city) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Team name cannot be empty");
        }
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be empty");
        }
    }

    private League findLeague(Long leagueId) {
        if (leagueId == null) {
            throw new IllegalArgumentException("League must be selected");
        }
        return leagueRepository.findById(leagueId)
                .orElseThrow(() -> new IllegalArgumentException("League with id " + leagueId + " does not exist"));
    }
}
