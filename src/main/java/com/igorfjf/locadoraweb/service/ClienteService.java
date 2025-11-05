package com.igorfjf.locadoraweb.service;

import org.springframework.stereotype.Service;
import com.igorfjf.locadoraweb.repository.ClienteRepository;
import com.igorfjf.locadoraweb.model.Cliente;
import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) { this.repo = repo; }

    public List<Cliente> listar() { return repo.findAll(); }
    public Cliente salvar(Cliente c) { return repo.save(c); }
    public void excluir(Long id) { repo.deleteById(id); }
}
