package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConexionJDBC {

    public static void main(String[] args) {
        // Parámetros de conexión al contenedor Docker de MySQL 5.7
        String url = "jdbc:mysql://localhost:3306/demo2026?useSSL=false&serverTimezone=UTC";
        String usuario = "root";
        String password = "root";

        System.out.println("Intentando conectar a la base de datos MySQL...");

        // Uso de try-with-resources para garantizar el cierre seguro de los recursos JDBC
        try (Connection conexion = DriverManager.getConnection(url, usuario, password);
             Statement statement = conexion.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT id, nombre, apellidos, email, rol FROM usuarios")) {

            System.out.println("¡Conexión establecida con éxito!\n");
            System.out.println("Listado de registros en la tabla 'usuarios':");
            System.out.println("------------------------------------------------------------------");

            // Recorrer los resultados devueltos por la consulta
            while (resultSet.next()) {
                long id = resultSet.getLong("id");
                String nombre = resultSet.getString("nombre");
                String apellidos = resultSet.getString("apellidos");
                String email = resultSet.getString("email");
                String rol = resultSet.getString("rol");

                System.out.printf("ID: %d | Nombre: %s %s | Email: %s | Rol: %s%n",
                        id, nombre, apellidos, email, rol);
            }

            System.out.println("------------------------------------------------------------------");

        } catch (Exception e) {
            System.err.println("Error al conectar o consultar la base de datos:");
            e.printStackTrace();
        }
    }
}