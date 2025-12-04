package org.example.Controller;
import org.example.Model.Paquete;
import org.example.Repository.IPaqueteController;

import java.util.ArrayList;
import java.util.Scanner;

public class PaqueteController implements IPaqueteController {

    ArrayList<Paquete> paquetes  = new ArrayList<>();
    Paquete nuevoPaquete = new Paquete();
    Integer idPaquete = 1;
    Integer idPaqueteRemitente = 1;

    @Override
    public void registrarPaquete(String descripcion, Double pesoGramos, Double altoCm, Double anchoCm, Double largoCm, Double costoEnvio  , Boolean estado, Boolean estadoRemitente) {

        nuevoPaquete.setId( idPaquete ++);
        nuevoPaquete.setIdRemitente( idPaqueteRemitente ++);
        nuevoPaquete.setDescripcion(descripcion);
        nuevoPaquete.setPesoGramos(pesoGramos);
        nuevoPaquete.setAltoCm(altoCm);
        nuevoPaquete.setAnchoCm(anchoCm);
        nuevoPaquete.setLargoCm(largoCm);
        nuevoPaquete.setCostoEnvio(costoEnvio);
        nuevoPaquete.setEstado(estado);
        nuevoPaquete.setEstado(estadoRemitente);
        paquetes.add(nuevoPaquete);

        System.out.println("Paquete registrado con éxito" + nuevoPaquete.toString());


    }

    @Override
    public void buscarPaquetePorId(Integer idPaquete) {

        if (nuevoPaquete.getId().equals(idPaquete)) {
            mostrarPaqueteEncontrado(nuevoPaquete);
        }else{
            System.out.println("Paquete no encontrado");
        }

    }

    public void mostrarMenu(){
        System.out.println("""
                
                Ingresa tu opción:
                
                1. Registrar Paquete
                2. Buscar Paquete por ID
                3. Salir
                
                """);
    }

    public void mostrarPaqueteEncontrado(Paquete paqueteEncontrado){
        System.out.println("Paquete encontrado: 🔻\n");
        System.out.println("====================================================== \n");
        System.out.println("ID Paquete: " + paqueteEncontrado.getId());
        System.out.println("ID Remitente: " + paqueteEncontrado.getIdRemitente());
        System.out.println("Descripción: " + paqueteEncontrado.getDescripcion());
        System.out.print("Estado: ");
        System.out.println(paqueteEncontrado.getEstado() ? "Estado: Enviado 🚗" : "Estado: No enviado ⌛");
        System.out.println("\n======================================================");
    }

    public void mainMenu(Integer option , Scanner read){
        if (option == 1){

            read.nextLine();

            System.out.println("Ingresa la descripción del paquete:");
            String descripcion = read.nextLine();

            System.out.println("Ingresa el peso en gramos:");
            Double pesoGramos = read.nextDouble();

            System.out.println("Ingresa el alto en cm:");
            Double altoCm = read.nextDouble();

            System.out.println("Ingresa el ancho en cm:");
            Double anchoCm = read.nextDouble();

            System.out.println("Ingresa el largo en cm:");
            Double largoCm = read.nextDouble();

            System.out.println("Ingresa el costo de envío:");
            Double costoEnvio = read.nextDouble();

            registrarPaquete(descripcion , pesoGramos, altoCm, anchoCm, largoCm , costoEnvio , true , true);


        } else if (option == 2) {

            System.out.println("Ingresa el ID del paquete:");
            Integer idPaqueteEncontrar = read.nextInt();

            buscarPaquetePorId(idPaqueteEncontrar);

        } else if (option == 3) {
            System.out.println("Salir");
            System.exit(0);
        } else {
            System.out.println("Opción no válida");
        }
    }

}
