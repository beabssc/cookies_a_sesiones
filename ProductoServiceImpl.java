package org.bea.webapp.cookies.services;

import org.bea.webapp.cookies.models.Producto;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImpl implements ProductoService{

    @Override
    public List<Producto> getAllProducts() {
        return Arrays.asList(
                new Producto(1L, "notebook", "computacion", 175000),
                new Producto(2L, "mesa escritorio", "oficina", 100000),
                new Producto(3L, "teclado mecanico", "computacion", 40000)
        );
    }

    @Override
    public Optional<Producto> getProductoById(String id) {
        try {
            Long idLong = Long.parseLong(id);

            for (Producto p : getAllProducts()) {
                if (p.getId().equals(idLong)) {
                    return Optional.of(p);
                }
            }

            return Optional.empty();

        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Producto> getAllProducto() {
        return List.of();
    }

}

