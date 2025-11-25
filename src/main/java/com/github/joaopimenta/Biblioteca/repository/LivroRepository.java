package com.github.joaopimenta.Biblioteca.repository;

import com.github.joaopimenta.Biblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface LivroRepository extends JpaRepository<Livro, UUID> {
}
