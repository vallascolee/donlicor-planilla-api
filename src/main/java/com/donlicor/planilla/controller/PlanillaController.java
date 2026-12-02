package com.donlicor.planilla.controller;

import com.donlicor.planilla.dto.EmpleadoDTO;
import com.donlicor.planilla.dto.PlanillaRequestDTO;
import com.donlicor.planilla.dto.PlanillaResponseDTO;
import com.donlicor.planilla.service.PlanillaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/planillas")
public class PlanillaController {

    private final PlanillaService planillaService;

    public PlanillaController(PlanillaService planillaService) {
        this.planillaService = planillaService;
    }

    @GetMapping
    public List<PlanillaResponseDTO> listar(@RequestParam(required = false) String periodo) {
        return planillaService.listarPlanillas(periodo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanillaResponseDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(planillaService.obtenerPorId(id));
    }

    @GetMapping("/empleados-activos")
    public List<EmpleadoDTO> listarEmpleadosActivos() {
        return planillaService.listarEmpleadosActivos();
    }

    @PostMapping
    public ResponseEntity<PlanillaResponseDTO> crear(@Valid @RequestBody PlanillaRequestDTO request) {
        PlanillaResponseDTO creada = planillaService.crearPlanilla(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(creada.getId())
                .toUri();
        return ResponseEntity.created(location).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlanillaResponseDTO> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody PlanillaRequestDTO request) {
        return ResponseEntity.ok(planillaService.actualizarPlanilla(id, request));
    }

    @PatchMapping("/{id}/pagar")
    public ResponseEntity<PlanillaResponseDTO> pagar(@PathVariable Integer id) {
        return ResponseEntity.ok(planillaService.marcarComoPagada(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        planillaService.eliminarPlanilla(id);
        return ResponseEntity.noContent().build();
    }
}