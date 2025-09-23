package org.example.modelos;

public class Pelicula {
    private String titulo;
    private String genero;
    private Double duracion;
    private String director;
    private String idioma;
    private Integer anoEstreno;
    private String clasificacion;
    private String siopsis;

    public Pelicula() {
    }

    public Pelicula(String titulo, String genero, Double duracion, String director, String idioma, Integer anoEstreno, String clasificacion, String siopsis) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.director = director;
        this.idioma = idioma;
        this.anoEstreno = anoEstreno;
        this.clasificacion = clasificacion;
        this.siopsis = siopsis;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Double getDuracion() {
        return duracion;
    }

    public void setDuracion(Double duracion) {
        this.duracion = duracion;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getAnoEstreno() {
        return anoEstreno;
    }

    public void setAnoEstreno(Integer anoEstreno) {
        this.anoEstreno = anoEstreno;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getSiopsis() {
        return siopsis;
    }

    public void setSiopsis(String siopsis) {
        this.siopsis = siopsis;
    }
}
