package ar.unrn.concurso;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class RegistroDeInscripcionBD implements RegistroDeInscripcion {
    private String url = "jdbc:mysql://localhost:3306/registros_db";
    private String user = "root";
    private String password = "teconlimon8";


    @Override
    public void guardar(LocalDate fechaInscripcion, String idParticipante, String idConcurso) {
        String sql = "INSERT INTO inscripcion (fechaInscripcion, idParticipante, idConcurso) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setDate(1, java.sql.Date.valueOf(fechaInscripcion));
            statement.setString(2, idParticipante);
            statement.setString(3, idConcurso);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar en BD", e);
        }
    }
}
