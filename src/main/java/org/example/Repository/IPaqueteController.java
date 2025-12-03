package org.example.Repository;

public interface IPaqueteController {

    void registrarPaquete(String descripcion , Double pesoGramos, Double altoCm, Double anchoCm, Double largoCm , Double costoEnvio , Boolean estado, Boolean estadoRemitente);

    void buscarPaquetePorId(Integer idPaquete);

}
