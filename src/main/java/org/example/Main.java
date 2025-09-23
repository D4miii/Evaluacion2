package org.example;


import org.example.modelos.*;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente();
        cliente.setNombre("Samuel");
        cliente.setDocumento("1234567");
        cliente.setCorreo("estebanquito@gmail.com");
        cliente.setTelefono("3215894");
        cliente.setDireccion("Cr80 #20-10");
        cliente.setFechaNacimiento(LocalDate.now());
        Cliente clienteDno = new Cliente("Carlos", "789456", "carlos2020@gmail.com", "912345", "Av 56#88BB", LocalDate.now(), "Masculino", "Casado");

        Pelicula pelicula = new Pelicula();
        pelicula.setTitulo("Aventura Extrema");
        pelicula.setGenero("Aventura");
        pelicula.setDuracion(2.50);
        pelicula.setDirector("Max Steele");
        pelicula.setIdioma("Inglés");
        pelicula.setAnoEstreno(2010);
        pelicula.setClasificacion("+18");
        pelicula.setSiopsis("Un grupo de exploradores se enfrentan a peligros desconocidos");
        Pelicula peliculaDos = new Pelicula("La Carrera Mortal", "Acción", 1.50, "John Woo", "Inglés", 2005, "+16", "Un corredor de autos en una misión secreta");

        Sala sala = new Sala();
        sala.setNombre("CineStar");
        sala.setNumero(7);
        sala.setCapacidad(100);
        sala.setTipo("VIP");
        sala.setUbicacion("Madrid");
        sala.setSonido("Surround 5.1");
        sala.setEstado("Excelente");
        sala.setAccesibilidad(true);
        Sala salaDos = new Sala("Cinema Plaza", 8, 120, "Familia", "Dolby Atmos", "Estéreo", "Muy bueno", true);

        Asiento asiento = new Asiento();
        asiento.setFila(3);
        asiento.setNumero(8);
        asiento.setEstado("Nuevo");
        asiento.setMaterial("Cuero con cojín de espuma");
        asiento.setTamaño("Grande");
        asiento.setNumeracionUnica(25);
        asiento.setPrecio(25000.00);
        asiento.setEsVIP(true);
        Asiento asientoDos = new Asiento(4, 22, "Excelente", "Cuero con cojín de espuma", "Grande", 12, 18000.00, true);

        Reserva reserva = new Reserva();
        reserva.setIdReserva(45);
        reserva.setCliente("Laura");
        reserva.setPelicula("La Carrera Mortal");
        reserva.setAsiento(10);
        reserva.setFecha(LocalDate.now());
        Reserva reservados = new Reserva(50, "Juan", "Aventura Extrema", 5, LocalDate.now());
    }
