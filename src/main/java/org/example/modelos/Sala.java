package org.example.modelos;

public class Sala {
    private String nombre;
    private Integer numero;
    private Integer capacidad;
    private String tipo;
    private String ubicacion;
    private String sonido;
    private String estado;
    private Boolean accesibilidad;

    public Sala() {
    }

    public Sala(String nombre, Integer numero, Integer capacidad, String tipo, String ubicacion, String sonido, String estado, Boolean accesibilidad) {
        this.nombre = nombre;
        this.numero = numero;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.sonido = sonido;
        this.estado = estado;
        this.accesibilidad = accesibilidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Integer getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(Integer capacidad) {
        this.capacidad = capacidad;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getSonido() {
        return sonido;
    }

    public void setSonido(String sonido) {
        this.sonido = sonido;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Boolean getAccesibilidad() {
        return accesibilidad;
    }

    public void setAccesibilidad(Boolean accesibilidad) {
        this.accesibilidad = accesibilidad;
    }
}
