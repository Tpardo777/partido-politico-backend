package com.partido.entrypoint.web.controller;


import com.partido.entrypoint.web.dto.PartidoPoliticoWebDto;
import com.partido.entrypoint.web.mappers.PartidoPoliticoWebMapper;
import com.partido.core.port.in.PartidoPoliticoUseCase;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PartidoPoliticoWebController {

    private final PartidoPoliticoUseCase service;

    public PartidoPoliticoWebController(PartidoPoliticoUseCase service) {
        this.service = service;
    }

    // Redirección desde la raíz
    @GetMapping("/")
    public String root() {
        return "redirect:/partidos";
    }

    @GetMapping("/partidos")
    public String listar(Model model) {
        model.addAttribute("lista",
                service.listarTodos().stream().map(PartidoPoliticoWebMapper::toDto).toList()
        );
        return "partidos/lista";
    }

    @GetMapping("/partidos/crear")
    public String crear(Model model) {
        model.addAttribute("partido", new PartidoPoliticoWebDto());
        return "partidos/crear";
    }

    @PostMapping("/partidos")
    public String guardar(@ModelAttribute PartidoPoliticoWebDto dto) {
        service.crear(PartidoPoliticoWebMapper.toDomain(dto));
        return "redirect:/partidos";
    }
}