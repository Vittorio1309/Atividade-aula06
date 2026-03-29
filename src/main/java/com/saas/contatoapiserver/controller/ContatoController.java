package com.saas.contatoapiserver.controller;

import com.saas.contatoapiserver.model.Contato;
import com.saas.contatoapiserver.service.ContatoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contatos")
@Tag(name = "Contatos", description = "Endpoints para gerenciamento de contatos")
public class ContatoController {

    private final ContatoService service;

    public ContatoController(ContatoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar todos os contatos")
    public List<Contato> listarTodos() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar contato por ID")
    public ResponseEntity<Contato> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/pesquisa")
    @Operation(summary = "Pesquisar contatos por nome")
    public List<Contato> pesquisarPorNome(@RequestParam String nome) {
        return service.pesquisarPorNome(nome);
    }

    @PostMapping
    @Operation(summary = "Criar novo contato")
    public ResponseEntity<Contato> criar(@Valid @RequestBody Contato contato) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(contato));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar contato existente")
    public ResponseEntity<Contato> atualizar(@PathVariable Long id,
                                              @Valid @RequestBody Contato contato) {
        return ResponseEntity.ok(service.atualizar(id, contato));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar contato por ID")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
