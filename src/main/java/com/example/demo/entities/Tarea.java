package com.example.demo.entities;

public class Tarea {
    private Long id;
    private String title;
    private String fecha;
    private String status;

    public Tarea(Long id) {
        this.id = id;
    }

    public Tarea(String titulo, Long id, String fecha, String estado) {
        this.title = title;
        this.id = id;
        this.fecha = fecha;
        this.status = status;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}



