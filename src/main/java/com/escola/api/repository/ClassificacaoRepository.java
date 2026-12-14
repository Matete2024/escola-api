package com.escola.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.escola.api.model.Classificacao;

@Repository
public interface ClassificacaoRepository extends JpaRepository<Classificacao, Long> {

    List<Classificacao> findByEstudanteId(Long estudanteId);

    List<Classificacao> findByDisciplinaId(Long disciplinaId);
}
