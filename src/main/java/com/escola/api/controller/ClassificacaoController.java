package com.escola.api.controller;

import com.escola.api.model.Classificacao;
import com.escola.api.service.ClassificacaoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classificacoes")
@RequiredArgsConstructor
public class ClassificacaoController {

    private final ClassificacaoService service;

    @GetMapping
    public ResponseEntity<List<Classificacao>> listarTodas() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Classificacao> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/estudante/{estudanteId}")
    public ResponseEntity<List<Classificacao>> listarPorEstudante(@PathVariable Long estudanteId) {
        return ResponseEntity.ok(service.listarPorEstudante(estudanteId));
    }

    @PostMapping
    public ResponseEntity<Classificacao> criar(@Valid @RequestBody Classificacao classificacao) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(classificacao));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Classificacao> atualizar(@PathVariable Long id, @Valid @RequestBody Classificacao classificacao) {
        return ResponseEntity.ok(service.atualizar(id, classificacao));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
