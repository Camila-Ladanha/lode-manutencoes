package br.com.lode.backend.repository;

import br.com.lode.backend.entity.Equipamento;
import org.springframework.data.jpa.repository.JpaRepository;

// Interface responsável pelas operações com os equipamentos no banco de dados.
public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {

}