package org.bea.webapp.cookies.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.bea.webapp.cookies.models.Carro;
import org.bea.webapp.cookies.models.Producto;
import org.bea.webapp.cookies.services.ProductoService;
import org.bea.webapp.cookies.services.ProductoServiceImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/carro")
public class CarroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ProductoService productoService = new ProductoServiceImpl();
        List<Producto> producto = productoService.getAllProducto();
        HttpSession session = req.getSession();

        if (session.getAttribute("username") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
//carrito guardado
        Carro carro = (Carro) session.getAttribute("carro");

        req.setAttribute("carro", carro);
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.print("<table>");
        out.print("<tr>");
        out.print("<th>Id</th>");
        out.print("<th>Nombre</th>");
        out.print("<th>Tipo</th>");
        out.print("<th>Precio</th>");
        out.print("<th>Total</th>");
        out.print("<tr>");
        producto.forEach(product -> {
            out.print("<td>" + product.getId() + "</td>");
            out.print("<td>" + product.getNombre() + "</td>");
            out.print("<td>" + product.getTipo() + "</td>");
            out.print("<td>" + product.getPrecio() + "</td>");

            out.print("<tr>");
        });
        out.println("</table>");
    }
}
