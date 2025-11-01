package org.bea.webapp.cookies.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.bea.webapp.cookies.services.LoginServiceImpl;

import java.io.IOException;
import java.util.Optional;


@WebServlet("/logout")
public class LogOutSessionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        LoginServiceImpl loginService = new LoginServiceImpl();

        Optional<String> optionalSesion= loginService.getsSesionUsername(req);

        Optional<String> optionalSesionPassword = loginService.getsSesionPassword(req);

        if(optionalSesion.isPresent() && optionalSesionPassword.isPresent() ) {
             req.getSession().removeAttribute("username");
             req.getSession().removeAttribute("password");
        }

        resp.sendRedirect(req.getContextPath() + "/index.html");

    }
}
