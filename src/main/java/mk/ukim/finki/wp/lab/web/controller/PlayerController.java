package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.service.PlayerService;
import mk.ukim.finki.wp.lab.service.TeamService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PlayerController {

    private final PlayerService playerService;
    private final TeamService teamService;

    public PlayerController(PlayerService playerService, TeamService teamService) {
        this.playerService = playerService;
        this.teamService = teamService;
    }

    @GetMapping("/players")
    public String getPlayersPage(@RequestParam(required = false) Long teamId,
                                 @RequestParam(required = false) String errorMessage,
                                 Model model) {
        if (teamId == null) {
            return "redirect:/teams";
        }
        Team team;
        try {
            team = teamService.findById(teamId);
        } catch (IllegalArgumentException e) {
            return "redirect:/teams";
        }

        model.addAttribute("team", team);
        model.addAttribute("players", playerService.listPlayers());
        if (errorMessage != null && !errorMessage.isEmpty()) {
            model.addAttribute("hasError", true);
            model.addAttribute("errorMessage", errorMessage);
        }
        return "playersList";
    }
}
