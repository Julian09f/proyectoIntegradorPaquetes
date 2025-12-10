package org.example.View;

import org.example.Model.Paquete;
import org.example.Colors.TerminalColors;

public class Textos {

    public void mostrarMenu() {
        System.out.println(TerminalColors.ANSI_ORANGE + TerminalColors.ANSI_BOLD + """

        ╔════════════════════════════════════════╗
        ║     SISTEMA DE GESTIÓN DE PAQUETES     ║
        ╚════════════════════════════════════════╝
        
        """ + TerminalColors.ANSI_RESET);

        System.out.println(TerminalColors.ANSI_BRIGHT_YELLOW + "Ingresa tu opción:\n" + TerminalColors.ANSI_RESET);
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "✒️ 1. Registrar Paquete" + TerminalColors.ANSI_RESET);
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "🔍 2. Buscar Paquete por ID" + TerminalColors.ANSI_RESET);
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "📋 3. Lista de Paquetes" + TerminalColors.ANSI_RESET);
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "📝 4. Actualizar Paquete" + TerminalColors.ANSI_RESET);
        System.out.println(TerminalColors.ANSI_BRIGHT_RED + "🗑️ 5. Eliminar Paquete" + TerminalColors.ANSI_RESET);
        System.out.println(TerminalColors.ANSI_BLUE + "👋🏼 6. Salir" + TerminalColors.ANSI_RESET);
        System.out.println();
    }

    public void mostrarMenuDeEdicion() {
        System.out.println(TerminalColors.ANSI_ORANGE + TerminalColors.ANSI_ORANGE + """

        ╔════════════════════════════════════════╗
        ║            EDITAR PAQUETE              ║
        ╚════════════════════════════════════════╝
        
        """ + TerminalColors.ANSI_ORANGE);

        System.out.println(TerminalColors.ANSI_BRIGHT_YELLOW + "¿Qué deseas editar? 🛠️" + TerminalColors.ANSI_RESET);
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "  1. 📝 " + TerminalColors.ANSI_RESET + "Descripción");
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "  2. ⚖️ " + TerminalColors.ANSI_RESET + "Peso");
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "  3. 📏 " + TerminalColors.ANSI_RESET + "Altura");
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "  4. 📐 " + TerminalColors.ANSI_RESET + "Ancho");
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "  5. ↔️ " + TerminalColors.ANSI_RESET + "Largo");
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "  6. 🚚 " + TerminalColors.ANSI_RESET + "Estado");
        System.out.println(TerminalColors.ANSI_BRIGHT_BLUE + "  7. 💲 " + TerminalColors.ANSI_RESET + "Costo de Envío");
        System.out.println(TerminalColors.ANSI_BRIGHT_RED + "  8. ❌ " + TerminalColors.ANSI_RESET + "Cancelar");
        System.out.println();
    }

    public void listaDePaquetes(Paquete pq) {

        System.out.println(TerminalColors.ANSI_ORANGE + TerminalColors.ANSI_ORANGE + """

        ╔═════════════════════════════════════════════════╗
        ║             INFORMACIÓN DEL PAQUETE             ║
        ╚═════════════════════════════════════════════════╝
        
        """ + TerminalColors.ANSI_ORANGE);

        System.out.println("╔═════════════════════════════════════════════════╗\n");
        System.out.println(TerminalColors.ANSI_ORANGE + "📋 ID: " + TerminalColors.ANSI_RESET + TerminalColors.ANSI_BRIGHT_YELLOW + pq.getId() + TerminalColors.ANSI_RESET);
        System.out.println(TerminalColors.ANSI_ORANGE + "🗨️ Descripción: " + TerminalColors.ANSI_RESET + pq.getDescripcion());
        System.out.println(TerminalColors.ANSI_ORANGE + "⚖️ Peso (g): " + TerminalColors.ANSI_RESET + pq.getPesoGramos());
        System.out.println(TerminalColors.ANSI_ORANGE + "📏 Alto (cm): " + TerminalColors.ANSI_RESET + pq.getAltoCm());
        System.out.println(TerminalColors.ANSI_ORANGE + "📐 Ancho (cm): " + TerminalColors.ANSI_RESET + pq.getAnchoCm());
        System.out.println(TerminalColors.ANSI_ORANGE + "📐 Largo (cm): " + TerminalColors.ANSI_RESET + pq.getLargoCm());

        String estadoColor = pq.getEstado() ? TerminalColors.ANSI_BRIGHT_GREEN : TerminalColors.ANSI_BRIGHT_YELLOW;
        String estadoTexto = pq.getEstado() ? "Entregado ✅" : "Pendiente ⌛";
        System.out.println(TerminalColors.ANSI_ORANGE + "🚚 Estado: " + TerminalColors.ANSI_RESET + estadoColor + estadoTexto + TerminalColors.ANSI_RESET);

        System.out.println(TerminalColors.ANSI_ORANGE + "💰 Costo de Envío: " + TerminalColors.ANSI_RESET + "$" + pq.getCostoEnvio() + "\n");
        System.out.println(TerminalColors.ANSI_ORANGE + "╚═════════════════════════════════════════════════╝" + TerminalColors.ANSI_RESET);
        System.out.println();
    }

}
