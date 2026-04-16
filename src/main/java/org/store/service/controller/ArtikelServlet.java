package org.store.service.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import com.google.gson.Gson;
import org.store.service.data.ArtikelRepository;
import org.store.service.model.Artikel;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
@WebServlet("/artikel")
public class ArtikelServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String token = authHeader.substring(7);

        Object user = request.getServletContext().getAttribute(token);

        if (user == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        response.setContentType("application/json");

        List<Artikel> artikelListe = ArtikelRepository.getAll();

        Gson gson = new Gson();
        String json = gson.toJson(artikelListe);

        response.getWriter().write(json);
    }
}