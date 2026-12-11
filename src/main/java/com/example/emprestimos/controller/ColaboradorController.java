package com.example.emprestimos.controller;

import com.example.emprestimos.model.Colaborador;
import com.example.emprestimos.service.ColaboradorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/colaboradores")
    public class ColaboradorController {

        private final ColaboradorService colaboradorService;

        public ColaboradorController(ColaboradorService colaboradorService) {
            this.colaboradorService = colaboradorService;
        }

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        public Colaborador cadastrar(@RequestBody Colaborador colaborador) {
            return colaboradorService.cadastrar(colaborador);
        }

        @GetMapping
        public List<Colaborador> listar() {
            return colaboradorService.listar();
        }

        @GetMapping("/{id}")
        public Colaborador buscar(@PathVariable Long id) {
            return colaboradorService.buscar(id);
        }
}
