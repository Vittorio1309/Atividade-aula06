package com.saas.contatoapiserver.repository;

import com.saas.contatoapiserver.model.Contato;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ContatoRepository extends JpaRepository<Contato, Long> {

    // Query derivada 1 — busca parcial por nome, sem diferenciar maiúsculas
    List<Contato> findByNomeContainingIgnoreCase(String nome);

    // Query derivada 2 — busca exata por email
    Optional<Contato> findByEmail(String email);
}
