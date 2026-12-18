package br.com.lode.backend.controller;

import br.com.lode.backend.entity.Equipamento;
import br.com.lode.backend.service.EquipamentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Controla as requisições relacionadas aos equipamentos.
@RestController
@RequestMapping("/api/equipamentos")
@CrossOrigin(origins = "http://localhost:5173")
public class EquipamentoController {

    private final EquipamentoService equipamentoService;

    // Recebe o Service para executar as operações dos equipamentos.
    public EquipamentoController(EquipamentoService equipamentoService) {
        this.equipamentoService = equipamentoService;
    }

    // Retorna a lista de equipamentos cadastrados.
    @GetMapping
    public List<Equipamento> listarTodos() {
        return equipamentoService.listarTodos();
    }

    // Busca um equipamento pelo ID.
    @GetMapping("/{id}")
    public Equipamento buscarPorId(@PathVariable Long id) {
        return equipamentoService.buscarPorId(id);
    }

    // Cadastra um novo equipamento.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipamento cadastrar(@Valid @RequestBody Equipamento equipamento) {
        return equipamentoService.cadastrar(equipamento);
    }

    // Atualiza os dados de um equipamento.
    @PutMapping("/{id}")
    public Equipamento atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Equipamento equipamento) {
        return equipamentoService.atualizar(id, equipamento);
    }

    // Exclui um equipamento pelo ID.
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        equipamentoService.excluir(id);
    }
}