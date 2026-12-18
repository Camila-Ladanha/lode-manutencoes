package br.com.lode.backend.service;

import br.com.lode.backend.entity.*;
import br.com.lode.backend.repository.EquipamentoRepository;
import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EquipamentoServiceTest {

    // Verifica se um equipamento pode mudar de status.
    @Test
    void deveAlterarStatus() {
        Equipamento e = new Equipamento();
        e.setStatus(StatusEquipamento.OPERACIONAL);

        // Simula o banco de dados.
        EquipamentoRepository banco = mock(EquipamentoRepository.class);
        when(banco.findById(1L)).thenReturn(Optional.of(e));
        when(banco.save(e)).thenReturn(e);

        // Faz a alteração.
        EquipamentoService service = new EquipamentoService(banco);
        service.alterarStatus(1L, StatusEquipamento.CRITICO);

        // Confere se o novo status foi salvo.
        assertEquals(StatusEquipamento.CRITICO, e.getStatus());
        verify(banco).save(e);
    }

    // Verifica se um equipamento sem nome é inválido.
    @Test
    void naoDeveAceitarNomeVazio() {
        Equipamento e = new Equipamento();
        e.setNome("");

        // Confere a regra do nome obrigatório.
        try (var fabrica = Validation.buildDefaultValidatorFactory()) {
            var validator = fabrica.getValidator();
            assertFalse(validator.validate(e).isEmpty());
        }
    }
}
