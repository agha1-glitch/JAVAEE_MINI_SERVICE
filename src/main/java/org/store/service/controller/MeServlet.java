package org.store.service.controller;



import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.store.service.model.User;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/me")
public class MeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("application/json");

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String token = authHeader.substring(7);

        User profil = (User) request.getServletContext().getAttribute(token);

        if (profil == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String json = """
        {
            "vorname":"%s",
            "nachname":"%s",
            "email":"%s",
            "passwort":"%s",
            "accountTyp":"%s"
        }
        """.formatted(
                profil.getVorname(),
                profil.getNachname(),
                profil.getEmail(),
                profil.getPasswort(),
                profil.getRole()
        );

        response.getWriter().write(json);
    }
}