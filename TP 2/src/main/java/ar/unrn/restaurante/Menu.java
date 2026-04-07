package ar.unrn.restaurante;

import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<Producto> catalogo;

    public Menu() {
        this.catalogo = new ArrayList<>();
        this.inicializarMenu();
    }

    private void inicializarMenu() {
        catalogo.add(new Bebida("Coca Cola", 1200));
        catalogo.add(new Bebida("Agua", 800));

        catalogo.add(new Plato("Bife", 5500));
        catalogo.add(new Plato("Papas Fritas", 2000));
    }

    public void mostrarMenu() {
        System.out.println("MENU RESTAURANTE:");
        catalogo.stream()
                .forEach(p -> System.out.println(p.getNombre() + ": $" + p.getPrecio()));
    }

    public Producto buscarProducto(String nombre) {
        return catalogo.stream()
                .filter(p -> p.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + nombre));
    }

}
