package org.store.service.controller;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.store.service.data.ArtikelRepository;
import org.store.service.model.Artikel;

import java.io.BufferedReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;

@WebServlet("/artikelerstellen")
public class ArtikelErstellenServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("application/json");

        // ---------------- AUTH ----------------
        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("{\"message\":\"Unauthorized\"}");
            return;
        }

        String token = authHeader.substring(7);
        Object user = request.getServletContext().getAttribute(token);

        if (user == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("{\"message\":\"Invalid token\"}");
            return;
        }

        // ---------------- JSON PARSE ----------------
        BufferedReader reader = request.getReader();
        Gson gson = new Gson();

        Type type = new TypeToken<Map<String, String>>() {}.getType();
        Map<String, String> data = gson.fromJson(reader, type);

        if (data == null) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"message\":\"Invalid JSON\"}");
            return;
        }

        // ---------------- MAPPING ----------------
        Artikel artikel = new Artikel(
                data.get("kunde"),          // name
                data.get("beschreibung"),
                data.get("bild"),
                data.get("nummer"),         // telefon
                data.get("preis"),
                data.get("ort"),
                data.get("typ")
        );

        // ---------------- SAVE ----------------
        ArtikelRepository.addArtikel(artikel);

        // ---------------- RESPONSE ----------------
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().write("{\"message\":\"Artikel erstellt\"}");
    }
}