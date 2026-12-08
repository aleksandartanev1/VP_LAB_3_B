package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    List<Team> findAllByLeague_Id(Long leagueId);
}
