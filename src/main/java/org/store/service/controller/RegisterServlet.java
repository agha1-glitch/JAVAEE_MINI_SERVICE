package org.store.service.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.store.service.data.UserRepository;
import org.store.service.model.User;

import java.io.BufferedReader;
import java.io.IOException;

@WebServlet("/registrieren")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        BufferedReader reader = request.getReader();
        StringBuilder sb = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }

        String body = sb.toString();

        String vorname = body.split("\"vorname\":\"")[1].split("\"")[0];
        String nachname = body.split("\"nachname\":\"")[1].split("\"")[0];
        String email = body.split("\"email\":\"")[1].split("\"")[0];
        String passwort = body.split("\"passwort\":\"")[1].split("\"")[0];
        String accountTyp = body.split("\"accountTyp\":\"")[1].split("\"")[0];

        User profil = new User(vorname, nachname, email, passwort, accountTyp);

        // speichern
        UserRepository.users.add(profil);

        response.setContentType("application/json");
        response.getWriter().write("{\"message\":\"Registrierung erfolgreich\"}");
    }
}