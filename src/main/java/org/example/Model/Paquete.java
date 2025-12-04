package org.example.Model;

public class Paquete {

    Integer id;
    Integer idRemitente;
    String descripcion;
    Double pesoGramos;
    Double altoCm;
    Double anchoCm;
    Double largoCm;
    Boolean estado;
    Boolean estadoRemitente;
    Double costoEnvio;

    public Paquete() {
    }

    public Paquete(Integer id, Integer idRemitente, String descripcion, Double pesoGramos, Double altoCm, Double anchoCm, Double largoCm, Boolean estado, Double costoEnvio) {
        this.id = id;
        this.idRemitente = idRemitente;
        this.descripcion = descripcion;
        this.pesoGramos = pesoGramos;
        this.altoCm = altoCm;
        this.anchoCm = anchoCm;
        this.largoCm = largoCm;
        this.estado = estado;
        this.costoEnvio = costoEnvio;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdRemitente() {
        return idRemitente;
    }

    public void setIdRemitente(Integer idRemitente) {
        this.idRemitente = idRemitente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPesoGramos() {
        return pesoGramos;
    }

    public void setPesoGramos(Double pesoGramos) {
        this.pesoGramos = pesoGramos;
    }

    public Double getAltoCm() {
        return altoCm;
    }

    public void setAltoCm(Double altoCm) {
        this.altoCm = altoCm;
    }

    public Double getAnchoCm() {
        return anchoCm;
    }

    public void setAnchoCm(Double anchoCm) {
        this.anchoCm = anchoCm;
    }

    public Double getLargoCm() {
        return largoCm;
    }

    public void setLargoCm(Double largoCm) {
        this.largoCm = largoCm;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Boolean getEstadoRemitente() {
        return estadoRemitente;
    }

    public void setEstadoRemitente(Boolean estadoRemitente) {
        this.estadoRemitente = estadoRemitente;
    }

    public Double getCostoEnvio() {
        return costoEnvio;
    }

    public void setCostoEnvio(Double costoEnvio) {
        this.costoEnvio = costoEnvio;
    }

    @Override
    public String toString() {
        return "Paquete{" +
                "id=" + id +
                ", idRemitente=" + idRemitente +
                ", Descripción='" + descripcion + '\'' +
                ", pesoGramos=" + pesoGramos +
                ", altoCm=" + altoCm +
                ", anchoCm=" + anchoCm +
                ", largoCm=" + largoCm +
                ", estado=" + estado +
                ", costoEnvío =" + costoEnvio +
                '}';
    }
}
