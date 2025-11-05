package vallegrade.edu.pe.controller;

import vallegrade.edu.pe.model.Usuario; // <-- Importa el modelo
import vallegrade.edu.pe.service.UsuarioService;
import vallegrade.edu.pe.view.FrmLogin;
import vallegrade.edu.pe.view.FrmMenu;
import vallegrade.edu.pe.view.FrmRegistro;
import javax.swing.*;

public class LoginController {

    private final FrmLogin vista;
    private final UsuarioService service;

    public LoginController(FrmLogin vista) {
        this.vista = vista;
        this.service = new UsuarioService();
        this.vista.btnLogin.addActionListener(e -> validarLogin());
        this.vista.btnRegistrar.addActionListener(e -> abrirRegistro());
    }

    private void validarLogin() {
        String usuario = vista.txtUsuario.getText().trim();
        String contrasena = new String(vista.txtContrasena.getPassword());

        // --- ¡ARREGLADO! ---
        // Pide un objeto Usuario, no un boolean
        Usuario usuarioValidado = service.validarUsuario(usuario, contrasena);

        // Comprueba si el objeto es nulo
        if (usuarioValidado != null) {
            JOptionPane.showMessageDialog(vista, "Bienvenido " + usuarioValidado.getUsuario() + "!", "Acceso Concedido", JOptionPane.INFORMATION_MESSAGE);
            vista.dispose();
            new FrmMenu().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(vista,
                    "Usuario o contraseña incorrectos.",
                    "Error de Autenticación",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirRegistro() {
        FrmRegistro vistaRegistro = new FrmRegistro();
        vistaRegistro.setVisible(true);
        this.vista.dispose();
    }
}