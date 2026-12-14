package com.escola.api.service;

import com.escola.api.exception.ResourceNotFoundException;
import com.escola.api.model.Classificacao;
import com.escola.api.model.Disciplina;
import com.escola.api.model.Estudante;
import com.escola.api.repository.ClassificacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClassificacaoService {

    private final ClassificacaoRepository repository;
    private final EstudanteService estudanteService;
    private final DisciplinaService disciplinaService;

    public List<Classificacao> listarTodas() {
        return repository.findAll();
    }

    public Classificacao buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Classificação não encontrada com ID: " + id));
    }

    public List<Classificacao> listarPorEstudante(Long estudanteId) {
        estudanteService.buscarPorId(estudanteId);
        return repository.findByEstudanteId(estudanteId);
    }

    public Classificacao criar(Classificacao classificacao) {
        Estudante estudante = estudanteService.buscarPorId(classificacao.getEstudante().getId());
        Disciplina disciplina = disciplinaService.buscarPorId(classificacao.getDisciplina().getId());
        classificacao.setEstudante(estudante);
        classificacao.setDisciplina(disciplina);
        classificacao.setId(null); // assim o POST cria sempre um registo novo
        return repository.save(classificacao);
    }

    public Classificacao atualizar(Long id, Classificacao dados) {
        Classificacao existente = buscarPorId(id);
        Estudante estudante = estudanteService.buscarPorId(dados.getEstudante().getId());
        Disciplina disciplina = disciplinaService.buscarPorId(dados.getDisciplina().getId());
        existente.setNota(dados.getNota());
        existente.setObservacao(dados.getObservacao());
        existente.setEstudante(estudante);
        existente.setDisciplina(disciplina);
        return repository.save(existente);
    }

    public void deletar(Long id) {
        Classificacao existente = buscarPorId(id);
        repository.delete(existente);
    }
}
