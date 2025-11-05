package vallegrade.edu.pe.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // ¡OJO! Asegúrate de que el nombre de tu base de datos esté en la URL.
    // Tu URL de Amazon RDS parece ser solo el "host".
    // Generalmente, la base de datos se llama 'crudtienda' también.

    // FORMATO: jdbc:mysql://[HOST_DE_AWS]:3306/[NOMBRE_DE_TU_BD]
    private static final String URL = "jdbc:mysql://crudtienda.czlbvjn2p4qj.us-east-1.rds.amazonaws.com:3306/bd_tienda?serverTimezone=UTC";

    private static final String USUARIO = "admin";
    private static final String CLAVE = "crudtienda7";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static Connection conectar() {
        Connection conn = null;
        try {
            Class.forName(DRIVER); // Carga el driver
            conn = DriverManager.getConnection(URL, USUARIO, CLAVE); // Intenta conectar
        } catch (ClassNotFoundException | SQLException e) {
            // Este es el error que estabas viendo
            System.out.println("Error al conectar: " + e.getMessage());
        }
        return conn; // Devuelve 'conn' (si tuvo éxito) o 'null' (si falló)
    }
}