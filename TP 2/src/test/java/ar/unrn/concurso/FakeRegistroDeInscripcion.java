package ar.unrn.concurso;

import java.time.LocalDate;

public class FakeRegistroDeInscripcion implements RegistroDeInscripcion {
    private LocalDate fechaInscripcion;
    private String idParticipante;
    private String idConcurso;

    @Override
    public void guardar(LocalDate fechaInscripcion, String idParticipante, String idConcurso) {
        this.fechaInscripcion = fechaInscripcion;
        this.idParticipante = idParticipante;
        this.idConcurso = idConcurso;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public String getIdParticipante(){
        return idParticipante;
    }

    public String getIdConcurso() {
        return idConcurso;
    }
}
