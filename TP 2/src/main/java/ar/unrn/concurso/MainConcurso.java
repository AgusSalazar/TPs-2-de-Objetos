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

        Participante p1 = new Participante("Johan", "46406657", "12345");
        Participante p2 = new Participante("Julieta", "46578986", "11145");

        Concurso C1 = new Concurso("Blues", LocalDate.of(2026, 3, 20), LocalDate.of(2026, 3, 31), registro, notificador, "11157");
        C1.inscribirParticipante(p1, LocalDate.of(2026, 3, 25));

//        Concurso C2 = new Concurso("Rock", LocalDate.of(2026, 3, 22), LocalDate.of(2026, 3, 31), regBD, notificador, "22257");
//        C2.inscribirParticipante(p2, LocalDate.of(2026, 3, 23));

    }
}
