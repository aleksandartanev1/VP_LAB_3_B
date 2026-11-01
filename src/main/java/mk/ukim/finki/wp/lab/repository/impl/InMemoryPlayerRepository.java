package mk.ukim.finki.wp.lab.repository.impl;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Player;
import mk.ukim.finki.wp.lab.repository.PlayerRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryPlayerRepository implements PlayerRepository {
    @Override
    public List<Player> findAll() {
        return DataHolder.players;
    }

    @Override
    public Optional<Player> findByPlayerId(String playerId) {

        List<Player> players = DataHolder.players;
        for (Player checkplayer : players) {
            if (checkplayer.getPlayerId().equals(playerId)) {
                return Optional.of(checkplayer);
            }
        }

        return Optional.empty();
    }
}
