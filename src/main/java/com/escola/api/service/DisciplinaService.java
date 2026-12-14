package com.escola.api.service;

import com.escola.api.exception.ResourceNotFoundException;
import com.escola.api.model.Disciplina;
import com.escola.api.model.Professor;
import com.escola.api.repository.DisciplinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DisciplinaService {

    private final DisciplinaRepository repository;
    private final ProfessorService professorService;

    public List<Disciplina> listarTodas() {
        return repository.findAll();
    }

    public Disciplina buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Disciplina não encontrada com ID: " + id));
    }

    public Disciplina criar(Disciplina disciplina) {
        Professor professor = professorService.buscarPorId(disciplina.getProfessor().getId());
        disciplina.setProfessor(professor);
        disciplina.setId(null); // assim o POST cria sempre um registo novo
        return repository.save(disciplina);
    }

    public Disciplina atualizar(Long id, Disciplina dados) {
        Disciplina existente = buscarPorId(id);
        Professor professor = professorService.buscarPorId(dados.getProfessor().getId());
        existente.setNome(dados.getNome());
        existente.setCargaHoraria(dados.getCargaHoraria());
        existente.setProfessor(professor);
        return repository.save(existente);
    }

    public void deletar(Long id) {
        Disciplina existente = buscarPorId(id);
        repository.delete(existente);
    }
}
