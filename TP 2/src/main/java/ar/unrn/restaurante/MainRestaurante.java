package ar.unrn.restaurante;

import java.time.YearMonth;

public class MainRestaurante {
    public static void main(String[] args) {
        //Archivo.txt
        String rutaArchivo = "Pagos.txt";
        RegistroDePago ArchivoPago = new ArchivoRegistroDePago(rutaArchivo);

        //BD
        RegistroDePago regPago = new RegistroDePagoBD();

        Restaurante miRestaurante = new Restaurante(ArchivoPago);
        Menu menu = new Menu();

        menu.mostrarMenu();

        Mesa mesa4 = miRestaurante.buscarMesa(4);
        Pedido pedidoMesa4 = new Pedido(4);
        Producto papas = menu.buscarProducto("papas fritas");
        Producto bife = menu.buscarProducto("bife");
        Producto coca = menu.buscarProducto("coca cola");

        pedidoMesa4.agragarProducto(bife, 2);
        pedidoMesa4.agragarProducto(papas, 1);
        pedidoMesa4.agragarProducto(coca, 1);

        mesa4.tomarPedido(pedidoMesa4);
        TarjetaDeCredito visa = new TarjetaVisa("1546378903546789", "Angus", YearMonth.of(2030, 3));
        double totalMesa4 = mesa4.cobrarPedido(visa, 3);

        System.out.print("\nMesa: " + mesa4.getNro() + "   ->    " + "Total del pedido procesado: $" + totalMesa4);

        //Segundo pedido
        Mesa mesa7 = miRestaurante.buscarMesa(7);
        Pedido pedidoMesa7 = new Pedido(7);
        Producto agua = menu.buscarProducto("agua");
        pedidoMesa7.agragarProducto(agua, 1);

        mesa7.tomarPedido(pedidoMesa7);
        TarjetaDeCredito tarjetaMastercard = new TarjetaMastercard("1546378553546789", "Charly", YearMonth.of(2030, 3));
        double totalMesa7 = mesa7.cobrarPedido(tarjetaMastercard, 2);

        System.out.print("\nMesa: " + mesa7.getNro() + "   ->    " + "Total del pedido procesado: $" + totalMesa7);

        //Inyeccion de la BD
        Restaurante R2 = new Restaurante(regPago);
        Mesa mesa8 = R2.buscarMesa(8);
        Pedido pedidoMesa8 = new Pedido(8);
        pedidoMesa8.agragarProducto(bife, 2);
        mesa8.tomarPedido(pedidoMesa8);
        double totalMesa8 = mesa8.cobrarPedido(visa, 3);

        System.out.print("\nMesa: " + mesa8.getNro() + "   ->    " + "Total del pedido procesado: $" + totalMesa8);


    }
}
