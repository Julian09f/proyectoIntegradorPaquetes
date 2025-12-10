package org.example.infraestructura;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ConexionBD {
    private String url = "jdbc:h2:~/mensajeria_bd";
    private String usuario = "sa";
    private String contraseña = "";

    public Connection conectar (){
        try{
            Connection conexionAMIBD = DriverManager.getConnection(url,usuario,contraseña);
            System.out.println("Exito conectandonos a la BD");
            return conexionAMIBD;

        } catch (Exception error){
            System.out.println("error en la conexion" + error.getMessage());
            return null;

        }
    }

    public void crear_tabla_ruta(){
        String sql= """
                   CREATE TABLE IF NOT EXISTS ruta (
                                 id INT AUTO_INCREMENT PRIMARY KEY,
                                  origen VARCHAR(100),
                                  destino VARCHAR(100),
                                  distancia VARCHAR(100),
                                  fecha_salida VARCHAR(100),
                                  fecha_entrega VARCHAR(100),
                                  mensajero VARCHAR(100),
                                  vehiculo VARCHAR(100),
                                  estado VARCHAR(100),
                                  cantidad_paquetes VARCHAR
                               );
                
                """;

        try(
                Connection conexion=conectar();
                Statement chismeSQL=conexion.createStatement()){

            chismeSQL.execute(sql);
            System.out.println("Tabla de Ruta lista");


        } catch (Exception error){
            System.out.println("Fallamos creando la tabnla" + error.getMessage());

        }
    }

}
