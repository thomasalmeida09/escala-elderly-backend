package com.escalaelderly.api;

import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/cuidadores")
public class CuidadorController {

    private final CuidadorService service;

    // O Spring entrega o Service pronto (injeção de dependência pelo construtor).
    public CuidadorController(CuidadorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cuidador> listarCuidadores() {
        return service.listar();
    }
}