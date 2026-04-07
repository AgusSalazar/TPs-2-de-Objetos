package ar.unrn.restaurante;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

public class RegistroDePagoBD implements RegistroDePago {
    private String url = "jdbc:mysql://localhost:3306/registros_db";
    private String user = "root";
    private String password = "teconlimon8";

    @Override
    public void registrar(LocalDate fechaPago, double costoTotal) {
        String sql = "INSERT INTO pago (fechaPago, costoTotal) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setDate(1, java.sql.Date.valueOf(fechaPago));
            statement.setDouble(2, costoTotal);
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar en BD", e);
        }
    }
}
