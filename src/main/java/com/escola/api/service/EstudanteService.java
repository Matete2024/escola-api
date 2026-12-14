package com.escola.api.service;

import com.escola.api.exception.ResourceNotFoundException;
import com.escola.api.model.Estudante;
import com.escola.api.repository.EstudanteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstudanteService {

    private final EstudanteRepository repository;

    public List<Estudante> listarTodos() {
        return repository.findAll();
    }

    public Estudante buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudante não encontrado com ID: " + id));
    }

    public Estudante criar(Estudante estudante) {
        estudante.setId(null); // assim o POST cria sempre um registo novo
        return repository.save(estudante);
    }

    public Estudante atualizar(Long id, Estudante dados) {
        Estudante existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setMatricula(dados.getMatricula());
        existente.setEmail(dados.getEmail());
        return repository.save(existente);
    }

    public void deletar(Long id) {
        Estudante existente = buscarPorId(id);
        repository.delete(existente);
    }
}
