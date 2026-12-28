package com.transplog.transplog.domain.model;


public class Cliente {

    private Integer id;
    private String nombre;
    private String telefono;
    private String direccion;
    private Boolean estado;

    public Cliente(Integer id, String nombre, String telefono, String direccion, Boolean estado){
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
        this.estado = estado;
        validar();
    }

    private void validar(){
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (telefono == null || telefono.isBlank()) {
           throw new IllegalArgumentException("El telefono es obligatorio");
        }

        if (direccion == null || direccion.isBlank()) {
           throw new IllegalArgumentException("la direccion es obligatoria");
        }
    }

    //getters
    public Integer getId(){
        return this.id;
    }

    public String getNombre(){
        return this.nombre;
    }

    public String getTelefono(){
        return this.telefono;
    }

    public String getDireccion(){
        return this.direccion;
    }

    public Boolean getEstado(){
        return this.estado;
    }

    //setters
    public void setId(Integer nuevoId){
        this.id = nuevoId;
    }

    public void setNombre(String nuevo){
        this.nombre = nuevo;
    }

    public void setTelefono(String nuevo){
        this.telefono = nuevo;
    }

    public void setDireccion(String nuevo){
        this.direccion = nuevo;
    }

    public void setEstado(Boolean nuevo){
        this.estado = nuevo;
    }
}
