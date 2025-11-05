package vallegrade.edu.pe.service;

import vallegrade.edu.pe.model.Usuario;
import vallegrade.edu.pe.model.UsuarioDAO;

public class UsuarioService {
    private final UsuarioDAO dao;

    public UsuarioService() {
        dao = new UsuarioDAO();
    }

    // --- ¡ARREGLADO! ---
    // Devuelve un objeto Usuario
    public Usuario validarUsuario(String usuario, String contrasena) {
        return dao.validarLogin(usuario, contrasena);
    }

    // Método para el registro
    public boolean registrarUsuario(String nombreUsuario, String contrasena) {
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty() ||
                contrasena == null || contrasena.trim().isEmpty()) {
            return false;
        }
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setUsuario(nombreUsuario.trim());
        nuevoUsuario.setContrasena(contrasena);
        return dao.registrar(nuevoUsuario);
    }
}