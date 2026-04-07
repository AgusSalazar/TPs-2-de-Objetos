package ar.unrn.restaurante;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ArchivoRegistroDePago implements RegistroDePago {
    private String rutaArchivo;

    public ArchivoRegistroDePago(String rutaArchivo){
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void registrar(LocalDate fechaPago, double costoTotal) {
        try(FileWriter fw = new FileWriter(this.rutaArchivo, true);
            BufferedWriter bw = new BufferedWriter(fw)){

            String lineaEscritura = fechaPago.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                    + " || " + costoTotal;
            bw.write(lineaEscritura);
            bw.newLine();

        }catch(IOException e){
            throw new RuntimeException("¡No se ha podido escribir sobre el Archivo.txt de Pago!", e);
        }

    }
}
