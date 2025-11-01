package org.bea.webapp.cookies.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.bea.webapp.cookies.services.LoginService;
import org.bea.webapp.cookies.services.LoginServiceImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

@WebServlet({"/login", "/login.html"})
public class LoginSessionServlet extends HttpServlet {
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        LoginService loginService = new LoginServiceImpl();
        Optional<String> optionalSesionUsername = loginService.getsSesionUsername(req);
        Optional<String> optionalSesionPassword = loginService.getsSesionPassword(req);

        if(optionalSesionUsername.isPresent()  && optionalSesionPassword.isPresent()) {
            resp.setContentType("text/html");
            PrintWriter out = resp.getWriter();
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("    <head>");
            out.println("        <meta charset = \"UTF-8\">");
            out.println("        <title></title>");
            out.println("    </head>");
            out.println("    <body>");
            out.println("        <h1>Hola " + optionalSesionUsername.get() + " ya has iniciado sesión anteriormente</h1>");
            out.println("        <p><a href=' " + req.getContextPath() + "/index.html'>Volver</a></p>");
            out.println("        <p><a href=' " + req.getContextPath() + "/logout'>Cerrar Sesión.</a></p>");
            out.println("    </body>");
            out.println("</html>");
        } else {
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if(USERNAME.equals(username) && PASSWORD.equals(password)) {


            HttpSession session = req.getSession();
            req.getSession(true);
            session.setAttribute("username", username);
            session.setAttribute("password", password);
            resp.sendRedirect(req.getContextPath() + "/login");

        } else {
            // resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Lo sentimos, no estás autorizado para acceder a esta página");
        }

    }


}
