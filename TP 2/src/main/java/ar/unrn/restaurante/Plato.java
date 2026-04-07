package ar.unrn.restaurante;

public class Plato extends Producto{

    public Plato(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double calcularPlatos(){
        return calcularSubTotal();
    }
}
