// src/main/java/com/donlicor/planilla/dto/EmpleadoDTO.java
package com.donlicor.planilla.dto;

public class EmpleadoDTO {
    private Integer id;
    private String nombre;
    private String correo;
    private Integer idRol;

    public EmpleadoDTO() {}

    public EmpleadoDTO(Integer id, String nombre, String correo, Integer idRol) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.idRol = idRol;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
    public Integer getIdRol() { return idRol; }
    public void setIdRol(Integer idRol) { this.idRol = idRol; }
}