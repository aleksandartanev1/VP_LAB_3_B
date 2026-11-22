package mk.ukim.finki.wp.lab.web.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.service.PlayerService;
import mk.ukim.finki.wp.lab.service.TeamService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;

@WebServlet(name = "PlayerServlet", urlPatterns = "/servlet/players")
public class PlayerServlet extends HttpServlet {
    private final PlayerService playerService;
    private final TeamService teamService;
    private final SpringTemplateEngine templateEngine;

    public PlayerServlet(PlayerService playerService, TeamService teamService,
                         SpringTemplateEngine templateEngine) {
        this.playerService = playerService;
        this.teamService = teamService;
        this.templateEngine = templateEngine;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String teamId = req.getParameter("teamId");
        if (teamId == null) {
            resp.sendRedirect("/servlet/teams");
            return;
        }

        Team team;
        try {
            team = teamService.findById(Long.parseLong(teamId));
        } catch (IllegalArgumentException e) {
            resp.sendRedirect("/servlet/teams");
            return;
        }

        IWebExchange exchange = JakartaServletWebApplication
                .buildApplication(getServletContext())
                .buildExchange(req, resp);
        WebContext context = new WebContext(exchange);
        context.setVariable("team", team);
        context.setVariable("players", playerService.listPlayers());
        String errorMessage = req.getParameter("errorMessage");
        context.setVariable("hasError", errorMessage != null && !errorMessage.isEmpty());
        context.setVariable("errorMessage", errorMessage);
        context.setVariable("basePath", "/servlet");
        templateEngine.process("playersList.html", context, resp.getWriter());
    }
}