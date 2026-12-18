
package br.com.lode.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

// Classe responsável por representar os equipamentos cadastrados.
@Entity
@Table(name = "equipamentos")
public class Equipamento {

    // Identificação do equipamento. O ID é gerado automaticamente.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // O nome é obrigatório para realizar o cadastro.
    @NotBlank(message = "Informe o nome do equipamento.")
    private String nome;

    // Categoria do equipamento cadastrado.
    @Enumerated(EnumType.STRING)
    private TipoEquipamento tipo;

    // Data em que o equipamento foi instalado.
    private LocalDate dataInstalacao;

    // Status atual para acompanhar as condições do equipamento.
    @Enumerated(EnumType.STRING)
    private StatusEquipamento status;

    // Construtor para criar um equipamento com seus dados iniciais.
    public Equipamento(String nome, TipoEquipamento tipo,
                       LocalDate dataInstalacao, StatusEquipamento status) {
        this.nome = nome;
        this.tipo = tipo;
        this.dataInstalacao = dataInstalacao;
        this.status = status;
    }

    // Construtor vazio utilizado pelo JPA.
    public Equipamento() {
    }
    // Métodos para consultar os dados do equipamento.

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public TipoEquipamento getTipo() {
        return tipo;
    }

    public LocalDate getDataInstalacao() {
        return dataInstalacao;
    }

    public StatusEquipamento getStatus() {
        return status;
    }

    // Métodos para atualizar os dados do equipamento.

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTipo(TipoEquipamento tipo) {
        this.tipo = tipo;
    }

    public void setDataInstalacao(LocalDate dataInstalacao) {
        this.dataInstalacao = dataInstalacao;
    }

    public void setStatus(StatusEquipamento status) {
        this.status = status;
    }
}
