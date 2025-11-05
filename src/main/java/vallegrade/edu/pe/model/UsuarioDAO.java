package vallegrade.edu.pe.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import vallegrade.edu.pe.database.ConexionBD;

public class UsuarioDAO {

    public Usuario validarLogin(String user, String pass) {
        Usuario u = null;
        String sql = "SELECT * FROM usuario WHERE usuario=? AND contrasena=?";

        // --- ¡ARREGLADO! ---
        // Llama a 'conectar()' con 'a'
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user);
            ps.setString(2, pass);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    u = new Usuario();
                    u.setId(rs.getInt("id"));
                    u.setUsuario(rs.getString("usuario"));
                    u.setContrasena(rs.getString("contrasena"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al validar usuario: " + e.getMessage());
        }
        return u;
    }

    public boolean registrar(Usuario usuario) {
        String sql = "INSERT INTO usuario (usuario, contrasena) VALUES (?, ?)";

        // --- ¡ARREGLADO! ---
        // Llama a 'conectar()' con 'a'
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getUsuario());
            ps.setString(2, usuario.getContrasena());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("Error: El nombre de usuario ya existe.");
            } else {
                System.out.println("Error al registrar usuario: " + e.getMessage());
            }
            return false;
        }
    }
}