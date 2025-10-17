package com.exemplo.sistemadoacao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampanhaRepository extends JpaRepository<Campanha, Long> {
    // Podemos adicionar métodos customizados, ex: campanhas ativas
}
