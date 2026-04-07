package ar.unrn.restaurante;

import java.time.LocalDate;
import java.time.YearMonth;

public class TarjetaVisa extends TarjetaDeCredito{

    public TarjetaVisa(String nro, String titular, YearMonth fechaVencimiento) {
        super(nro, titular, fechaVencimiento);
    }

    // Los pagos con tarjeta de crédito Visa tienen un descuento del 3% sobre el costo total de las bebidas
    @Override
    public double calcularDescuento(double totalBebidad, double totalPlatos) {
        return totalBebidad * 0.03;
    }
}
