package org.example.app.properties;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ConexionBD {

    public Connection conexionBD() {

        String DB_URL = "jdbc:h2:~/paquetesDB";
        String USER = "sa";
        String PASSWORD = "";

        try {

            Connection conector = DriverManager.getConnection(DB_URL, USER, PASSWORD);
            System.out.println(" Conexión exitosa a la base de datos ");
            return conector;

        } catch (Exception e) {
            System.out.println(" There is an error: " + e.getMessage());
            return null;
        }

    }

    public void crearTablaPaquete() {

        String crearTablaQUERY = """
                CREATE TABLE IF NOT EXISTS PAQUETES (
                    ID INT PRIMARY KEY AUTO_INCREMENT,
                    DESCRIPCION VARCHAR(255) NOT NULL,
                    PESO_GRAMOS FLOAT NOT NULL,
                    ALTO_CM FLOAT NOT NULL,
                    ANCHO_CM FLOAT NOT NULL,
                    LARGO_CM FLOAT NOT NULL,
                    ESTADO BOOLEAN NOT NULL,
                    COSTO_ENVIO FLOAT NOT NULL
                );
                """;

        try (Connection conexion = conexionBD(); Statement statement = conexion.createStatement()) {

            statement.execute(crearTablaQUERY);

        } catch (Exception e) {
            System.out.println(" Hubo un error: " + e.getMessage());
        }

    }


}
