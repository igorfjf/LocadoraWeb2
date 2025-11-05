package com.igorfjf.locadoraweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.igorfjf.locadoraweb.model.Emprestimo;
import com.igorfjf.locadoraweb.service.EmprestimoService;
import com.igorfjf.locadoraweb.repository.FilmeRepository;
import com.igorfjf.locadoraweb.repository.ClienteRepository;

@Controller
@RequestMapping("/emprestimos")
public class EmprestimoController {

    private final EmprestimoService service;
    private final FilmeRepository filmeRepo;
    private final ClienteRepository clienteRepo;

    public EmprestimoController(EmprestimoService service, FilmeRepository filmeRepo, ClienteRepository clienteRepo) {
        this.service = service;
        this.filmeRepo = filmeRepo;
        this.clienteRepo = clienteRepo;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("emprestimos", service.listar());
        model.addAttribute("filmes", filmeRepo.findAll());
        model.addAttribute("clientes", clienteRepo.findAll());
        return "emprestimos";
    }

    @PostMapping("/salvar")
    public String salvar(Emprestimo e) {
        service.salvar(e);
        return "redirect:/emprestimos";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        service.excluir(id);
        return "redirect:/emprestimos";
    }
}
