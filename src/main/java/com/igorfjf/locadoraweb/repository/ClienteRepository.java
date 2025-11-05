package com.igorfjf.locadoraweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.igorfjf.locadoraweb.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
