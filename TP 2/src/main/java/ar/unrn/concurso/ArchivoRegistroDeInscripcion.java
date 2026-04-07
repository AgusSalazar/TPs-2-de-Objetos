package ar.unrn.concurso;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ArchivoRegistroDeInscripcion implements RegistroDeInscripcion {
    private String archivo;

    public ArchivoRegistroDeInscripcion(String archivo){
        this.archivo = archivo;
    }

    @Override
    public void guardar(LocalDate fechaInscripcion, String idParticipante, String idConcurso) {
        try(FileWriter fw = new FileWriter(this.archivo, true);
            BufferedWriter bw = new BufferedWriter(fw)){

            String lineaEscritura = fechaInscripcion.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                    + ", " + idParticipante + ", " + idConcurso;
            bw.write(lineaEscritura);
            bw.newLine();

        }catch(IOException e){
            throw new RuntimeException("¡No se pudo escribir sobre el Archivo de Inscripcion!", e);
        }
    }
}
