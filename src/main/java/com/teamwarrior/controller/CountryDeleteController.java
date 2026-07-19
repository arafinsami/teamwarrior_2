package com.teamwarrior.controller;

import com.teamwarrior.service.CountryService;
import jakarta.inject.Inject;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NoArgsConstructor;

import java.io.IOException;

@NoArgsConstructor
@WebServlet("/delete")
public class CountryDeleteController extends ApplicationBaseServlet {

    @Inject
    private CountryService countryService;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long countryId = Long.parseLong(request.getParameter("countryId"));
        countryService.delete(countryId);
        response.sendRedirect("/");
    }
}
