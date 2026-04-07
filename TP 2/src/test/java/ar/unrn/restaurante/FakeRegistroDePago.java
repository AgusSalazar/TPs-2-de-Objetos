package ar.unrn.restaurante;

import java.time.LocalDate;

public class FakeRegistroDePago implements RegistroDePago{
    private LocalDate fechaPago;
    private double costoTotal;

    @Override
    public void registrar(LocalDate fechaPago, double costoTotal) {
        this.fechaPago = fechaPago;
        this.costoTotal = costoTotal;
    }

    public LocalDate getFechaPago(){
        return fechaPago;
    }

    public double getCostoTotal(){
        return costoTotal;
    }
}
