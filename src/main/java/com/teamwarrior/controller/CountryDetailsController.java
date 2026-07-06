package com.teamwarrior.controller;

import com.teamwarrior.entity.Country;
import com.teamwarrior.service.CountryService;
import jakarta.inject.Inject;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NoArgsConstructor;

import java.io.IOException;

@WebServlet("/details")
@NoArgsConstructor
public class CountryDetailsController extends ApplicationBaseServlet {

    @Inject
    private CountryService countryService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Long countryId = Long.parseLong(request.getParameter("countryId"));
        Country country = countryService.findById(countryId);
        request.setAttribute("country", country);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/pages/details.jsp");
        dispatcher.forward(request, response);
    }
}
