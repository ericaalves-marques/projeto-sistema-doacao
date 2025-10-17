package com.exemplo.sistemadoacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.exemplo.sistemadoacao.model.Voluntario;

public interface VoluntarioRepository extends JpaRepository<Voluntario, Long> {
}
