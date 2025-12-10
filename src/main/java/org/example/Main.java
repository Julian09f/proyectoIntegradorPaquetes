 package org.example;

 import org.example.Controller.PaqueteController;
 import org.example.Controller.RutaController;
 import org.example.infraestructura.ConexionBD;
 import org.h2.tools.Server;

 import java.util.Scanner;

 public class Main {
    public static void main(String[] args) throws Exception{

        //PaqueteController controller = new PaqueteController();
        RutaController  ruta = new RutaController();
        Scanner sc = new Scanner(System.in);
/*
 import org.example.View.Textos;
 import org.example.app.properties.ConexionBD;
 import org.h2.tools.Server;
 import java.util.Scanner;

 public class Main {
    public static void main(String[] args) throws  Exception {

        // Iniciando el servidor de la base de datos H2
        Server.createWebServer("-webAllowOthers", "-webPort", "8080").start();

        // llamando la conexión a la base de datos y creando la tabla
        ConexionBD conectar = new ConexionBD();
        conectar.crearTablaPaquete();

        // llamando el controlador y el Objeto Scanner
        PaqueteController controller = new PaqueteController();
        Scanner sc = new Scanner(System.in);

        // Llamando los métodos que solamente muestran textos en consola
        Textos textos = new Textos();

        while (true){

            Integer option;
            textos.mostrarMenu();
            option = sc.nextInt();
            controller.mainMenu(option , sc);
            }
*/
            // Consola H2 en http://localhost:8083
            Server.createWebServer("-webAllowOthers", "-webPort", "8083").start();

            //Activando la conexion y creando las tablas
           // ConexionBD conexion = new ConexionBD();
           // conexion.crear_tabla_ruta();

        while (true){

            Integer option;
            ruta.mostarMenu();
            option = sc.nextInt();
            ruta.mainMenu(option,sc);
        }

            //pedir datos
            //scanner




        }

    }
