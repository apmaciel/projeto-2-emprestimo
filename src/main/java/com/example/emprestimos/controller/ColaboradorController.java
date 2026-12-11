package com.example.emprestimos.controller;

import com.example.emprestimos.model.Colaborador;
import com.example.emprestimos.model.Emprestimo; // NOVO
import com.example.emprestimos.service.ColaboradorService;
import com.example.emprestimos.service.EmprestimoService; // NOVO
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/colaboradores")
public class ColaboradorController {

    private final ColaboradorService colaboradorService;
    private final EmprestimoService emprestimoService; // NOVO

    public ColaboradorController(ColaboradorService colaboradorService,
                                 EmprestimoService emprestimoService) { // NOVO: segundo parâmetro
        this.colaboradorService = colaboradorService;
        this.emprestimoService = emprestimoService; // NOVO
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

    @GetMapping("/{id}/emprestimos") // NOVO: rota inteira
    public List<Emprestimo> listarEmprestimos(@PathVariable Long id) {
        return emprestimoService.listarDoColaborador(id);
    }
}