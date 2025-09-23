package org.example.modelos;

public class Asiento {
    private Integer fila;
    private Integer numero;
    private String estado;
    private String material;
    private String tamaño;
    private Integer numeracionUnica;
    private Double precio;
    private Boolean esVIP;

    public Asiento() {
    }

    public Asiento(Integer fila, Integer numero, String estado, String material, String tamaño, Integer numeracionUnica, Double precio, Boolean esVIP) {
        this.fila = fila;
        this.numero = numero;
        this.estado = estado;
        this.material = material;
        this.tamaño = tamaño;
        this.numeracionUnica = numeracionUnica;
        this.precio = precio;
        this.esVIP = esVIP;
    }

    public Integer getFila() {
        return fila;
    }

    public void setFila(Integer fila) {
        this.fila = fila;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public Integer getNumeracionUnica() {
        return numeracionUnica;
    }

    public void setNumeracionUnica(Integer numeracionUnica) {
        this.numeracionUnica = numeracionUnica;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Boolean getEsVIP() {
        return esVIP;
    }

    public void setEsVIP(Boolean esVIP) {
        this.esVIP = esVIP;
    }
}
