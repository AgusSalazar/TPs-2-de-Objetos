package ar.unrn.restaurante;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.YearMonth;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PedidoTest {

    @DisplayName("1. Cálculo de costo con tarjeta Visa.(3% sobre el costo total de las bebidas)")
    @Test
    public void test1(){
        // Setup
        var persistencia = new FakeRegistroDePago();
        var nuevoPedido = new Pedido(1);
        var mesa = new Mesa(1, 6, persistencia);
        nuevoPedido.agragarProducto(new Bebida ("Coca Cola", 2000), 2);
        nuevoPedido.agragarProducto(new Plato ("Ñoqui", 5000), 1);
        mesa.tomarPedido(nuevoPedido);

        // Ejercitacion
        double total = mesa.cobrarPedido(new TarjetaVisa("5643897564352647", "Ciro", YearMonth.of(2030, 3)), 5);

        // Verificacion
        assertEquals(9330, total, 0.01);
        // Verificacion del fake object
        assertEquals(LocalDate.now(), persistencia.getFechaPago());
        assertEquals(9330, persistencia.getCostoTotal());
    }

    @DisplayName("2. Cálculo de costo con tarjeta Mastercard. (2% de descuento sobre el costo total de los platos principales)")
    @Test
    public void test2(){
        // Setup
        var persistencia = new FakeRegistroDePago();
        var mesa = new Mesa(1, 6, persistencia);
        var nuevoPedido = new Pedido(1);
        nuevoPedido.agragarProducto(new Plato ("Pizza", 6000), 1);
        nuevoPedido.agragarProducto(new Bebida ("Pepsi", 1000), 1);
        mesa.tomarPedido(nuevoPedido);
        // Ejercitacion
        double total = mesa.cobrarPedido(new TarjetaMastercard("2348754332876890", "Ciro", YearMonth.of(2034, 2)), 2);

        // Verificacion
        assertEquals(7020, total, 0.01);

        // Verificacion del fake object
        assertEquals(LocalDate.now(), persistencia.getFechaPago());
        assertEquals(7020, persistencia.getCostoTotal());
    }

    @DisplayName("3. Cálculo de costo con tarjeta Comarca Plus.(2% sobre el costo total (bebidas + platos principales)")
    @Test
    public void test3(){
        // Setup
        var persistencia = new FakeRegistroDePago();
        var mesa = new Mesa(1, 6, persistencia);
        var nuevoPedido = new Pedido(1);
        nuevoPedido.agragarProducto(new Plato ("Pizza", 6000), 1);
        nuevoPedido.agragarProducto(new Bebida ("Sprite", 2000), 1);
        mesa.tomarPedido(nuevoPedido);
        // Ejercitacion
        double total = mesa.cobrarPedido(new TarjetaComarcaPlus("2348754332876890", "Angus", YearMonth.of(2033, 12)), 3);

        //Verificacion
        assertEquals(8080, total, 0.01);

        // Verificacion del fake object
        assertEquals(LocalDate.now(), persistencia.getFechaPago());
        assertEquals(8080, persistencia.getCostoTotal());
    }

    @DisplayName("4. Cálculo de costo con tarjeta Viedma (No tiene descuento)")
    @Test
    public void test4(){
        // Setup
        var persistencia = new FakeRegistroDePago();
        var mesa = new Mesa(1, 6, persistencia);
        var nuevoPedido = new Pedido(1);
        nuevoPedido.agragarProducto(new Plato ("Pizza", 3000), 1);
        nuevoPedido.agragarProducto(new Bebida ("Sprite", 2000), 1);
        mesa.tomarPedido(nuevoPedido);

        // Ejercitacion
        double total = mesa.cobrarPedido(new TarjetaViedma("2348754332876890", "Fabiana", YearMonth.of(2030, 12)), 3);

        //Verificacion
        assertEquals(5150, total, 0.01);
        // Verificacion del fake object
        assertEquals(LocalDate.now(), persistencia.getFechaPago());
        assertEquals(5150, persistencia.getCostoTotal());
    }

    @Test
    public void agregarProductoAPedidoConfirmado(){
        var mesa6 = new Mesa(6, 4);
        var nuevoPedido = new Pedido(6);
        nuevoPedido.agragarProducto(new Plato("Pizza", 5000), 1);
        mesa6.tomarPedido(nuevoPedido);

        // Verificacion
        assertThrows(IllegalArgumentException.class, () -> {
            // Ejercitacion
            nuevoPedido.agragarProducto(new Plato("Pepsi", 2000), 1);
        }, "Deberia haber fallado porque la mesa ya confirmó el pedido al tomarlo");
    }

    @Test
    public void tomarPedidoAMesaDiferente(){
        var mesa4 = new Mesa(4, 6);
        var pedido = new Pedido(7);
        pedido.agragarProducto(new Plato("Pizza", 5000), 1);

        assertThrows(IllegalArgumentException.class, () -> {
            //Ejercitacion
            mesa4.tomarPedido(pedido);
        }, "Deberia haber fallado por que el pedido es de diferente mesa");
    }

    @Test
    public void nroMesaDelPedidoNoValido(){
        var mesa4 = new Mesa(4, 6);

        assertThrows(IllegalArgumentException.class, () -> {
            //Ejercitacion
            var pedido = new Pedido(-2);
        }, "Deberia haber fallado por numero de mesa negativo");
    }

    @Test
    public void tomarPedidoAMesaOcupada(){
        var mesa3 = new Mesa(3, 2);
        var pedido = new Pedido(3);
        pedido.agragarProducto(new Plato("Pizza", 5000), 1);
        mesa3.tomarPedido(pedido);

        var pedido2 = new Pedido(3);
        pedido2.agragarProducto(new Plato("Enzalada", 4000), 1);

        // verificacion
        assertThrows(IllegalArgumentException.class, () -> {
            //Ejercitacion
            mesa3.tomarPedido(pedido2);
        }, "Deberia haber fallado porque la mesa esta ocupada no puede tomar el pedido");
    }

}
