package mk.ukim.finki.wp.lab.repository.impl;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.repository.TeamRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;


@Repository
public class InMemoryTeamRepository implements TeamRepository {


    @Override
    public List<Team> findall() {
        return DataHolder.teams;
    }

    @Override
    public Optional<Team> findById(Long id) {

        List<Team> teams = DataHolder.teams;
        for (Team checkteam : teams) {
            if (Objects.equals(checkteam.getId(), id))
                return Optional.of(checkteam);
        }

        return Optional.empty();
    }

    @Override
    public Team save(Team team) {
        Optional<Team> existingTeam = findById(team.getId());
        if (existingTeam.isPresent()) {
            int index = DataHolder.teams.indexOf(existingTeam.get());
            DataHolder.teams.set(index, team);
        } else {
            DataHolder.teams.add(team);
        }

        return team;
    }

    @Override
    public void deleteById(Long id) {
        DataHolder.teams.removeIf(t -> Objects.equals(t.getId(), id));
    }
}
