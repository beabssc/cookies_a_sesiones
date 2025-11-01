package org.bea.webapp.cookies.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.bea.webapp.cookies.models.Producto;
import org.bea.webapp.cookies.services.LoginService;
import org.bea.webapp.cookies.services.LoginServiceImpl;
import org.bea.webapp.cookies.services.ProductoService;
import org.bea.webapp.cookies.services.ProductoServiceImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Optional;

@WebServlet({"/productos.html", "/productos"})
public class ProductoSessionServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        ProductoService productoService = new ProductoServiceImpl();
        List<Producto> productos = productoService.getAllProducts();

        LoginService loginService = new LoginServiceImpl();
        Optional<String> optionalSesionusername = loginService.getsSesionUsername(req);
        Optional<String> optionalSesionpassword = loginService.getsSesionPassword(req);

        resp.setContentType("text/html");


        PrintWriter out = resp.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("    <head>");
        out.println("        <meta charset = \"UTF-8\">");
        out.println("        <title>Lista de Productos</title>");
        out.println("    </head>");
        out.println("    <body>");
        out.println("        <h1>Lista de Productos</h1>");


        out.println("        <table>");

        out.println("            <tr>");
        out.println("                <th>Id</th>");
        out.println("                <th>Nombre</th>");
        out.println("                <th>Tipo</th>");
        out.println("                <th>Precio</th>");
        out.println("            </tr>");

        productos.forEach(p -> {
            out.println("            <tr>");
            out.println("                <td>" + p.getId() + "</td>");
            out.println("                <td>" + p.getNombre() + "</td>");
            out.println("                <td>" + p.getTipo() + "</td>");

            if(optionalSesionusername.isPresent() && optionalSesionpassword.isPresent() ) {
                out.println("                <td>" + p.getPrecio() + "</td>");
            }
            out.println("            </tr>");
        });

        out.println("        </table>");
        if(optionalSesionusername.isPresent() && optionalSesionpassword.isPresent()) {
            out.println("        <p><a href=' " + req.getContextPath() + "/logout'>Cerrar Sesión.</a></p>");
    }
        out.println("    </body>");
        out.println("</html>");

    }
}
