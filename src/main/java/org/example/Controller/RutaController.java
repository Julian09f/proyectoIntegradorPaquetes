package org.example.Controller;

import org.example.Colors.TerminalColors;
import org.example.Model.Ruta;
import org.example.Repository.IRutaController;
import org.example.View.Textos;
import org.example.app.properties.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RutaController implements IRutaController {

    private final ConexionBD conectar = new ConexionBD();
    final Textos textos = new Textos();

    // 1. Crear ruta
    @Override
    public Integer guardarRuta(Ruta ruta) {
        final String insertarRutaQUERY = """
                INSERT INTO RUTAS 
                (ORIGEN, DESTINO, DISTANCIA, FECHA_SALIDA, FECHA_ENTREGA, 
                 MENSAJERO, VEHICULO, ESTADO, CANTIDAD_PAQUETES)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = conectar.conexionBD();
             PreparedStatement ps = conn.prepareStatement(insertarRutaQUERY, PreparedStatement.RETURN_GENERATED_KEYS)) {

            llamarStatement(ruta, ps);
            int filasAfectadas = ps.executeUpdate();

            if (filasAfectadas == 0) return null;

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
            return null;

        } catch (Exception e) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED +
                    "🚫 Error al guardar ruta: " + e.getMessage() +
                    TerminalColors.ANSI_RESET);
            return null;
        }
    }

    // 2. Listar rutas activas
    @Override
    public List<Ruta> listarRutasActivas() {
        List<Ruta> rutas = new ArrayList<>();
        final String listarActivasQUERY = "SELECT * FROM RUTAS WHERE ESTADO = 1";

        try (Connection conn = conectar.conexionBD();
             PreparedStatement ps = conn.prepareStatement(listarActivasQUERY);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                rutas.add(mapearRuta(rs));
            }
            return rutas;

        } catch (Exception e) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED +
                    "🚫 Error al listar rutas activas: " + e.getMessage() +
                    TerminalColors.ANSI_RESET);
        }
        return rutas;
    }

    // 3. Inactivar ruta (cambiar estado a false)
    @Override
    public Boolean inactivarRuta(Integer id) {
        final String inactivarQUERY = "UPDATE RUTAS SET ESTADO = 0 WHERE ID = ?";

        try (Connection conn = conectar.conexionBD();
             PreparedStatement ps = conn.prepareStatement(inactivarQUERY)) {

            ps.setInt(1, id);
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;

        } catch (Exception e) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED +
                    "🚫 Error al inactivar ruta: " + e.getMessage() +
                    TerminalColors.ANSI_RESET);
            return false;
        }
    }

    // 4. Consultar ruta por ciudades (origen / destino)
    @Override
    public List<Ruta> consultarRutasPorCiudades(String origen, String destino) {
        List<Ruta> rutas = new ArrayList<>();
        final String consultaPorCiudadesQUERY =
                "SELECT * FROM RUTAS WHERE ORIGEN = ? AND DESTINO = ?";

        try (Connection conn = conectar.conexionBD();
             PreparedStatement ps = conn.prepareStatement(consultaPorCiudadesQUERY)) {

            ps.setString(1, origen);
            ps.setString(2, destino);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rutas.add(mapearRuta(rs));
                }
            }

        } catch (Exception e) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED +
                    "🚫 Error al consultar rutas por ciudades: " + e.getMessage() +
                    TerminalColors.ANSI_RESET);
        }

        return rutas;
    }

    // 5. Estimar tiempo de ruta (horas) usando distancia de BD y velocidad promedio
    @Override
    public Double estimarTiempoRuta(Integer idRuta, Double velocidadKmH) {
        if (velocidadKmH == null || velocidadKmH <= 0) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED +
                    "🚫 La velocidad debe ser mayor a 0" +
                    TerminalColors.ANSI_RESET);
            return null;
        }

        final String buscarDistanciaQUERY =
                "SELECT DISTANCIA FROM RUTAS WHERE ID = ?";

        try (Connection conn = conectar.conexionBD();
             PreparedStatement ps = conn.prepareStatement(buscarDistanciaQUERY)) {

            ps.setInt(1, idRuta);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    double distancia = rs.getDouble("DISTANCIA");
                    double tiempoHoras = distancia / velocidadKmH;
                    return tiempoHoras;
                } else {
                    System.out.println(TerminalColors.ANSI_BRIGHT_YELLOW +
                            "⚠ No se encontró ruta con ID: " + idRuta +
                            TerminalColors.ANSI_RESET);
                    return null;
                }
            }

        } catch (Exception e) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED +
                    "🚫 Error al estimar tiempo de ruta: " + e.getMessage() +
                    TerminalColors.ANSI_RESET);
            return null;
        }
    }

    // -----------------------------------------
    // Métodos adicionales útiles (no pedidos, pero prácticos)
    // -----------------------------------------

    @Override
    public Ruta buscarRutaPorId(Integer id) {
        final String buscarPorIdQUERY = "SELECT * FROM RUTAS WHERE ID = ?";

        try (Connection conn = conectar.conexionBD();
             PreparedStatement ps = conn.prepareStatement(buscarPorIdQUERY)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearRuta(rs);
                }
            }

        } catch (Exception e) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED +
                    "🚫 Error al buscar ruta por ID: " + e.getMessage() +
                    TerminalColors.ANSI_RESET);
        }
        return null;
    }

    @Override
    public List<Ruta> listarRutas() {
        List<Ruta> rutas = new ArrayList<>();
        final String listarQUERY = "SELECT * FROM RUTAS";

        try (Connection conn = conectar.conexionBD();
             PreparedStatement ps = conn.prepareStatement(listarQUERY);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                rutas.add(mapearRuta(rs));
            }
            return rutas;

        } catch (Exception e) {
            System.out.println(TerminalColors.ANSI_BRIGHT_RED +
                    "🚫 Error al listar rutas: " + e.getMessage() +
                    TerminalColors.ANSI_RESET);
        }
        return rutas;
    }

    // -----------------------------------------
    // Helpers privados (igual que en PaqueteController)
    // -----------------------------------------

    private void llamarStatement(Ruta ruta, PreparedStatement ps) throws SQLException {
        ps.setString(1, ruta.getOrigen());
        ps.setString(2, ruta.getDestino());
        ps.setDouble(3, ruta.getDistancia());
        ps.setString(4, ruta.getFechaSalida());
        ps.setString(5, ruta.getFechaEntrega());
        ps.setString(6, ruta.getMensajero());
        ps.setString(7, ruta.getVehiculo());
        ps.setBoolean(8, ruta.getEstado());
        ps.setInt(9, ruta.getCantidadPaquetes());
    }

    private Ruta mapearRuta(ResultSet rs) throws SQLException {
        Ruta r = new Ruta();
        r.setId(rs.getInt("ID"));
        r.setOrigen(rs.getString("ORIGEN"));
        r.setDestino(rs.getString("DESTINO"));
        r.setDistancia(rs.getDouble("DISTANCIA"));
        r.setFechaSalida(rs.getString("FECHA_SALIDA"));
        r.setFechaEntrega(rs.getString("FECHA_ENTREGA"));
        r.setMensajero(rs.getString("MENSAJERO"));
        r.setVehiculo(rs.getString("VEHICULO"));
        r.setEstado(rs.getBoolean("ESTADO"));
        r.setCantidadPaquetes(rs.getInt("CANTIDAD_PAQUETES"));
        return r;
    }

    // (Opcional) Menú de consola para rutas, similar al de Paquete
    public void mainMenuRutas(Integer option, Scanner read) {
        switch (option) {
            case 1 -> {
                read.nextLine();
                System.out.println("Origen:");
                String origen = read.nextLine();

                System.out.println("Destino:");
                String destino = read.nextLine();

                System.out.println("Distancia en km:");
                Double distancia = read.nextDouble();
                read.nextLine();

                System.out.println("Fecha salida (yyyy-MM-dd):");
                String fechaSalida = read.nextLine();

                System.out.println("Fecha entrega (yyyy-MM-dd):");
                String fechaEntrega = read.nextLine();

                System.out.println("Mensajero:");
                String mensajero = read.nextLine();

                System.out.println("Vehiculo:");
                String vehiculo = read.nextLine();

                System.out.println("Cantidad de paquetes:");
                Integer cantidadPaquetes = read.nextInt();

                Ruta nuevaRuta = new Ruta(
                        null, origen, destino, distancia,
                        fechaSalida, fechaEntrega,
                        mensajero, vehiculo,
                        true, // estado activa
                        cantidadPaquetes
                );

                Integer idGenerado = guardarRuta(nuevaRuta);
                System.out.println(idGenerado != null
                        ? "Ruta creada con ID: " + idGenerado
                        : "No se pudo crear la ruta");
            }
            case 2 -> {
                List<Ruta> activas = listarRutasActivas();
                if (activas.isEmpty()) {
                    System.out.println("No hay rutas activas.");
                } else {
                    activas.forEach(r ->
                            System.out.println(
                                    "ID: " + r.getId() +
                                            " | " + r.getOrigen() + " -> " + r.getDestino() +
                                            " | Distancia: " + r.getDistancia() + " km"
                            )
                    );
                }
            }
            case 3 -> {
                System.out.println("ID de la ruta a inactivar:");
                Integer id = read.nextInt();
                Boolean ok = inactivarRuta(id);
                System.out.println(ok ? "Ruta inactivada correctamente." : "No se pudo inactivar la ruta.");
            }
            case 4 -> {
                read.nextLine();
                System.out.println("Origen:");
                String origen = read.nextLine();
                System.out.println("Destino:");
                String destino = read.nextLine();

                List<Ruta> rutas = consultarRutasPorCiudades(origen, destino);
                if (rutas.isEmpty()) {
                    System.out.println("No se encontraron rutas para esas ciudades.");
                } else {
                    rutas.forEach(r ->
                            System.out.println(
                                    "ID: " + r.getId() +
                                            " | " + r.getOrigen() + " -> " + r.getDestino() +
                                            " | Distancia: " + r.getDistancia() + " km"
                            )
                    );
                }
            }
            case 5 -> {
                System.out.println("ID de la ruta:");
                Integer idRuta = read.nextInt();
                System.out.println("Velocidad promedio (km/h):");
                Double velocidad = read.nextDouble();

                Double tiempoHoras = estimarTiempoRuta(idRuta, velocidad);
                if (tiempoHoras != null) {
                    System.out.printf("⏱ Tiempo estimado: %.2f horas%n", tiempoHoras);
                }
            }
            default -> System.out.println("Opción no válida para rutas.");
        }
    }
}