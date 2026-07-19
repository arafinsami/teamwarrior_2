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
@WebServlet("/update")
public class CountryUpdateController extends ApplicationBaseServlet {

    @Inject
    private CountryService countryService;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {
        Long countryId = Long.parseLong(request.getParameter("countryId"));
        Country country = countryService.findById(countryId);
        if (country == null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }
        request.setAttribute("pageTitle", "Update Country");
        request.setAttribute("country", country);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/pages/update.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws IOException {
        Country country = Country.builder()
                .countryId(Long.parseLong(request.getParameter("countryId")))
                .countryName(request.getParameter("countryName"))
                .continent(request.getParameter("continent"))
                .build();
        countryService.update(country);
        response.sendRedirect(request.getContextPath() + "/");
    }
}
