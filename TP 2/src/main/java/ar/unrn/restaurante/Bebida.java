package ar.unrn.restaurante;

public class Bebida extends Producto{

    public Bebida(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public double calcularBedidas(){
        return this.calcularSubTotal();
    }
}
