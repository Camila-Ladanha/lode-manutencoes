package br.com.lode.backend.service;

import br.com.lode.backend.entity.*;
import br.com.lode.backend.repository.EquipamentoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

// Cuida das operações dos equipamentos.
@Service
public class EquipamentoService {

    // Permite acessar o banco de dados.
    private final EquipamentoRepository banco;

    // Recebe a conexão com o Repository.
    public EquipamentoService(EquipamentoRepository banco) {
        this.banco = banco;
    }

    // Mostra todos os equipamentos cadastrados.
    public List<Equipamento> listarTodos() {
        return banco.findAll();
    }

    // Procura um equipamento pelo número do ID.
    public Equipamento buscarPorId(Long id) {
        return banco.findById(id).orElseThrow();
    }

    // Salva um equipamento no banco.
    public Equipamento cadastrar(Equipamento e) {
        return banco.save(e);
    }

    // Altera os dados de um equipamento.
    public Equipamento atualizar(Long id, Equipamento dados) {
        Equipamento e = buscarPorId(id);

        // Copia as informações novas.
        e.setNome(dados.getNome());
        e.setTipo(dados.getTipo());
        e.setDataInstalacao(dados.getDataInstalacao());
        e.setStatus(dados.getStatus());

        // Salva as alterações.
        return banco.save(e);
    }

    // Muda apenas o status do equipamento.
    public Equipamento alterarStatus(Long id, StatusEquipamento status) {
        Equipamento e = buscarPorId(id);
        e.setStatus(status);
        return banco.save(e);
    }

    // Exclui um equipamento pelo ID.
    public void excluir(Long id) {
        banco.delete(buscarPorId(id));
    }
}
