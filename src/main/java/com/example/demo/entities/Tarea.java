package com.example.demo.entities;

public class Tarea {
    private Long id;
    private String titulo;
    private String fecha;
    private String estado;

    public Tarea(Long id) {
        this.id = id;
    }
    public Tarea(String titulo, Long id, String fecha, String estado) {
        this.titulo = titulo;
        this.id = id;
        this.fecha = fecha;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
