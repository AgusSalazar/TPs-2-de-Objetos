package ar.unrn.concurso;

import java.time.LocalDate;

public class MainConcurso {
    public static void main(String[] args) {
        // creo la instancia del notificador
        Notificador notificador = new MailNotificador();

        //Archivo.txt
        String rutaRegistro = "inscripciones.txt";
        RegistroDeInscripcion registro = new ArchivoRegistroDeInscripcion(rutaRegistro);

        //BD
        RegistroDeInscripcion regBD = new RegistroDeInscripcionBD();

        Concurso C1 = new Concurso("Blues", LocalDate.of(2026, 3, 20), LocalDate.of(2026, 3, 31), registro, "11157");

        Participante p1 = new Participante("Johan", "46406657", "12345");
        Participante p2 = new Participante("Julieta", "46578986", "11145");
        Participante p3 = new Participante("Fabiana", "46576768", "25445");
        Participante p4 = new Participante("Luis", "20006768", "25785");

        C1.inscribirParticipante(p3, LocalDate.of(2026, 3, 20));
        C1.inscribirParticipante(p1, LocalDate.of(2026, 3, 25));
        C1.inscribirParticipante(p2, LocalDate.of(2026, 3, 26));

        Concurso C2 = new Concurso("Rock", LocalDate.of(2026, 3, 22), LocalDate.of(2026, 3, 31), registro, "22257");
        C2.inscribirParticipante(p4, LocalDate.of(2026, 3, 23));

        //Inyecto la BD y envio el email
        Concurso C3 = new Concurso("Rock", LocalDate.of(2026, 3, 20), LocalDate.of(2026, 3, 31), regBD, notificador, "33357");
        Participante p5 = new Participante("Andres", "46406657", "12444");
        C3.inscribirParticipante(p5, LocalDate.of(2026, 3, 20));

    }
}
