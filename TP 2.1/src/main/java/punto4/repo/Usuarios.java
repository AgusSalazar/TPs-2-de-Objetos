package punto4.repo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.function.Consumer;

public class Usuarios {

    private final String jdbcUrl;

    public Usuarios(String jdbcUrl) {
        this.jdbcUrl = jdbcUrl;
    }

    // Recibe un parametro de tipo PreparedStatement por eso en las clases insertar y actualizarEmail recibe todo junto y no separado por parentesis
    private void procesar(String sql, String mensaje, Consumer<PreparedStatement> consumer){
        try (Connection connection = DriverManager.getConnection(this.jdbcUrl);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            connection.setAutoCommit(false);
            try {
                // utilizo el metodo del Consumer
                consumer.accept(statement);

                statement.executeUpdate();
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                throw new RuntimeException("Error al insertar usuario", e);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void insertar(String nombre, String email) {
        procesar("INSERT INTO usuarios (nombre, email) VALUES (?, ?)", "Error al insertar el usuario", st -> {try {
                                        st.setString(1, nombre);
                                        st.setString(2, email);
                                } catch (SQLException e) {
                                        throw new RuntimeException("Error al insertar usuario", e);
                                }});

    }

    public void actualizarEmail(int id, String nuevoEmail) {
        procesar("UPDATE usuarios SET email = ? WHERE id = ?", "Error al eliminar usuario", st -> {try {
                                st.setString(1, nuevoEmail);
                                st.setInt(2, id);
                        } catch (SQLException e) {
                            throw new RuntimeException("Error al actualizar usuario", e);
                        }});

    }
}