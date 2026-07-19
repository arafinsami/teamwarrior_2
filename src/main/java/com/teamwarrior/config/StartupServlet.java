package com.teamwarrior.config;

import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@WebServlet(urlPatterns = "/startup", loadOnStartup = 1)
public class StartupServlet extends HttpServlet {

    @Inject
    private JpaConfig jpaConfig;

    @Override
    public void init() throws ServletException {
        super.init();
        jpaConfig.produceEntityManager().close();
        log.info("JPA initialized.");
    }
}
