package com.teamwarrior.controller;

import com.teamwarrior.service.CountryService;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NoArgsConstructor;

import java.io.IOException;

@WebServlet("/")
@NoArgsConstructor
public class CountryHomeController extends ApplicationBaseServlet {

    @Inject
    private CountryService countryService;

    private static final int DEFAULT_PAGE = 0;
    private static final int DEFAULT_SIZE = 10;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        int page = DEFAULT_PAGE;
        int size = DEFAULT_SIZE;
        try {
            String pageParam = request.getParameter("page");
            if (pageParam != null) {
                page = Integer.parseInt(pageParam);
            }
            String sizeParam = request.getParameter("size");
            if (sizeParam != null) {
                size = Integer.parseInt(sizeParam);
            }
            request.setAttribute("countries", countryService.findAll(page, size));
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Page and size must be valid numbers.");
        } catch (IllegalArgumentException e) {
            request.setAttribute("error", e.getMessage());
        }
        request.setAttribute("home", "Home Page");
        request.setAttribute("currentPage", page);
        request.setAttribute("pageSize", size);
        request.setAttribute("totalRecords", countryService.count());
        request.getRequestDispatcher("/pages/home.jsp")
                .forward(request, response);
    }
}
