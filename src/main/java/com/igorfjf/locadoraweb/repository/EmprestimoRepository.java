package com.igorfjf.locadoraweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.igorfjf.locadoraweb.model.Emprestimo;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
}
