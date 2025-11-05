package com.igorfjf.locadoraweb.service;

import org.springframework.stereotype.Service;
import com.igorfjf.locadoraweb.repository.FilmeRepository;
import com.igorfjf.locadoraweb.model.Filme;
import java.util.List;

@Service
public class FilmeService {

    private final FilmeRepository repo;

    public FilmeService(FilmeRepository repo) {
        this.repo = repo;
    }

    public List<Filme> listar() { return repo.findAll(); }
    public Filme salvar(Filme f) { return repo.save(f); }
    public void excluir(Long id) { repo.deleteById(id); }
}
