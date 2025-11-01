package org.bea.webapp.cookies.models;
//Aquí calculo el total y los ItemCarro
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

    public class Carro {
        private List<ItemCarro> items = new ArrayList<>();

        public void addItem(Producto producto) {

            Optional<ItemCarro> existente = items.stream()
                    .filter(i -> i.getProducto().getId().equals(producto.getId()))
                    .findFirst();

            if (existente.isPresent()) {
                existente.get().aumentarCantidad();
            } else {
                items.add(new ItemCarro(producto));
            }
        }

        public List<ItemCarro> getItems() {
            return items;
        }

        public int getTotal() {
            return items.stream()
                    .mapToInt(ItemCarro::getImporte)
                    .sum();
        }
    }

