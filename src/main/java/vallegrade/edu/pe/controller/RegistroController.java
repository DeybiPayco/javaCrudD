package vallegrade.edu.pe.controller;

import vallegrade.edu.pe.service.UsuarioService;
import vallegrade.edu.pe.view.FrmLogin;
import vallegrade.edu.pe.view.FrmRegistro;

import javax.swing.JOptionPane;
import java.util.Arrays;

public class RegistroController {

    private final FrmRegistro vista;
    private final UsuarioService service;

    public RegistroController(FrmRegistro vista) {
        this.vista = vista;
        this.service = new UsuarioService();

        // Poner a la escucha el botón de registrar
        this.vista.btnRegistrar.addActionListener(e -> registrarUsuario());
    }

    private void registrarUsuario() {
        // 1. Obtener los datos de la vista
        String usuario = vista.txtUsuario.getText().trim();
        char[] passChars = vista.passContrasena.getPassword();
        char[] confirmPassChars = vista.passConfirmarContrasena.getPassword();
        String contrasena = new String(passChars);
        String contrasenaConfirmar = new String(confirmPassChars);

        // 2. --- Validaciones (Parte del Punto 5 de tus requisitos) ---

        // a. Validar campos vacíos
        if (usuario.isEmpty() || contrasena.isEmpty() || contrasenaConfirmar.isEmpty()) {
            JOptionPane.showMessageDialog(vista,
                    "Todos los campos son obligatorios.",
                    "Error de Registro",
                    JOptionPane.ERROR_MESSAGE);
            limpiarContrasenas(passChars, confirmPassChars); // Limpieza por seguridad
            return;
        }

        // b. Validar que las contraseñas coincidan
        if (!contrasena.equals(contrasenaConfirmar)) {
            JOptionPane.showMessageDialog(vista,
                    "Las contraseñas no coinciden.",
                    "Error de Registro",
                    JOptionPane.ERROR_MESSAGE);
            limpiarContrasenas(passChars, confirmPassChars);
            return;
        }

        // 3. --- Intentar el registro ---
        try {
            // Suponemos que tu UsuarioService tendrá este método
            boolean exito = service.registrarUsuario(usuario, contrasena);

            if (exito) {
                // Mensaje de éxito (Punto 5 de tus requisitos)
                JOptionPane.showMessageDialog(vista,
                        "¡Usuario registrado exitosamente!\nAhora puede iniciar sesión.",
                        "Registro Completo",
                        JOptionPane.INFORMATION_MESSAGE);

                // Devolver al Login
                new FrmLogin().setVisible(true);
                vista.dispose(); // Cerrar la ventana de registro

            } else {
                // Esto puede pasar si el usuario ya existe o hay un error de BD
                JOptionPane.showMessageDialog(vista,
                        "Error al registrar. Es posible que el nombre de usuario ya exista.",
                        "Error de Registro",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista,
                    "Ocurrió un error inesperado: " + e.getMessage(),
                    "Error de Registro",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            // Por seguridad, limpiar las contraseñas de la memoria
            limpiarContrasenas(passChars, confirmPassChars);
        }
    }

    /**
     * Llena los arrays de char con '0' para borrar la contraseña de la memoria.
     */
    private void limpiarContrasenas(char[] pass1, char[] pass2) {
        Arrays.fill(pass1, '0');
        Arrays.fill(pass2, '0');
    }
}