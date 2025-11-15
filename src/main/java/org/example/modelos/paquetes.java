package org.example.modelos;

public class paquetes {

    private Integer id;
    private Float peso;
    private String ubicacion;
    private String remitente;
    private String destinatario;
    private String estado;
    private String tipoContenido;
    private Float precioEnvio;
    private String fechaEnvio;

    public paquetes() {
    }

    public paquetes(Integer id, Float peso, String ubicacion, String remitente, String destinatario, String estado, String tipoContenido, Float precioEnvio, String fechaEnvio) {
        this.id = id;
        this.peso = peso;
        this.ubicacion = ubicacion;
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.estado = estado;
        this.tipoContenido = tipoContenido;
        this.precioEnvio = precioEnvio;
        this.fechaEnvio = fechaEnvio;
    }

    @Override
    public String toString() {
        return "paquetes{" +
                "id=" + id +
                ", peso=" + peso +
                ", ubicacion='" + ubicacion + '\'' +
                ", remitente='" + remitente + '\'' +
                ", destinatario='" + destinatario + '\'' +
                ", estado='" + estado + '\'' +
                ", tipoContenido='" + tipoContenido + '\'' +
                ", precioEnvio=" + precioEnvio +
                ", fechaEnvio='" + fechaEnvio + '\'' +
                '}';
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Float getPeso() {
        return peso;
    }

    public void setPeso(Float peso) {
        this.peso = peso;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getRemitente() {
        return remitente;
    }

    public void setRemitente(String remitente) {
        this.remitente = remitente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipoContenido() {
        return tipoContenido;
    }

    public void setTipoContenido(String tipoContenido) {
        this.tipoContenido = tipoContenido;
    }

    public Float getPrecioEnvio() {
        return precioEnvio;
    }

    public void setPrecioEnvio(Float precioEnvio) {
        this.precioEnvio = precioEnvio;
    }

    public String getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(String fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }
}
