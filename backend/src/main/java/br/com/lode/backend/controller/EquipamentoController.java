package br.com.lode.backend.controller;

import br.com.lode.backend.entity.Equipamento;
import br.com.lode.backend.service.EquipamentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Aqui ficam as funções de cadastro, consulta, edição e exclusão.
@RestController
@RequestMapping("/api/equipamentos")
@CrossOrigin(origins = "http://localhost:5173")
public class EquipamentoController {

    // Usa o Service para trabalhar com os equipamentos.
    private final EquipamentoService service;

    public EquipamentoController(EquipamentoService service) {
        this.service = service;
    }

    // Mostra todos os equipamentos cadastrados.
    @GetMapping
    public List<Equipamento> listar() {
        return service.listarTodos();
    }

    // Procura um equipamento usando o ID dele.
    @GetMapping("/{id}")
    public Equipamento buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // Salva um novo equipamento, desde que os dados sejam válidos.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipamento cadastrar(@Valid @RequestBody Equipamento equipamento) {
        return service.cadastrar(equipamento);
    }

    // Permite modificar os dados de um equipamento existente.
    @PutMapping("/{id}")
    public Equipamento atualizar(@PathVariable Long id,
                                 @Valid @RequestBody Equipamento equipamento) {
        return service.atualizar(id, equipamento);
    }

    // Remove um equipamento pelo ID.
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
