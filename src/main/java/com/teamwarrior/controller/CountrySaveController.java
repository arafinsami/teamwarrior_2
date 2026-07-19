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

@NoArgsConstructor
@WebServlet("/save")
public class CountrySaveController extends ApplicationBaseServlet {

    @Inject
    private CountryService countryService;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("pageTitle", "Add Country");
        RequestDispatcher dispatcher = request.getRequestDispatcher("/pages/create.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws IOException {
        Country country = Country.builder()
                .countryName(request.getParameter("countryName"))
                .continent(request.getParameter("continent"))
                .build();
        countryService.save(country);
        response.sendRedirect(request.getContextPath() + "/");
    }
}
