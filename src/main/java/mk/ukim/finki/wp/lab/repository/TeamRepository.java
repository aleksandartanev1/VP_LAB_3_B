package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Team;

import java.util.List;
import java.util.Optional;

public interface TeamRepository {
    List<Team> findall();
    Optional<Team> findById(Long id);
    Team save(Team team);
    void deleteById(Long id);
}
