package vallegrade.edu.pe.view;

import vallegrade.edu.pe.controller.LoginController;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FrmLogin extends JFrame {

    public JTextField txtUsuario;
    public JPasswordField txtContrasena;
    public JButton btnLogin;
    public JButton btnRegistrar; // <-- 1. Añadido el nuevo botón

    public FrmLogin() {
        setTitle("Inicio de Sesión");
        setSize(400, 300); // Un poco más de altura
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // --- Mejoras de UI (Puntos 1 y 2) ---
        // Panel principal con padding
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(4, 1, 10, 15)); // 4 filas, 1 columna
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20)); // Padding
        panelPrincipal.setBackground(Color.WHITE);

        // Título
        JLabel lblTitulo = new JLabel("ACCESO AL SISTEMA", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(50, 50, 50)); // Color de texto oscuro

        // Panel de Usuario
        JPanel panelUsuario = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelUsuario.setBackground(Color.WHITE);
        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setFont(new Font("Arial", Font.PLAIN, 14));
        panelUsuario.add(lblUser);
        txtUsuario = new JTextField(20);
        txtUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        panelUsuario.add(txtUsuario);

        // Panel de Contraseña
        JPanel panelPass = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelPass.setBackground(Color.WHITE);
        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setFont(new Font("Arial", Font.PLAIN, 14));
        panelPass.add(lblPass);
        txtContrasena = new JPasswordField(18); // Un poco más corto para alinear
        txtContrasena.setFont(new Font("Arial", Font.PLAIN, 14));
        panelPass.add(txtContrasena);

        // --- Botones (Punto 3) ---
        // Panel para los botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelBotones.setBackground(Color.WHITE);

        // Botón Login
        btnLogin = new JButton("Iniciar Sesión");
        personalizarBoton(btnLogin, new Color(0, 123, 255), Color.WHITE); // Azul

        // Botón Registrar (¡El nuevo!)
        btnRegistrar = new JButton("Registrar");
        personalizarBoton(btnRegistrar, new Color(108, 117, 125), Color.WHITE); // Gris

        panelBotones.add(btnLogin);
        panelBotones.add(btnRegistrar); // <-- 2. Añadido al panel

        // Añadir componentes al panel principal
        panelPrincipal.add(lblTitulo);
        panelPrincipal.add(panelUsuario);
        panelPrincipal.add(panelPass);
        panelPrincipal.add(panelBotones); // <-- 3. Añadido el panel de botones

        // Añadir panel principal al JFrame
        add(panelPrincipal);

        // El controlador ahora manejará AMBOS botones
        new LoginController(this);
    }

    // Método helper para estilizar botones (Tu punto 2)
    private void personalizarBoton(JButton boton, Color fondo, Color texto) {
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setBackground(fondo);
        boton.setForeground(texto);
        boton.setFocusPainted(false);
        boton.setBorder(new EmptyBorder(10, 20, 10, 20));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}