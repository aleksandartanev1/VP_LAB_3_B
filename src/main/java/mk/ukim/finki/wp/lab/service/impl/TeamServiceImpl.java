package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Player;
import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.repository.PlayerRepository;
import mk.ukim.finki.wp.lab.repository.TeamRepository;
import mk.ukim.finki.wp.lab.service.TeamService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamServiceImpl implements TeamService {
    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;

    public TeamServiceImpl(TeamRepository teamRepository, PlayerRepository playerRepository) {
        this.teamRepository = teamRepository;
        this.playerRepository = playerRepository;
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
}
