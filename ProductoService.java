package org.bea.webapp.cookies.services;

import org.bea.webapp.cookies.models.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> getAllProducts();

    Optional<Producto> getProductoById(String s);

    List<Producto> getAllProducto();
}
