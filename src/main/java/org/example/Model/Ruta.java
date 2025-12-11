package org.example.Model;

public class Ruta {

    private Integer id;
    private String origen;
    private String destino;
    private Double distancia;
    private String fechaSalida;
    private String fechaEntrega;
    private String mensajero;
    private String vehiculo;
    private Boolean estado;
    private Integer cantidadPaquetes;

    public Ruta() {
    }

    public Ruta(Integer id, String origen, String destino, Double distancia, String fechaSalida, String fechaEntrega, String mensajero, String vehiculo, Boolean estado, Integer cantidadPaquetes) {
        this.id = id;
        this.origen = origen;
        this.destino = destino;
        this.distancia = distancia;
        this.fechaSalida = fechaSalida;
        this.fechaEntrega = fechaEntrega;
        this.mensajero = mensajero;
        this.vehiculo = vehiculo;
        this.estado = estado;
        this.cantidadPaquetes = cantidadPaquetes;
    }

    @Override
    public String toString() {
        return "Ruta{" +
                "id=" + id +
                ", origen='" + origen + '\'' +
                ", destino='" + destino + '\'' +
                ", distancia=" + distancia +
                ", fechaSalida='" + fechaSalida + '\'' +
                ", fechaEntrega='" + fechaEntrega + '\'' +
                ", mensajero='" + mensajero + '\'' +
                ", vehiculo='" + vehiculo + '\'' +
                ", estado='" + estado + '\'' +
                ", cantidadPaquetes=" + cantidadPaquetes +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public Double getDistancia() {
        return distancia;
    }

    public void setDistancia(Double distancia) {
        this.distancia = distancia;
    }

    public String getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(String fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getMensajero() {
        return mensajero;
    }

    public void setMensajero(String mensajero) {
        this.mensajero = mensajero;
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Integer getCantidadPaquetes() {
        return cantidadPaquetes;
    }

    public void setCantidadPaquetes(Integer cantidadPaquetes) {
        this.cantidadPaquetes = cantidadPaquetes;
    }
}
