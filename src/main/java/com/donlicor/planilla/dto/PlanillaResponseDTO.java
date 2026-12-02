// src/main/java/com/donlicor/planilla/dto/PlanillaResponseDTO.java
package com.donlicor.planilla.dto;

import java.math.BigDecimal;

public class PlanillaResponseDTO {
    private Integer id;
    private Integer idUsuario;
    private String nombreEmpleado;
    private String correoEmpleado;
    private String periodo;
    private String cargo;
    private BigDecimal sueldoBase;
    private BigDecimal horasExtra;
    private BigDecimal pagoHorasExtra;
    private BigDecimal bonificacion;
    private String sistemaPension;
    private BigDecimal descuentoPension;
    private BigDecimal otrosDescuentos;
    private BigDecimal sueldoNeto;
    private String estado;
    private String fechaGeneracion;
    private String fechaPago;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }
    public String getNombreEmpleado() { return nombreEmpleado; }
    public void setNombreEmpleado(String nombreEmpleado) { this.nombreEmpleado = nombreEmpleado; }
    public String getCorreoEmpleado() { return correoEmpleado; }
    public void setCorreoEmpleado(String correoEmpleado) { this.correoEmpleado = correoEmpleado; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public BigDecimal getSueldoBase() { return sueldoBase; }
    public void setSueldoBase(BigDecimal sueldoBase) { this.sueldoBase = sueldoBase; }
    public BigDecimal getHorasExtra() { return horasExtra; }
    public void setHorasExtra(BigDecimal horasExtra) { this.horasExtra = horasExtra; }
    public BigDecimal getPagoHorasExtra() { return pagoHorasExtra; }
    public void setPagoHorasExtra(BigDecimal pagoHorasExtra) { this.pagoHorasExtra = pagoHorasExtra; }
    public BigDecimal getBonificacion() { return bonificacion; }
    public void setBonificacion(BigDecimal bonificacion) { this.bonificacion = bonificacion; }
    public String getSistemaPension() { return sistemaPension; }
    public void setSistemaPension(String sistemaPension) { this.sistemaPension = sistemaPension; }
    public BigDecimal getDescuentoPension() { return descuentoPension; }
    public void setDescuentoPension(BigDecimal descuentoPension) { this.descuentoPension = descuentoPension; }
    public BigDecimal getOtrosDescuentos() { return otrosDescuentos; }
    public void setOtrosDescuentos(BigDecimal otrosDescuentos) { this.otrosDescuentos = otrosDescuentos; }
    public BigDecimal getSueldoNeto() { return sueldoNeto; }
    public void setSueldoNeto(BigDecimal sueldoNeto) { this.sueldoNeto = sueldoNeto; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(String fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }
    public String getFechaPago() { return fechaPago; }
    public void setFechaPago(String fechaPago) { this.fechaPago = fechaPago; }
}