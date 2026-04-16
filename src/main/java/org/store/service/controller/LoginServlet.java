package org.store.service.controller;


import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.*;
import org.store.service.data.UserRepository;
import org.store.service.model.User;
import org.store.service.util.TokenUtil;

import java.io.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        BufferedReader reader = request.getReader();
        StringBuilder sb = new StringBuilder();
        String line;

        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }

        String body = sb.toString();

        String email = body.split("\"email\":\"")[1].split("\"")[0];
        String password = body.split("\"password\":\"")[1].split("\"")[0];

        User foundUser = null;

        for (User user : UserRepository.users) {
            if (user.getEmail().equals(email) &&
                    user.getPasswort().equals(password)) {

                foundUser = user;
                break;
            }
        }

        if (foundUser != null) {

            String token = TokenUtil.generateToken();


            request.getServletContext().setAttribute(token, foundUser);

            response.setContentType("application/json");
            response.getWriter().write("{\"token\":\"" + token + "\"}");

        } else {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        }
        //

    }
}