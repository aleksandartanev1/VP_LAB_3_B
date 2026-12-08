package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.League;
import mk.ukim.finki.wp.lab.model.Player;
import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.repository.LeagueRepository;
import mk.ukim.finki.wp.lab.repository.PlayerRepository;
import mk.ukim.finki.wp.lab.repository.TeamRepository;
import mk.ukim.finki.wp.lab.service.TeamService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        return teamRepository.findAll();
    }

    @Override
    public List<Team> findAllByLeague(Long leagueId) {
        return teamRepository.findAllByLeague_Id(leagueId);
    }

    @Override
    public Team findById(Long id) {
        return teamRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("ID NOT FOUND"));
    }

    @Override
    @Transactional
    public Team addPlayerToTeam(Long teamId, Long playerId) {
        if (playerId == null) {
            throw new IllegalArgumentException("Please select a player");
        }
        Team team = teamRepository.findById(teamId).orElseThrow(() -> new IllegalArgumentException("TEAM ID DOES NOT EXIST"));
        Player player = playerRepository.findByPlayerId(playerId).orElseThrow(() -> new IllegalArgumentException("PLAYER ID DOES NOT EXIST"));


        if (player.getTeam() != null) {
            throw new IllegalArgumentException("Player already plays for " + player.getTeam().getName());
        }

        boolean jerseyTaken = team.getPlayers().stream().anyMatch(p -> p.getJerseyNumber() == player.getJerseyNumber());

        if (jerseyTaken) {
            throw new IllegalArgumentException("Jersey number " + player.getJerseyNumber() + " is already taken in this team");
        }

        player.setTeam(team);
        team.getPlayers().add(player);
        playerRepository.save(player);
        return teamRepository.save(team);
    }

    @Override
    public Team create(String name, String city, Long leagueId) {
        validate(name, city);
        League league = findLeague(leagueId);


        return teamRepository.save(new Team(name, city, league));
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
    @Transactional
    public void deleteById(Long id) {
        teamRepository.findById(id).ifPresent(team -> {
            for (Player player : team.getPlayers()) {
                player.setTeam(null);
                playerRepository.save(player);
            }
            team.getPlayers().clear();
            teamRepository.delete(team);
        });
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
