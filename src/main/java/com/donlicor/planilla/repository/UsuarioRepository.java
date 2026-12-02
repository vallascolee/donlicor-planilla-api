package com.donlicor.planilla.repository;

import com.donlicor.planilla.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    List<Usuario> findByEstadoCuentaOrderByNombreAsc(String estadoCuenta);
}