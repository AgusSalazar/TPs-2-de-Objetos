package ar.unrn.restaurante;

import java.time.LocalDate;
import java.time.YearMonth;

public class TarjetaMastercard extends TarjetaDeCredito{

    public TarjetaMastercard(String nro, String titular, YearMonth fechaVencimiento) {
        super(nro, titular, fechaVencimiento);
    }

    // Los pagos con tarjeta de crédito Mastercard tienen un 2% de descuento sobre el costo total de los platos principales.
    @Override
    public double calcularDescuento(double totalBebidad, double totalPlatos) {
        return totalPlatos * 0.02;
    }
}
