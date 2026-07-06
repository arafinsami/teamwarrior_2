package com.teamwarrior.controller;

import com.teamwarrior.service.CountryService;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NoArgsConstructor;

import java.io.IOException;

@WebServlet("/delete")
@NoArgsConstructor
public class CountryDeleteController extends ApplicationBaseServlet {

    @Inject
    private CountryService countryService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long countryId = Long.parseLong(request.getParameter("countryId"));
        countryService.delete(countryId);
        response.sendRedirect("/");
    }
}
