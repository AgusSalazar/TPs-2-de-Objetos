package ar.unrn.restaurante;

import java.time.LocalDate;
import java.time.YearMonth;

public class TarjetaComarcaPlus extends TarjetaDeCredito {

    public TarjetaComarcaPlus(String nro, String titular, YearMonth fechaVencimiento) {
        super(nro, titular, fechaVencimiento);
    }

// Los pagos con tarjeta de crédito Comarca Plus tienen un descuento del 2% sobre el costo total (bebidas + platos principales).
    @Override
    public double calcularDescuento(double totalBebidad, double totalPlatos) {
        return (totalBebidad + totalPlatos) * 0.02;
    }
}
