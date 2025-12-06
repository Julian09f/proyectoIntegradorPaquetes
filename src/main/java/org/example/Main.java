 package org.example;

 import org.example.Controller.PaqueteController;
 import org.example.infraestructura.ConexionBD;
 import org.h2.tools.Server;

 import java.util.Scanner;

 public class Main {
    public static void main(String[] args) throws Exception{

        PaqueteController controller = new PaqueteController();
        Scanner sc = new Scanner(System.in);
/*
        while (true){

            Integer option;
            controller.mostrarMenu();
            option = sc.nextInt();
            controller.mainMenu(option , sc);
*/
            // Consola H2 en http://localhost:8082
            Server.createWebServer("-webAllowOthers", "-webPort", "8083").start();

            //Activando la conexion y creando las tablas
            ConexionBD conexion = new ConexionBD();
            conexion.crear_tabla_ruta();

            //pedir datos
            //scanner




        }

    }
