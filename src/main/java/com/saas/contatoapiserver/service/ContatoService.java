package com.saas.contatoapiserver.service;

import com.saas.contatoapiserver.model.Contato;
import com.saas.contatoapiserver.repository.ContatoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContatoService {

    private final ContatoRepository repository;

    public ContatoService(ContatoRepository repository) {
        this.repository = repository;
    }

    public List<Contato> listarTodos() {
        return repository.findAll();
    }

    public Contato buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Contato não encontrado com ID: " + id));
    }

    public Contato criar(Contato contato) {
        repository.findByEmail(contato.getEmail()).ifPresent(c -> {
            throw new RuntimeException(
                    "Já existe um contato com o email: " + contato.getEmail());
        });
        return repository.save(contato);
    }

    public Contato atualizar(Long id, Contato dadosNovos) {
        Contato existente = buscarPorId(id);
        existente.setNome(dadosNovos.getNome());
        existente.setEmail(dadosNovos.getEmail());
        existente.setTelefone(dadosNovos.getTelefone());
        return repository.save(existente);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }

    public List<Contato> pesquisarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}
