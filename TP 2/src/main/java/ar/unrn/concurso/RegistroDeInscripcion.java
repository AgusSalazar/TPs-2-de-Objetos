package ar.unrn.concurso;

import java.time.LocalDate;

public interface RegistroDeInscripcion {

    public void guardar(LocalDate fechaInscripcion, String idParticipante, String idConcurso);
}
