package ar.unrn.concurso;

import java.util.Objects;

public class Participante {
    private String nombre;
    private String dni;
    private String email = "salazaragustina24@gmail.com";
    private String idParticipante;
    private int puntosGanados;

    public Participante(String nombre, String dni, String idParticipante) {
        verificarDni(dni);
        verificarIdParticipante(idParticipante);
        this.nombre = nombre;
        this.dni = dni;
        this.idParticipante = idParticipante;
        this.puntosGanados = 0;
    }

    int getPuntosGanados(){
        return puntosGanados;
    }

    String getIdParticipante() {
        return idParticipante;
    }

    public void sumarPuntos(int puntos){
        this.puntosGanados += puntos;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Participante that = (Participante) o;
        return Objects.equals(dni, that.dni);
    }

    //Verificaciones

    private void verificarDni(String dni){
        if(dni == null || dni.length() != 8){
            throw new IllegalArgumentException("Numero de documento invalido");
        }
    }

    private void verificarIdParticipante(String idParticipante){
        if(idParticipante == null || idParticipante.length() != 5){
            throw new IllegalArgumentException("El ID del participante es inavalido!");
        }
    }

    public String getEmail() {
        return email;
    }
}
