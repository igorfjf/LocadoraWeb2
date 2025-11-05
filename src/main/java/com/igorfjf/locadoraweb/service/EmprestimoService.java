package com.igorfjf.locadoraweb.service;

import org.springframework.stereotype.Service;
import com.igorfjf.locadoraweb.repository.EmprestimoRepository;
import com.igorfjf.locadoraweb.model.Emprestimo;
import java.util.List;

@Service
public class EmprestimoService {

    private final EmprestimoRepository repo;

    public EmprestimoService(EmprestimoRepository repo) { this.repo = repo; }

    public List<Emprestimo> listar() { return repo.findAll(); }
    public Emprestimo salvar(Emprestimo e) { return repo.save(e); }
    public void excluir(Long id) { repo.deleteById(id); }
}
