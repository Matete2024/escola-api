package com.escola.api.service;

import com.escola.api.exception.ResourceNotFoundException;
import com.escola.api.model.Professor;
import com.escola.api.repository.ProfessorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository repository;

    public List<Professor> listarTodos() {
        return repository.findAll();
    }

    public Professor buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Professor não encontrado com ID: " + id));
    }

    public Professor criar(Professor professor) {
        professor.setId(null); // assim o POST cria sempre um registo novo
        return repository.save(professor);
    }

    public Professor atualizar(Long id, Professor dados) {
        Professor existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setEmail(dados.getEmail());
        existente.setEspecialidade(dados.getEspecialidade());
        return repository.save(existente);
    }

    public void deletar(Long id) {
        Professor existente = buscarPorId(id);
        repository.delete(existente);
    }
}
