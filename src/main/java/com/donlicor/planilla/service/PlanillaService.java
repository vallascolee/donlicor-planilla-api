package com.donlicor.planilla.service;

import com.donlicor.planilla.dto.EmpleadoDTO;
import com.donlicor.planilla.dto.PlanillaRequestDTO;
import com.donlicor.planilla.dto.PlanillaResponseDTO;
import com.donlicor.planilla.entity.Planilla;
import com.donlicor.planilla.entity.Usuario;
import com.donlicor.planilla.exception.ConflictoNegocioException;
import com.donlicor.planilla.exception.RecursoNoEncontradoException;
import com.donlicor.planilla.repository.PlanillaRepository;
import com.donlicor.planilla.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlanillaService {

    private final PlanillaRepository planillaRepository;
    private final UsuarioRepository usuarioRepository;

    public PlanillaService(PlanillaRepository planillaRepository, UsuarioRepository usuarioRepository) {
        this.planillaRepository = planillaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<EmpleadoDTO> listarEmpleadosActivos() {
        return usuarioRepository.findByEstadoCuentaOrderByNombreAsc("Activo")
                .stream()
                .map(u -> new EmpleadoDTO(u.getId(), u.getNombre(), u.getCorreo(), u.getIdRol()))
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<PlanillaResponseDTO> listarPlanillas(String periodo) {
        List<Planilla> lista = (periodo != null && !periodo.isBlank())
                ? planillaRepository.findByPeriodoOrderByIdDesc(periodo.trim())
                : planillaRepository.findAllByOrderByPeriodoDescIdDesc();

        return lista.stream().map(this::toResponseDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PlanillaResponseDTO obtenerPorId(Integer id) {
        Planilla planilla = planillaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la planilla con ID " + id));
        return toResponseDTO(planilla);
    }

    @Transactional
    public PlanillaResponseDTO crearPlanilla(PlanillaRequestDTO dto) {
        Usuario empleado = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new RecursoNoEncontradoException("El empleado con ID " + dto.getIdUsuario() + " no existe"));

        if (!"Activo".equalsIgnoreCase(empleado.getEstadoCuenta())) {
            throw new ConflictoNegocioException("No se puede generar planilla para un usuario con estado " + empleado.getEstadoCuenta());
        }

        if (planillaRepository.existsByUsuarioIdAndPeriodo(empleado.getId(), dto.getPeriodo().trim())) {
            throw new ConflictoNegocioException("El empleado " + empleado.getNombre() + " ya tiene planilla registrada en el periodo " + dto.getPeriodo());
        }

        Planilla p = new Planilla();
        p.setUsuario(empleado);
        p.setPeriodo(dto.getPeriodo().trim());
        p.setCargo(dto.getCargo().trim());
        p.setEstado("PENDIENTE");
        p.setFechaGeneracion(LocalDate.now());

        aplicarCalculos(p, dto);

        return toResponseDTO(planillaRepository.save(p));
    }

    @Transactional
    public PlanillaResponseDTO actualizarPlanilla(Integer id, PlanillaRequestDTO dto) {
        Planilla p = planillaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la planilla con ID " + id));

        if ("PAGADA".equalsIgnoreCase(p.getEstado())) {
            throw new ConflictoNegocioException("No se puede modificar una planilla que ya fue pagada.");
        }

        Usuario empleado = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new RecursoNoEncontradoException("El empleado con ID " + dto.getIdUsuario() + " no existe"));

        if (planillaRepository.existsByUsuarioIdAndPeriodoAndIdNot(empleado.getId(), dto.getPeriodo().trim(), id)) {
            throw new ConflictoNegocioException("Ya existe otra planilla para " + empleado.getNombre() + " en el periodo " + dto.getPeriodo());
        }

        p.setUsuario(empleado);
        p.setPeriodo(dto.getPeriodo().trim());
        p.setCargo(dto.getCargo().trim());

        aplicarCalculos(p, dto);

        return toResponseDTO(planillaRepository.save(p));
    }

    @Transactional
    public PlanillaResponseDTO marcarComoPagada(Integer id) {
        Planilla p = planillaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la planilla con ID " + id));

        if ("PAGADA".equalsIgnoreCase(p.getEstado())) {
            throw new ConflictoNegocioException("La planilla #" + id + " ya se encuentra pagada.");
        }

        p.setEstado("PAGADA");
        p.setFechaPago(LocalDate.now());
        return toResponseDTO(planillaRepository.save(p));
    }

    @Transactional
    public void eliminarPlanilla(Integer id) {
        if (!planillaRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe la planilla con ID " + id);
        }
        planillaRepository.deleteById(id);
    }

    private void aplicarCalculos(Planilla p, PlanillaRequestDTO dto) {
        BigDecimal base = dto.getSueldoBase().setScale(2, RoundingMode.HALF_UP);
        BigDecimal horas = (dto.getHorasExtra() != null) ? dto.getHorasExtra().setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        BigDecimal bono = (dto.getBonificacion() != null) ? dto.getBonificacion().setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        BigDecimal otrosDesc = (dto.getOtrosDescuentos() != null) ? dto.getOtrosDescuentos().setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        String sistema = (dto.getSistemaPension() != null && !dto.getSistemaPension().isBlank())
                ? dto.getSistemaPension().trim().toUpperCase()
                : "ONP";

        BigDecimal valorHora = base.divide(new BigDecimal("240"), 6, RoundingMode.HALF_UP);
        BigDecimal pagoExtras = valorHora.multiply(new BigDecimal("1.25")).multiply(horas).setScale(2, RoundingMode.HALF_UP);

        BigDecimal totalIngresos = base.add(pagoExtras).add(bono);

        BigDecimal tasaPension = BigDecimal.ZERO;
        if ("ONP".equals(sistema)) {
            tasaPension = new BigDecimal("0.130");
        } else if ("AFP".equals(sistema)) {
            tasaPension = new BigDecimal("0.115");
        }

        BigDecimal descPension = totalIngresos.multiply(tasaPension).setScale(2, RoundingMode.HALF_UP);
        BigDecimal neto = totalIngresos.subtract(descPension).subtract(otrosDesc).setScale(2, RoundingMode.HALF_UP);

        if (neto.compareTo(BigDecimal.ZERO) < 0) {
            throw new ConflictoNegocioException("El sueldo neto no puede resultar negativo.");
        }

        p.setSueldoBase(base);
        p.setHorasExtra(horas);
        p.setPagoHorasExtra(pagoExtras);
        p.setBonificacion(bono);
        p.setSistemaPension(sistema);
        p.setDescuentoPension(descPension);
        p.setOtrosDescuentos(otrosDesc);
        p.setSueldoNeto(neto);
    }

    private PlanillaResponseDTO toResponseDTO(Planilla p) {
        PlanillaResponseDTO res = new PlanillaResponseDTO();
        res.setId(p.getId());
        res.setIdUsuario(p.getUsuario().getId());
        res.setNombreEmpleado(p.getUsuario().getNombre());
        res.setCorreoEmpleado(p.getUsuario().getCorreo());
        res.setPeriodo(p.getPeriodo());
        res.setCargo(p.getCargo());
        res.setSueldoBase(p.getSueldoBase());
        res.setHorasExtra(p.getHorasExtra());
        res.setPagoHorasExtra(p.getPagoHorasExtra());
        res.setBonificacion(p.getBonificacion());
        res.setSistemaPension(p.getSistemaPension());
        res.setDescuentoPension(p.getDescuentoPension());
        res.setOtrosDescuentos(p.getOtrosDescuentos());
        res.setSueldoNeto(p.getSueldoNeto());
        res.setEstado(p.getEstado());
        res.setFechaGeneracion(p.getFechaGeneracion() != null ? p.getFechaGeneracion().toString() : null);
        res.setFechaPago(p.getFechaPago() != null ? p.getFechaPago().toString() : null);
        return res;
    }
}