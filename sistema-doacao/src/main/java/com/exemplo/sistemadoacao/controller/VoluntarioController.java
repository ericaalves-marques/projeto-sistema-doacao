package com.exemplo.sistemadoacao.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exemplo.sistemadoacao.model.Voluntario;
import com.exemplo.sistemadoacao.repository.VoluntarioRepository;

@RestController
public class VoluntarioController {

    @Autowired
    private VoluntarioRepository voluntarioRepository;

    @GetMapping("/voluntarios")
    public List<Voluntario> listarVoluntarios() {
        return voluntarioRepository.findAll();
    }
}
