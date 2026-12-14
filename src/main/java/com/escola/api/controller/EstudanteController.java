package com.escola.api.controller;

import com.escola.api.model.Estudante;
import com.escola.api.service.EstudanteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudantes")
@RequiredArgsConstructor
public class EstudanteController {

    private final EstudanteService service;

    @GetMapping
    public ResponseEntity<List<Estudante>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Estudante> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Estudante> criar(@Valid @RequestBody Estudante estudante) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(estudante));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Estudante> atualizar(@PathVariable Long id, @Valid @RequestBody Estudante estudante) {
        return ResponseEntity.ok(service.atualizar(id, estudante));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
