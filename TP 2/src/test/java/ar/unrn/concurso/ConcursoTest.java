package ar.unrn.concurso;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class ConcursoTest {

    @DisplayName("1. Un participante se inscribe en un concurso")
    @Test
    public void test1(){
        // Setup
        var notificador = new FakeMailNotificador();
        FakeRegistroDeInscripcion persistencia = new FakeRegistroDeInscripcion();
        var part1= new Participante("Ozzy", "27675689", "67824");
        var concurso= new Concurso("Rock", LocalDate.of(2026, 3, 13), LocalDate.of(2026, 3, 20), persistencia, notificador, "12345");

        // Ejercitacion (la accion a verificar)
        concurso.inscribirParticipante(part1, LocalDate.of(2026, 3, 15));

        // Verificacion
        assertEquals(1, concurso.cantInscriptos());
        assertTrue(concurso.participanteRegistrado(part1));
        // Verificacion del fake registro de inscripcion
        assertEquals(LocalDate.of(2026, 3, 15),persistencia.getFechaInscripcion());
        assertEquals("67824",persistencia.getIdParticipante());
        assertEquals("12345", persistencia.getIdConcurso());

        // Verificacion del fake notificador
        assertEquals(1, notificador.getCantMailsResividos());
        assertEquals("your.recipient@email.com", notificador.getUltimoGmailReceptor());
    }

    @DisplayName(" 2. Un participante se inscribe en un concurso el primer día de abierta la inscripción")
    @Test
    public void test2(){
        // Setup
        var notificador = new FakeMailNotificador();
        var persistencia = new FakeRegistroDeInscripcion();
        var part2= new Participante("Angus", "23785689", "57688");
        var concurso= new Concurso("Rock", LocalDate.of(2026, 3, 15), LocalDate.of(2026, 3, 20), persistencia, notificador, "34544");

        // Ejercitacion
        concurso.inscribirParticipante(part2, LocalDate.of(2026, 3, 15));
        // Verificacion
        assertEquals(1, concurso.cantInscriptos());
        assertTrue(concurso.participanteRegistrado(part2));
        assertEquals(10, part2.getPuntosGanados());

        // Verificacion del fake object
        assertEquals(LocalDate.of(2026, 3, 15), persistencia.getFechaInscripcion());
        assertEquals("57688", persistencia.getIdParticipante());
        assertEquals("34544", persistencia.getIdConcurso());

        // Verificacion del fake notificador
        assertEquals(1, notificador.getCantMailsResividos());
        assertEquals("your.recipient@email.com", notificador.getUltimoGmailReceptor());
    }

    @DisplayName("3. Un participante intenta inscribirse fuera del rango de inscripción")
    @Test
    public void test3(){
        // Setup
        var notificador = new FakeMailNotificador();
        var persistencia = new FakeRegistroDeInscripcion();
        var part3= new Participante("Julieta", "24900689", "34555");
        var concurso= new Concurso("Rock", LocalDate.of(2026, 2, 25), LocalDate.of(2026, 3, 14), persistencia, notificador, "15677");

        // Verificacion
        assertThrows(IllegalArgumentException.class, () -> {
            // Ejercitacion
            concurso.inscribirParticipante(part3, LocalDate.of(2026, 3, 16));
        }, "Fallo! Fecha fuera del rango de inscripcion");

        assertEquals(0, concurso.cantInscriptos());
        assertEquals(0, notificador.getCantMailsResividos());
    }

}
