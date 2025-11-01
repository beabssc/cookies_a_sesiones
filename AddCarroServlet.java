 package org.bea.webapp.cookies.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.bea.webapp.cookies.models.*;
import org.bea.webapp.cookies.services.ProductoService;
import org.bea.webapp.cookies.services.ProductoServiceImpl;

import java.io.IOException;
import java.util.Optional;

    @WebServlet("/add-carro")
    public class AddCarroServlet extends HttpServlet {

        private ProductoService service = new ProductoServiceImpl();

        @Override
        protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

            HttpSession session = req.getSession();

            // solo puede añadir el user activo
            if (session.getAttribute("username") == null) {
                resp.sendRedirect("login.jsp");
                return;
            }
//uso Optional para evitar errores si devuelve null
            Optional<String> idProd = Optional.ofNullable(req.getParameter("id"));
//Busco producto usando Optional
            if(idProd.isPresent()) {
                Optional<Producto> producto = service.getProductoById(idProd.get());

                if(producto.isPresent()) {
                    Carro carro = (Carro) session.getAttribute("carro");

                    if(carro == null) {
                        carro = new Carro();
                        session.setAttribute("carro", carro);
                    }
                    carro.addItem(producto.get());
                }
            }
            resp.sendRedirect("carro");
        }
    }

