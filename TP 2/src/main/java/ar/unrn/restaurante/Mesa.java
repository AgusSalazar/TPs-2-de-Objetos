package ar.unrn.restaurante;

import java.time.LocalDate;

public class Mesa {
    private int nro;
    private int capacidad;
    private Pedido pedido;
    private LocalDate fechaPago;
    private RegistroDePago registro;
    private static final String OCUPADA = "ocupada";
    private static final String LIBRE = "libre";
    private String estado;

    public Mesa(int nro, int capacidad){
        verificarCapacidad(capacidad);
        verificarNro(nro);
        this.nro = nro;
        this.capacidad = capacidad;
        this.estado = "libre";
    }

    // Inyeccion de la dependencia
    public Mesa(int nro, int capacidad, RegistroDePago registro){
        verificarCapacidad(capacidad);
        verificarNro(nro);
        this.nro = nro;
        this.capacidad = capacidad;
        this.registro = registro;
        this.estado = "libre";
    }

    int getNro() {
        return nro;
    }

    public void AsignarFechaPago(LocalDate fechaPago){
        this.fechaPago = fechaPago;
    }

    public void tomarPedido(Pedido pedido){
        if (this.estado.equals(OCUPADA)) {
            throw new IllegalArgumentException("La mesa ya se encuentra ocupada");
        }

        if (pedido.getNroMesa() != this.nro) {
            throw new IllegalArgumentException("Este pedido no pertenece a esta mesa");
        }

        this.pedido = pedido;
        this.estado = OCUPADA;
        pedido.confirmarPedido();
    }

    public void actualizarEstado(String estado){
        this.estado = estado;
    }

    //Calcular el  costo consumido por cada mesa
    public double cobrarPedido(TarjetaDeCredito tarjeta, int porcentajePropina){
        if (this.pedido == null) {
            throw new IllegalStateException("No hay un pedido activo para esta mesa");
        }
        this.AsignarFechaPago(LocalDate.now());
        double total = this.pedido.calcularMontoFinal(tarjeta, porcentajePropina);
        //Uso el metodo aca
        registro.registrar(this.fechaPago, total);
        this.pedido = null;
        this.estado = LIBRE;
        return total;
    }

    // Verificaciones

    public void verificarCapacidad(int capacidad){
        if(capacidad <= 0){
            throw new IllegalArgumentException("La capacidad ingresada es invalida");
        }
    }

    public void verificarNro(int nro){
        if(nro <= 0){
            throw new IllegalArgumentException("Nro de mesa invalido");
        }
    }
}
