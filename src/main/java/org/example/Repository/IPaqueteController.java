package org.example.Repository;


import org.example.Model.Paquete;

import java.util.List;

public interface IPaqueteController {

    Integer guardarPaquete(Paquete paquete);

    Paquete buscarPaquetePorId(Integer id);

    List<Paquete> listarPaquetes();

    Boolean actualizarPaquete(Paquete paquete);

    Boolean eliminarPaquete(Integer id);

}
