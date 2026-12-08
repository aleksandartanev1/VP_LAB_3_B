package mk.ukim.finki.wp.lab.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.service.TeamService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet(name = "TeamDetailsServlet", urlPatterns = "/servlet/teamDetails")
public class TeamDetailsServlet extends HttpServlet {

    private final TeamService teamService;
    private final SpringTemplateEngine springTemplateEngine;

    public TeamDetailsServlet(TeamService teamService, SpringTemplateEngine springTemplateEngine) {
        this.teamService = teamService;
        this.springTemplateEngine = springTemplateEngine;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Team team;
        try {
            team = teamService.findById(Long.parseLong(req.getParameter("teamId")));
        } catch (IllegalArgumentException e) {
            resp.sendRedirect("/servlet/teams");
            return;
        }

        IWebExchange exchange = JakartaServletWebApplication
                .buildApplication(getServletContext())
                .buildExchange(req, resp);
        WebContext context = new WebContext(exchange);
        context.setVariable("team", team);
        context.setVariable("basePath", "/servlet");
        springTemplateEngine.process("teamDetails.html", context, resp.getWriter());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String teamId = req.getParameter("teamId");
        String playerId = req.getParameter("playerId");
        try {
            // no player selected -> null, so the service throws the "select a player" message
            Long parsedPlayerId = (playerId == null || playerId.isBlank()) ? null : Long.parseLong(playerId);
            teamService.addPlayerToTeam(Long.parseLong(teamId), parsedPlayerId);
            resp.sendRedirect("/servlet/teamDetails?teamId=" + teamId);
        } catch (IllegalArgumentException e) {
            String message = URLEncoder.encode(String.valueOf(e.getMessage()), StandardCharsets.UTF_8);
            resp.sendRedirect("/servlet/players?teamId=" + teamId + "&errorMessage=" + message);
        }
    }
}
