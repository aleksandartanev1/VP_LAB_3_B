package mk.ukim.finki.wp.lab.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mk.ukim.finki.wp.lab.model.Team;
import mk.ukim.finki.wp.lab.service.PlayerService;
import mk.ukim.finki.wp.lab.service.TeamService;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.spring6.ISpringTemplateEngine;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.web.IWebExchange;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "TeamListServlet", urlPatterns = "/servlet/teams")
public class TeamListServlet extends HttpServlet {

    private final TeamService teamService;
    private final PlayerService playerService;
    private final SpringTemplateEngine templateengine;

    public TeamListServlet(TeamService teamService, PlayerService playerService, SpringTemplateEngine templateengine) {
        this.teamService = teamService;
        this.playerService = playerService;
        this.templateengine = templateengine;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        IWebExchange webExchange = JakartaServletWebApplication
                .buildApplication(getServletContext())
                .buildExchange(req, resp);
        WebContext context = new WebContext(webExchange);
        List<Team> teams = teamService.listTeams();
        context.setVariable("teams", teams);
        context.setVariable("basePath", "/servlet");
        templateengine.process("listTeams.html", context, resp.getWriter());

    }
}
