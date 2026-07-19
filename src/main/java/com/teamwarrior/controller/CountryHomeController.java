package com.teamwarrior.controller;

import com.teamwarrior.entity.Country;
import com.teamwarrior.service.CountryService;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.List;

@WebServlet("/")
@NoArgsConstructor
public class CountryHomeController extends ApplicationBaseServlet {

    @Inject
    private CountryService countryService;

    private static final int PAGE_SIZE = 10;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {
        int page = 0;
        String country = request.getParameter("country");
        String continent = request.getParameter("continent");
        try {
            String pageParam = request.getParameter("page");
            if (pageParam != null && !pageParam.isBlank()) {
                page = Integer.parseInt(pageParam);
            }
            List<Country> countries;
            long totalRecords;
            boolean searching = (country != null && !country.trim().isEmpty())
                    || (continent != null && !continent.trim().isEmpty());
            if (searching) {
                countries = countryService.search(country, continent, page, PAGE_SIZE);
                totalRecords = countryService.countSearch(country, continent);
            } else {
                countries = countryService.findAll(page, PAGE_SIZE);
                totalRecords = countryService.count();
            }
            int totalPages = (int) Math.ceil((double) totalRecords / PAGE_SIZE);
            request.setAttribute("countries", countries);
            request.setAttribute("country", country);
            request.setAttribute("continent", continent);
            request.setAttribute("currentPage", page);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("totalRecords", totalRecords);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid page number.");
        }
        request.getRequestDispatcher("/pages/home.jsp")
                .forward(request, response);
    }
}
