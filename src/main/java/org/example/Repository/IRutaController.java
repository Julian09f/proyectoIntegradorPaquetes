package org.example.Repository;

import org.example.Model.Ruta;
import java.util.List;

public interface IRutaController {

    // 1. Crear ruta
    Integer guardarRuta(Ruta ruta);

    // 2. Listar rutas activas
    List<Ruta> listarRutasActivas();

    // 3. Inactivar ruta
    Boolean inactivarRuta(Integer id);

    // 4. Consultar ruta por ciudades (origen / destino)
    List<Ruta> consultarRutasPorCiudades(String origen, String destino);

    // 5. Estimar tiempo de ruta (en horas) a partir del ID de la ruta y la velocidad promedio
    Double estimarTiempoRuta(Integer idRuta, Double velocidadKmH);

    // (Opcionales pero muy útiles)
    Ruta buscarRutaPorId(Integer id);

    List<Ruta> listarRutas(); // todas (activas e inactivas)
}






