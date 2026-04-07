package ar.unrn.restaurante;

import java.time.LocalDate;

public interface RegistroDePago {
    public void registrar(LocalDate fechaPago, double costoTotal);
}
