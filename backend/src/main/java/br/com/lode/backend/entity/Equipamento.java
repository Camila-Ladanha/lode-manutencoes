package br.com.lode.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

// Aqui ficam os dados de cada equipamento.
@Entity
@Table(name = "equipamentos")
public class Equipamento {

    // O banco gera o ID automaticamente.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // O equipamento precisa ter um nome.
    @NotBlank
    private String nome;

    // Informações do equipamento.
    @Enumerated(EnumType.STRING)
    private TipoEquipamento tipo;

    private LocalDate dataInstalacao;

    @Enumerated(EnumType.STRING)
    private StatusEquipamento status;

    // Métodos para consultar e alterar os dados.
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public TipoEquipamento getTipo() { return tipo; }
    public LocalDate getDataInstalacao() { return dataInstalacao; }
    public StatusEquipamento getStatus() { return status; }

    public void setNome(String nome) { this.nome = nome; }
    public void setTipo(TipoEquipamento tipo) { this.tipo = tipo; }
    public void setDataInstalacao(LocalDate data) { this.dataInstalacao = data; }
    public void setStatus(StatusEquipamento status) { this.status = status; }
}
