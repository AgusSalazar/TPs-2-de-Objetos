package ar.unrn.restaurante;

public abstract class Producto {
    protected String nombre;
    protected double precio;
    private int cantidad;

    public Producto(String nombre, double precio){
        verificarPrecio(precio);
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = 0;
    }

    double getPrecio(){
        return precio;
    }

    String getNombre(){
        return nombre;
    }

    public double calcularBedidas(){
        return 0;
    }

    public double calcularPlatos(){
        return 0;
    }

    public void asignarCantidad(int cantidad){
        this.cantidad = cantidad;
    }

    public double calcularSubTotal(){
        return this.precio * this.cantidad;
    }

    // Verificaciones
    public void verificarCantidad(int cantidad){
        if(cantidad <= 0){
            throw new IllegalArgumentException("¡La cantidad ingresada es invalida!");
        }
    }

    public void verificarPrecio(double precio){
        if(precio <= 0.0){
            throw new IllegalArgumentException("¡El precio ingresado no es valido!");
        }
    }

}
