package ar.unrn.concurso;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Concurso {
    private String nombre;
    private List<Inscripcion> inscriptos;
    private LocalDate fechaLimite;
    private LocalDate fechaInicio;
    private RegistroDeInscripcion registro;
    private Notificador notificador;
    private String idConcurso;

    public Concurso(String nombre, LocalDate fechaInicio, LocalDate fechaLimite, String idConcurso){
        verificarNombre(nombre);
        verificarIdConcurso(idConcurso);
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaLimite = fechaLimite;
        this.idConcurso = idConcurso;
        inscriptos = new ArrayList<>();
    }

    //Inyeccion de la dependencia de registros de inscripcion y mail trap
    public Concurso(String nombre, LocalDate fechaInicio, LocalDate fechaLimite, RegistroDeInscripcion registro, Notificador notificador, String idConcurso){
        verificarIdConcurso(idConcurso);
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaLimite = fechaLimite;
        this.registro = registro;
        this.notificador = notificador;
        this.idConcurso = idConcurso;
        inscriptos = new ArrayList<>();
    }

    //Inyeccion de la dependencia de registros de inscripcion
    public Concurso(String nombre, LocalDate fechaInicio, LocalDate fechaLimite, RegistroDeInscripcion registro, String idConcurso){
        verificarIdConcurso(idConcurso);
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaLimite = fechaLimite;
        this.registro = registro;
        this.idConcurso = idConcurso;
        inscriptos = new ArrayList<>();
    }


    public int cantInscriptos(){
        return inscriptos.size();
    }

    public boolean participanteRegistrado(Participante p){
          boolean estaRegistrado = inscriptos.stream().anyMatch(i -> i.seEncuentraInscripto(p));
          return estaRegistrado;
    }

    //El concurso acepta la inscripción solo dentro del rango de fecha de inscripción.
    public void inscribirParticipante(Participante p, LocalDate fechaInscripcion){
        if(!this.participanteRegistrado(p)){
            if(fechaInscripcion.isBefore(this.fechaInicio) || fechaInscripcion.isAfter(this.fechaLimite)){
                throw new IllegalArgumentException ("La fecha de inscripcion esta fuera de termino");
            }
            Inscripcion nueva = new Inscripcion(p, fechaInscripcion);
            inscriptos.add(nueva);
            // Lo uso
            registro.guardar(fechaInscripcion, p.getIdParticipante(), this.idConcurso);
            // Uso el notificador para mandar el mail
            notificador.notificar(p.getEmail());
            if(fechaInscripcion.isEqual(fechaInicio)){
                p.sumarPuntos(10);
            }
        }else{
            throw new IllegalArgumentException("El participante ya se encuentra Inscripto");
        }
    }

    // Verificaciones

    private void verificarIdConcurso(String idConcurso){
        if(idConcurso == null || idConcurso.length() != 5){
            throw new IllegalArgumentException("El ID del Concurso es invalido!");
        }
    }

    private void verificarNombre(String nombre) {
        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre del concurso es invalido");
        }
    }
}

