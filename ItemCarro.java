package org.bea.webapp.cookies.models;

public class ItemCarro {

    private Producto producto;
    private int cantidad;

    public ItemCarro(Producto producto) {
        this.producto = producto;
        this.cantidad = 1;
    }

    public void aumentarCantidad() {
        this.cantidad++;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getImporte() {
        return producto.getPrecio() * cantidad;
    }
}

