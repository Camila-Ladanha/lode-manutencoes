
package br.com.lode.backend.service;

import br.com.lode.backend.entity.Equipamento;
import br.com.lode.backend.entity.StatusEquipamento;
import br.com.lode.backend.entity.TipoEquipamento;
import br.com.lode.backend.repository.EquipamentoRepository;

import jakarta.validation.Validation;
import jakarta.validation.Validator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipamentoServiceTest {

    @Mock
    private EquipamentoRepository equipamentoRepository;

    @InjectMocks
    private EquipamentoService equipamentoService;

    @Test
    void deveAlterarStatusDoEquipamento() {

        Equipamento equipamento = new Equipamento(
                "Bomba Principal",
                TipoEquipamento.BOMBA,
                LocalDate.now(),
                StatusEquipamento.OPERACIONAL
        );

        when(equipamentoRepository.findById(1L))
                .thenReturn(Optional.of(equipamento));

        when(equipamentoRepository.save(any(Equipamento.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Equipamento resultado = equipamentoService.alterarStatus(
                1L,
                StatusEquipamento.CRITICO
        );

        assertEquals(StatusEquipamento.CRITICO, resultado.getStatus());

        verify(equipamentoRepository).save(equipamento);
    }

    @Test
    void naoDeveCadastrarEquipamentoSemNome() {

        Equipamento equipamento = new Equipamento(
                "",
                TipoEquipamento.BOMBA,
                LocalDate.now(),
                StatusEquipamento.OPERACIONAL
        );

        Validator validator = Validation
                .buildDefaultValidatorFactory()
                .getValidator();

        assertFalse(validator.validate(equipamento).isEmpty());
    }
}
