package ar.unrn.restaurante;

import java.time.YearMonth;

public abstract class TarjetaDeCredito {
    protected String nro;
    protected String titular;
    protected YearMonth fechaVencimiento;

    public TarjetaDeCredito(String nro, String titular, YearMonth fechaVencimiento) {
        verificarNro(nro);
        this.nro = nro;
        this.titular = titular;
        this.fechaVencimiento = fechaVencimiento;
    }

    public abstract double calcularDescuento(double totalBebidad, double totalPlatos);

    public double calcularPropina(double totalSinDescuento, int porcentaje) {
        if(porcentaje != 2 && porcentaje != 3 && porcentaje != 5){
            throw new IllegalArgumentException("¡El porcentaje de propina que ingreso no es aplicable!");
        }
        return totalSinDescuento * (porcentaje / 100.0);
    }

    public boolean estaVencida(){
       YearMonth hoy = YearMonth.now();
       return fechaVencimiento.isBefore(hoy);
    }

    public void verificarNro(String nro){
        if(nro.length()!= 16 && nro == null){
            throw new IllegalArgumentException("El nro ingresado es invalido!");
        }
    }
}
