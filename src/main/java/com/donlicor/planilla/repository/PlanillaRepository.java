package com.donlicor.planilla.repository;

import com.donlicor.planilla.entity.Planilla;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PlanillaRepository extends JpaRepository<Planilla, Integer> {
    List<Planilla> findAllByOrderByPeriodoDescIdDesc();
    List<Planilla> findByPeriodoOrderByIdDesc(String periodo);
    boolean existsByUsuarioIdAndPeriodo(Integer idUsuario, String periodo);
    boolean existsByUsuarioIdAndPeriodoAndIdNot(Integer idUsuario, String periodo, Integer id);
}