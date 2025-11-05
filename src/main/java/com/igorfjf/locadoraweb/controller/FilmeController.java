package com.igorfjf.locadoraweb.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.igorfjf.locadoraweb.model.Filme;
import com.igorfjf.locadoraweb.service.FilmeService;

@Controller
@RequestMapping("/filmes")
public class FilmeController {

    private final FilmeService service;

    public FilmeController(FilmeService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("filmes", service.listar());
        return "filmes";
    }

    @PostMapping("/salvar")
    public String salvar(Filme filme) {
        service.salvar(filme);
        return "redirect:/filmes";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        service.excluir(id);
        return "redirect:/filmes";
    }
}
