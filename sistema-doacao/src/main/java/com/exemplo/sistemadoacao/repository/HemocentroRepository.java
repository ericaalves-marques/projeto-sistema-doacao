package com.exemplo.sistemadoacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HemocentroRepository extends JpaRepository<Hemocentro, Long> {
    // Métodos customizados podem ser adicionados se necessário
}
