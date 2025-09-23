package org.example.modelos;

import java.time.LocalDate;

public class Reserva {
    private Integer idReserva;
    private String cliente;
    private String Pelicula;
    private Integer asiento;
    private LocalDate fecha;

    public Reserva() {
    }

    public Reserva(Integer idReserva, String cliente, String pelicula, Integer asiento, LocalDate fecha) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        Pelicula = pelicula;
        this.asiento = asiento;
        this.fecha = fecha;
    }

    public Integer getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Integer idReserva) {
        this.idReserva = idReserva;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getPelicula() {
        return Pelicula;
    }

    public void setPelicula(String pelicula) {
        Pelicula = pelicula;
    }

    public Integer getAsiento() {
        return asiento;
    }

    public void setAsiento(Integer asiento) {
        this.asiento = asiento;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
