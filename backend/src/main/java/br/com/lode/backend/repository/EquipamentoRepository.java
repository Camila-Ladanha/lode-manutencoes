package br.com.lode.backend.repository;

import br.com.lode.backend.entity.Equipamento;
import org.springframework.data.jpa.repository.JpaRepository;

// Parte que cuida dos equipamentos no banco.
// Não precisa criar os métodos porque o JpaRepository já tem.
public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {
}
