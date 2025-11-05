package com.igorfjf.locadoraweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.igorfjf.locadoraweb.model.Filme;

public interface FilmeRepository extends JpaRepository<Filme, Long> {
}
