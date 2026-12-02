// src/main/java/com/donlicor/planilla/entity/Planilla.java
package com.donlicor.planilla.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "planillas")
public class Planilla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @Column(nullable = false, length = 7)
    private String periodo;

    @Column(nullable = false, length = 80)
    private String cargo;

    @Column(name = "sueldo_base", nullable = false, precision = 10, scale = 2)
    private BigDecimal sueldoBase;

    @Column(name = "horas_extra", nullable = false, precision = 6, scale = 2)
    private BigDecimal horasExtra;

    @Column(name = "pago_horas_extra", nullable = false, precision = 10, scale = 2)
    private BigDecimal pagoHorasExtra;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal bonificacion;

    @Column(name = "sistema_pension", nullable = false, length = 15)
    private String sistemaPension;

    @Column(name = "descuento_pension", nullable = false, precision = 10, scale = 2)
    private BigDecimal descuentoPension;

    @Column(name = "otros_descuentos", nullable = false, precision = 10, scale = 2)
    private BigDecimal otrosDescuentos;

    @Column(name = "sueldo_neto", nullable = false, precision = 10, scale = 2)
    private BigDecimal sueldoNeto;

    @Column(nullable = false, length = 15)
    private String estado;

    @Column(name = "fecha_generacion", nullable = false)
    private LocalDate fechaGeneracion;

    @Column(name = "fecha_pago")
    private LocalDate fechaPago;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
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
    public LocalDate getFechaGeneracion() { return fechaGeneracion; }
    public void setFechaGeneracion(LocalDate fechaGeneracion) { this.fechaGeneracion = fechaGeneracion; }
    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate fechaPago) { this.fechaPago = fechaPago; }
}