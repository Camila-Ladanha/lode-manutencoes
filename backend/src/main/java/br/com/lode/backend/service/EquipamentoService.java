package br.com.lode.backend.service;

import br.com.lode.backend.entity.Equipamento;
import br.com.lode.backend.entity.StatusEquipamento;
import br.com.lode.backend.repository.EquipamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Classe responsável pelas regras de negócio dos equipamentos.
@Service
public class EquipamentoService {

    private final EquipamentoRepository equipamentoRepository;

    // Recebe o Repository para acessar os dados dos equipamentos.
    public EquipamentoService(EquipamentoRepository equipamentoRepository) {
        this.equipamentoRepository = equipamentoRepository;
    }

    // Retorna todos os equipamentos cadastrados.
    public List<Equipamento> listarTodos() {
        return equipamentoRepository.findAll();
    }

    // Busca um equipamento pelo seu ID.
    public Equipamento buscarPorId(Long id) {
        return equipamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Equipamento não encontrado."));
    }

    // Cadastra um novo equipamento.
    public Equipamento cadastrar(Equipamento equipamento) {
        return equipamentoRepository.save(equipamento);
    }

    // Atualiza os dados de um equipamento existente.
    public Equipamento atualizar(Long id, Equipamento dadosAtualizados) {
        Equipamento equipamento = buscarPorId(id);

        equipamento.setNome(dadosAtualizados.getNome());
        equipamento.setTipo(dadosAtualizados.getTipo());
        equipamento.setDataInstalacao(dadosAtualizados.getDataInstalacao());
        equipamento.setStatus(dadosAtualizados.getStatus());

        return equipamentoRepository.save(equipamento);
    }

    // Altera o status de um equipamento cadastrado.
    public Equipamento alterarStatus(Long id, StatusEquipamento novoStatus) {
        Equipamento equipamento = buscarPorId(id);

        equipamento.setStatus(novoStatus);

        return equipamentoRepository.save(equipamento);
    }

    // Exclui um equipamento pelo seu ID.
    public void excluir(Long id) {
        Equipamento equipamento = buscarPorId(id);
        equipamentoRepository.delete(equipamento);
    }
}
