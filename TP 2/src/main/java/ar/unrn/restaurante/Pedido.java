package ar.unrn.restaurante;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<Producto> productos;
    private int nroMesa;
    private static final String CONFIRMADO = "confirmado";
    private static final String NO_CONFIRMADO = "no confirmado";
    private String estado;

    public Pedido(int nroMesa){
        verificarNroMesa(nroMesa);
        this.nroMesa = nroMesa;
        this.estado = NO_CONFIRMADO;
        this.productos = new ArrayList<>();
    }

    public void confirmarPedido(){
        this.estado = CONFIRMADO;
    }

    int getNroMesa(){
        return nroMesa;
    }

    public void verificarNroMesa(int nroMesa){
        if(nroMesa <= 0) {
            throw new IllegalArgumentException("¡El numero de la mesa ingresado es invalido!");
        }
    }

    public void agragarProducto(Producto prod, int cantidad){
        if(this.estado.equals(CONFIRMADO)){
            throw new IllegalArgumentException("¡No es posible realizar esta accion! Perdido ya confirmado");
        }
        if(prod == null){
            throw new IllegalArgumentException("el producto es invalido");
        }
        prod.verificarCantidad(cantidad);
        prod.asignarCantidad(cantidad);
        this.productos.add(prod);
    }

    public double costoTotalSinDescuentos(){
        return productos.stream().mapToDouble(p -> p.calcularSubTotal()).sum();
    }

    public double costoBebidas(){
        return productos.stream().mapToDouble(p -> p.calcularBedidas()).sum();
    }

    public double costoPlatos(){
        return productos.stream().mapToDouble(p -> p.calcularPlatos()).sum();
    }

    public double calcularMontoFinal(TarjetaDeCredito tarjeta, int porcentajePropina) {
        double totalBebidas = this.costoBebidas();
        double totalPlatos = this.costoPlatos();
        double totalSinDescuentos = this.costoTotalSinDescuentos();

        double descuento = tarjeta.calcularDescuento(totalBebidas, totalPlatos);

        double propina = tarjeta.calcularPropina(totalSinDescuentos, porcentajePropina);

        return (totalSinDescuentos - descuento) + propina;
    }

}
