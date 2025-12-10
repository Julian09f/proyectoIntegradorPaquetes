package org.example.Controller;

import org.example.Colors.TerminalColors;
import org.example.Model.Paquete;
import org.example.Repository.IPaqueteController;
import org.example.View.Textos;
import org.example.app.properties.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PaqueteController implements IPaqueteController {

    private final ConexionBD conectar = new ConexionBD();
    final Textos textos = new Textos();

    // Guardar Paquete
    @Override
    public Integer guardarPaquete(Paquete paquete) {

        String insertarDatosQUERY = "INSERT INTO PAQUETES (DESCRIPCION, PESO_GRAMOS, ALTO_CM, ANCHO_CM, LARGO_CM, ESTADO, COSTO_ENVIO) VALUES ( ? , ? , ? , ? , ? , ? , ?) ";
        try (Connection conn = conectar.conexionBD(); PreparedStatement ps = conn.prepareStatement(insertarDatosQUERY, PreparedStatement.RETURN_GENERATED_KEYS)) {

            llamarStatement(paquete, ps);
            Integer filasAfectadas = ps.executeUpdate();

            if (filasAfectadas == 0) return null;
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

            return null;

        } catch (Exception e) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED + "🚫 Hubo un error: " + e.getMessage() + TerminalColors.ANSI_RESET);
            return null;
        }

    }

    // Buscar Paquete por ID
    @Override
    public Paquete buscarPaquetePorId(Integer id) {

        final String buscarPorIdQUERY = "SELECT * FROM PAQUETES WHERE ID = ?";
        try (Connection conn = conectar.conexionBD(); PreparedStatement ps = conn.prepareStatement(buscarPorIdQUERY)) {

            ps.setInt(1, id); // el setInt lo que hace es reemplazar el ? por el valor de id
            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapearPaquete(rs);
                }
            }

        } catch (Exception e) {

            System.out.println(TerminalColors.ANSI_BRIGHT_RED + "🚫 Hubo un error: " + e.getMessage() + TerminalColors.ANSI_RESET);

        }

        return null;

    }

    // Listar Paquetes
    @Override
    public List<Paquete> listarPaquetes() {

        List<Paquete> pq = new ArrayList<>();
        final String listaPaqueteQUERY = "SELECT * FROM PAQUETES";

        try (Connection conn = conectar.conexionBD(); PreparedStatement ps = conn.prepareStatement(listaPaqueteQUERY); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                pq.add(mapearPaquete(rs));
            }

            return pq;

        } catch (Exception e) {

            System.out.println(TerminalColors.ANSI_BRIGHT_RED + "🚫 Hubo un error: " + e.getMessage() + TerminalColors.ANSI_RESET);

        }

        return pq;
    }

    // Actualizar Paquete
    @Override
    public Boolean actualizarPaquete(Paquete paquete) {

        final String updateQuery = "UPDATE PAQUETES SET DESCRIPCION = ?, PESO_GRAMOS = ?, ALTO_CM = ?, ANCHO_CM = ?, LARGO_CM = ?, ESTADO = ?, COSTO_ENVIO = ? WHERE ID = ?";

        if (paquete.getId() == null) return false;
        try (Connection conn = conectar.conexionBD(); PreparedStatement ps = conn.prepareStatement(updateQuery)) {

            llamarStatement(paquete, ps);
            ps.setInt(8, paquete.getId());

            Integer filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED + "🚫 Hubo un error: " + e.getMessage() + TerminalColors.ANSI_RESET);
            return false;
        }

    }

    // Eliminar Paquete
    @Override
    public Boolean eliminarPaquete(Integer id) {

        final String deleteQuery = "DELETE FROM PAQUETES WHERE ID = ?";
        try (Connection conn = conectar.conexionBD(); PreparedStatement ps = conn.prepareStatement(deleteQuery)) {

            ps.setInt(1, id);
            Integer filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (Exception e) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED + "🚫 Hubo un error: " + e.getMessage() + TerminalColors.ANSI_RESET);
            return false;
        }

    }

    // Este Método llama a los valores del paquete para insertarlos en la base de datos
    private void llamarStatement(Paquete paquete, PreparedStatement ps) throws SQLException {

        ps.setString(1, paquete.getDescripcion());
        ps.setDouble(2, paquete.getPesoGramos());
        ps.setDouble(3, paquete.getAltoCm());
        ps.setDouble(4, paquete.getAnchoCm());
        ps.setDouble(5, paquete.getLargoCm());
        ps.setBoolean(6, paquete.getEstado());
        ps.setDouble(7, paquete.getCostoEnvio());

    }

    // Este Método imprime el valor de cada columna de la tabla paquetes
    private Paquete mapearPaquete(ResultSet rs) throws SQLException {

        Paquete p = new Paquete();
        p.setId(rs.getInt("ID"));
        p.setDescripcion(rs.getString("DESCRIPCION"));
        p.setPesoGramos(rs.getDouble("PESO_GRAMOS"));
        p.setAltoCm(rs.getDouble("ALTO_CM"));
        p.setAnchoCm(rs.getDouble("ANCHO_CM"));
        p.setLargoCm(rs.getDouble("LARGO_CM"));
        p.setEstado(rs.getBoolean("ESTADO"));
        p.setCostoEnvio(rs.getDouble("COSTO_ENVIO"));
        return p;

    }

    // Este Método forma parte del menu de edición y válida que el valor ingresado si sean numéricos
    public Boolean validateDouble(Double valor) {

        if (valor.isNaN()) {

            System.out.println(TerminalColors.ANSI_BRIGHT_RED + "🚫 Valor Invalido" + TerminalColors.ANSI_RESET);
            return false;

        } else {

            return true;

        }

    }

    // Estos Métodos únicamente muestran el menu y manejan las opciones del menu principal
    public void mainMenu(Integer option, Scanner read) {

        switch (option) {

            // Registrar Un nuevo Paquete
            case 1 -> {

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

                Paquete nuevoPaquete = new Paquete(null, descripcion, pesoGramos, altoCm, anchoCm, largoCm, false, costoEnvio);
                guardarPaquete(nuevoPaquete);
            }

            // Encontrar Paquete por ID
            case 2 -> {

                System.out.println("Ingresa el ID del paquete:");
                Integer idPaqueteEncontrar = read.nextInt();

                try {

                    Paquete paqueteEncontrado = buscarPaquetePorId(idPaqueteEncontrar);

                    if (paqueteEncontrado != null) {

                        textos.listaDePaquetes(paqueteEncontrado);

                    } else {

                        System.out.println(TerminalColors.ANSI_BRIGHT_YELLOW + "⚠️ No se encontró un paquete con el ID proporcionado: " + idPaqueteEncontrar + TerminalColors.ANSI_RESET);

                    }

                } catch (Exception e) {

                    System.out.println(TerminalColors.ANSI_BRIGHT_RED + "🚫 Valor Invalido" + TerminalColors.ANSI_RESET);

                }

            }

            // Lista de Paquetes
            case 3 -> {

                List<Paquete> listaPaquetes = listarPaquetes();

                if (listaPaquetes.isEmpty()) {

                    System.out.println(TerminalColors.ANSI_BRIGHT_YELLOW + "⚠️ No Hay paquetes registrados " + TerminalColors.ANSI_RESET);

                } else {

                    for (Paquete pq : listaPaquetes) {
                        textos.listaDePaquetes(pq);
                    }

                }

            }

            // Actualizar Paquete
            case 4 -> {

                System.out.println(" Ingresa el Id a editar");
                Integer id = read.nextInt();

                try {

                    Paquete paqueteExistente = buscarPaquetePorId(id);
                    Integer opcionMenu;

                    if (paqueteExistente == null) {

                        System.out.println(" Ese paquete no exites.");

                    } else {

                        textos.mostrarMenuDeEdicion();
                        opcionMenu = read.nextInt();
                        read.nextLine();
                        editMenu(opcionMenu, read, paqueteExistente);

                    }

                } catch (NumberFormatException e) {

                    System.out.println("Error " + e.getMessage());

                }

            }

            // Eliminar Paquete
            case 5 -> {

                System.out.println("ID a eliminar: ");
                Integer idEliminar = read.nextInt();

                try {

                    Boolean eliminado = eliminarPaquete(idEliminar);
                    System.out.printf(eliminado ? "Paquete Eliminado Exitosamente. ✅" : "Error al eliminar el paquete. ❌");

                    if (eliminado) {
                        System.out.println(" Paquete eliminado correctamente ");
                    } else {
                        System.out.println(" No se pudo eliminar el paquete, verifica el ID ");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error " + e.getMessage());
                }

            }

            // Salir
            case 6 -> {

                System.out.println("Saliendo del sistema... 👋🏼");
                System.exit(0);

            }

            default -> System.out.println("Opción no permitida");
        }
    }

    // Menu de la opcion 4 (Editar paquete)
    private void editMenu(Integer Option, Scanner read, Paquete pq) {

        switch (Option) {

            //  Editar Descripción
            case 1 -> {

                System.out.println("Descripción: (" + " valor actual: " + pq.getDescripcion() + "):  ");
                String Descripcion = read.nextLine();

                if (!Descripcion.isBlank()) {
                    pq.setDescripcion(Descripcion);
                    System.out.println("Valor editado correctamente");
                }

                Boolean descripcionActualizada = actualizarPaquete(pq);
                System.out.println(descripcionActualizada ? "Actualizado Correctamente" : "Error al Actualizar");

            }

            // Editar Peso
            case 2 -> {

                System.out.println("Peso: (" + " valor actual: " + pq.getPesoGramos() + "):  ");
                Double pesoGramos = read.nextDouble();
                validateDouble(pesoGramos);
                if (validateDouble(pesoGramos) == true) {
                    pq.setPesoGramos(pesoGramos);

                }

                Boolean pesoActualizado = actualizarPaquete(pq);
                System.out.println(pesoActualizado ? "Actualizado Correctamente" : "Error al Actualizar");

            }

            // Editar Altura
            case 3 -> {

                System.out.println("Altura: (" + " valor actual: " + pq.getAltoCm() + "):  ");
                Double altoCm = read.nextDouble();
                validateDouble(altoCm);

                if (validateDouble(altoCm) == true) {
                    pq.setAltoCm(altoCm);
                }

                Boolean alturaActualizada = actualizarPaquete(pq);
                System.out.println(alturaActualizada ? "Actualizado Correctamente" : "Error al Actualizar");

            }

            // Editar Ancho
            case 4 -> {

                System.out.println("Ancho: (" + " valor actual: " + pq.getAnchoCm() + "):  ");
                Double ancho = read.nextDouble();
                validateDouble(ancho);
                if (validateDouble(ancho) == true) {
                    pq.setAnchoCm(ancho);
                }

                Boolean anchoActualizado = actualizarPaquete(pq);
                System.out.println(anchoActualizado ? "Actualizado Correctamente" : "Error al Actualizar");

            }

            // Editar Largo
            case 5 -> {

                System.out.println("Longitud: (" + " valor actual: " + pq.getLargoCm() + "):  ");
                Double longitud = read.nextDouble();
                validateDouble(longitud);
                if (validateDouble(longitud) == true) {
                    pq.setLargoCm(longitud);
                }

                Boolean largoActualizado = actualizarPaquete(pq);
                System.out.println(largoActualizado ? "Actualizado Correctamente" : "Error al Actualizar");

            }

            // Editar Estado
            case 6 -> {

                System.out.println(" Deseas cambiar el estado a entregado? Y/N");
                String estadoOpcion = read.nextLine();

                if (!estadoOpcion.isBlank()) {

                    if (estadoOpcion.equalsIgnoreCase("Y")) {

                        pq.setEstado(true);

                    } else if (estadoOpcion.equalsIgnoreCase("N")) {

                        pq.setEstado(false);

                    }

                } else {

                    System.out.println("Valor en blanco");

                }

                Boolean estadoActualizado = actualizarPaquete(pq);
                System.out.println(estadoActualizado ? "Actualizado Correctamente" : "Error al Actualizar");

            }

            // Editar Costo de Envío
            case 7 -> {

                System.out.println("Costo de envío: (" + " valor actual: " + pq.getCostoEnvio() + "):  ");
                Double costoEnvio = read.nextDouble();
                validateDouble(costoEnvio);
                if (validateDouble(costoEnvio) == true) {
                    pq.setCostoEnvio(costoEnvio);
                }

                Boolean costoEnvioEditado = actualizarPaquete(pq);
                System.out.println(costoEnvioEditado ? "Actualizado Correctamente" : "Error al Actualizar");

            }

            // Cancelar Edición
            case 8 -> System.out.println(" Nada fue editado");

            // Opción inválida
            default -> System.out.println("Valor invalido");

        }
    }

}
