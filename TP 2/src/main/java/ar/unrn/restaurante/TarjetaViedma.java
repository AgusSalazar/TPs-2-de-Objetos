package ar.unrn.restaurante;

import java.time.LocalDate;
import java.time.YearMonth;

public class TarjetaViedma extends TarjetaDeCredito{

    public TarjetaViedma(String nro, String titular, YearMonth fechaVencimiento) {
        super(nro, titular, fechaVencimiento);
    }

    @Override
    public double calcularDescuento(double totalBebidad, double totalPlatos) {
        return 0;
    }
}
