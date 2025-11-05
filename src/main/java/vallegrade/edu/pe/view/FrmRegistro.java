package vallegrade.edu.pe.view;

import vallegrade.edu.pe.controller.RegistroController;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FrmRegistro extends JFrame {

    public JTextField txtUsuario;
    public JPasswordField passContrasena;
    public JPasswordField passConfirmarContrasena;
    public JButton btnRegistrar;
    public JButton btnVolverLogin;

    public FrmRegistro() {
        setTitle("Registro de Nuevo Usuario");
        setSize(450, 400); // Un poco más grande para el campo extra
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // --- Estilo visual (Puntos 1 y 2 de tus requisitos) ---
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(5, 1, 10, 15)); // 5 filas
        panelPrincipal.setBorder(new EmptyBorder(20, 20, 20, 20));
        panelPrincipal.setBackground(Color.WHITE);

        // Título
        JLabel lblTitulo = new JLabel("CREAR NUEVA CUENTA", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(50, 50, 50));

        // Panel de Usuario
        JPanel panelUsuario = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelUsuario.setBackground(Color.WHITE);
        JLabel lblUser = new JLabel("Nuevo Usuario:");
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
        passContrasena = new JPasswordField(21); // Alineado
        passContrasena.setFont(new Font("Arial", Font.PLAIN, 14));
        panelPass.add(passContrasena);

        // Panel de Confirmar Contraseña
        JPanel panelConfirmar = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelConfirmar.setBackground(Color.WHITE);
        JLabel lblConfirm = new JLabel("Confirmar Contraseña:");
        lblConfirm.setFont(new Font("Arial", Font.PLAIN, 14));
        panelConfirmar.add(lblConfirm);
        passConfirmarContrasena = new JPasswordField(17); // Alineado
        passConfirmarContrasena.setFont(new Font("Arial", Font.PLAIN, 14));
        panelConfirmar.add(passConfirmarContrasena);

        // --- Botones ---
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        panelBotones.setBackground(Color.WHITE);

        // Botón Registrar
        btnRegistrar = new JButton("Crear Cuenta");
        personalizarBoton(btnRegistrar, new Color(40, 167, 69), Color.WHITE); // Verde

        // Botón Volver (Este lo manejamos aquí mismo)
        btnVolverLogin = new JButton("Volver al Login");
        personalizarBoton(btnVolverLogin, new Color(108, 117, 125), Color.WHITE); // Gris

        // Acción para el botón de volver
        btnVolverLogin.addActionListener(e -> {
            new FrmLogin().setVisible(true);
            this.dispose(); // Cierra esta ventana de registro
        });

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnVolverLogin);

        // Añadir todo al panel principal
        panelPrincipal.add(lblTitulo);
        panelPrincipal.add(panelUsuario);
        panelPrincipal.add(panelPass);
        panelPrincipal.add(panelConfirmar);
        panelPrincipal.add(panelBotones);

        add(panelPrincipal);

        // NOTA: Aún no creamos el RegistroController, eso es el siguiente paso.
        new RegistroController(this);
    }

    // Método helper para estilizar botones
    private void personalizarBoton(JButton boton, Color fondo, Color texto) {
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setBackground(fondo);
        boton.setForeground(texto);
        boton.setFocusPainted(false);
        boton.setBorder(new EmptyBorder(10, 20, 10, 20));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}