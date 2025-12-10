package org.example.Controller;

import org.example.Model.Ruta;
import org.example.Repository.IRutaController;

import java.util.ArrayList;
import java.util.Scanner;

public class RutaController implements IRutaController {

    ArrayList<Ruta> rutas = new ArrayList<>();
    Ruta nuevaRuta = new Ruta();
    Integer idRuta = 1;


    @Override
    public void registrarRuta(String origen, String destino, Double distancia, String fechaSalida, String fechaEntrega, String mensajero, String vehiculo, Boolean estado, Integer cantidadPaquetes) {

        nuevaRuta.setId(idRuta++);
        nuevaRuta.setOrigen(origen);
        nuevaRuta.setDestino(destino);
        nuevaRuta.setDistancia(distancia);
        nuevaRuta.setFechaSalida(fechaSalida);
        nuevaRuta.setFechaEntrega(fechaEntrega);
        nuevaRuta.setMensajero(mensajero);
        nuevaRuta.setVehiculo(vehiculo);
        nuevaRuta.setEstado(estado);
        nuevaRuta.setCantidadPaquetes(cantidadPaquetes);

        System.out.println("Ruta registrada con éxito " + nuevaRuta.toString());

    }

    public void mostarMenu() {
        System.out.println("""
                
                INGRESA TU OPCIÓN:
                1.Crear Ruta
                2.Listar rutas activas
                3.Inactivar ruta
                4.Consultar rutas por ciudades
                5.Estimar tiempo de ruta
                6.Salir
                """);
    }

    public void mainMenu(Integer opcion, Scanner read) {

        if (opcion == 1) {

            read.nextLine();

            System.out.println("Ingresa el origen");
            String origen = read.nextLine();

            System.out.println("Ingresa el destino");
            String destino = read.nextLine();

            System.out.println("Ingresa la distancia");
            Double distancia = read.nextDouble();

            read.nextLine();

            System.out.println("Ingresa fecha de salida ");
            String fechaSalida = read.nextLine();

            System.out.println("Ingresa fecha de llegada ");
            String fechaLlegada = read.nextLine();

            System.out.println("Ingrese mensajero");
            String mensajero = read.nextLine();

            System.out.println("Ingresa vehiculo");
            String vehiculo = read.nextLine();

            System.out.println("Ingresa cantidad");
            Integer cantidad = read.nextInt();

            registrarRuta(origen, destino, distancia, fechaSalida, fechaLlegada, mensajero, vehiculo, true, cantidad);


        } else if (opcion == 2) {
            System.out.println("Proximamente");
        } else if (opcion == 3) {
            System.out.println("Proximamente");
        } else if (opcion == 4) {
            System.out.println("Proximamente");
        } else if (opcion == 5) {
            System.out.println("Proximamente");
        } else if (opcion == 6) {
            System.out.println("Hasta Pronto..........");
        } else {
            System.out.println("Opción no valida");
        }
    }
}