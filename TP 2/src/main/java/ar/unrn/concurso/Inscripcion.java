package ar.unrn.concurso;

import java.time.LocalDate;

public class Inscripcion {
    private LocalDate fechaInscripcion;
    private Participante participante;

    public Inscripcion(Participante participante, LocalDate fechaInscripcion){
        this.fechaInscripcion = fechaInscripcion;
        this.participante = participante;
    }

    public boolean seEncuentraInscripto(Participante nuevo){
        return participante.equals(nuevo);
    }
}
