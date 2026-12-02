// src/main/java/com/donlicor/planilla/dto/PlanillaRequestDTO.java
package com.donlicor.planilla.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class PlanillaRequestDTO {

    @NotNull(message = "El idUsuario es obligatorio")
    private Integer idUsuario;

    @NotBlank(message = "El periodo es obligatorio (YYYY-MM)")
    @Pattern(regexp = "\\d{4}-(0[1-9]|1[0-2])", message = "El periodo debe tener formato YYYY-MM")
    private String periodo;

    @NotBlank(message = "El cargo es obligatorio")
    @Size(max = 80, message = "El cargo no debe exceder 80 caracteres")
    private String cargo;

    @NotNull(message = "El sueldo base es obligatorio")
    @DecimalMin(value = "500.00", message = "El sueldo base mínimo es S/ 500.00")
    private BigDecimal sueldoBase;

    @DecimalMin(value = "0.00", message = "Las horas extra no pueden ser negativas")
    private BigDecimal horasExtra = BigDecimal.ZERO;

    @DecimalMin(value = "0.00", message = "La bonificación no puede ser negativa")
    private BigDecimal bonificacion = BigDecimal.ZERO;

    @Pattern(regexp = "ONP|AFP|NINGUNO", message = "Sistema de pensión inválido (ONP, AFP o NINGUNO)")
    private String sistemaPension = "ONP";

    @DecimalMin(value = "0.00", message = "Los descuentos no pueden ser negativos")
    private BigDecimal otrosDescuentos = BigDecimal.ZERO;

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }
    public String getPeriodo() { return periodo; }
    public void setPeriodo(String periodo) { this.periodo = periodo; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public BigDecimal getSueldoBase() { return sueldoBase; }
    public void setSueldoBase(BigDecimal sueldoBase) { this.sueldoBase = sueldoBase; }
    public BigDecimal getHorasExtra() { return horasExtra; }
    public void setHorasExtra(BigDecimal horasExtra) { this.horasExtra = horasExtra; }
    public BigDecimal getBonificacion() { return bonificacion; }
    public void setBonificacion(BigDecimal bonificacion) { this.bonificacion = bonificacion; }
    public String getSistemaPension() { return sistemaPension; }
    public void setSistemaPension(String sistemaPension) { this.sistemaPension = sistemaPension; }
    public BigDecimal getOtrosDescuentos() { return otrosDescuentos; }
    public void setOtrosDescuentos(BigDecimal otrosDescuentos) { this.otrosDescuentos = otrosDescuentos; }
}