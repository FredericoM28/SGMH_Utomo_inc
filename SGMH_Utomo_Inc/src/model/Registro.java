/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author Pedro
 */
public class Registro {
    
    private int idRegistro;
    private Material material;
    private Produto produto;
    private TipoRegistro tipoRegistro;
    private int quantidade;
    private String motivo;
    private Fornecedores fornecedor;
    private Funcionario responsavel;
    private LocalDateTime dataHoraMovimentacao;
    private String numeroDocumento;
    private String observacoes;
    private String localDestino;
    private StatusMovimentacao status;

    public enum TipoRegistro {
        ENTRADA, SAIDA, TRANSFERENCIA, AJUSTE, DEVOLUCAO, PERDA, VENCIDO
    }

    public enum StatusMovimentacao {
        PENDENTE, CONCLUIDA, CANCELADA, EM_ANDAMENTO
    }

    // Construtor vazio
    public Registro() {
    }

    // Construtor completo
    public Registro(int idRegistro, Material material, Produto produto, 
                   TipoRegistro tipoRegistro, int quantidade, String motivo, 
                   Fornecedores fornecedor, Funcionario responsavel, 
                   LocalDateTime dataHoraMovimentacao, String numeroDocumento, 
                   String observacoes, String localDestino, StatusMovimentacao status) {
        this.idRegistro = idRegistro;
        this.material = material;
        this.produto = produto;
        this.tipoRegistro = tipoRegistro;
        this.quantidade = quantidade;
        this.motivo = motivo;
        this.fornecedor = fornecedor;
        this.responsavel = responsavel;
        this.dataHoraMovimentacao = dataHoraMovimentacao;
        this.numeroDocumento = numeroDocumento;
        this.observacoes = observacoes;
        this.localDestino = localDestino;
        this.status = status;
    }

    // Construtor simplificado (compatibilidade)
    public Registro(int idRegistro, Material material, TipoRegistro tipoRegistro, 
                   int quantidade, Fornecedores responsavel, LocalDate dataMovimentacao) {
        this.idRegistro = idRegistro;
        this.material = material;
        this.tipoRegistro = tipoRegistro;
        this.quantidade = quantidade;
        this.fornecedor = responsavel;
        this.dataHoraMovimentacao = dataMovimentacao != null ? 
            dataMovimentacao.atStartOfDay() : LocalDateTime.now();
        this.status = StatusMovimentacao.CONCLUIDA;
    }

    // Getters e Setters
    public int getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }

    public Material getMaterial() {
        return material;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }

    // MÉTODO QUE ESTAVA FALTANDO:
    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public TipoRegistro getTipoRegistro() {
        return tipoRegistro;
    }

    public void setTipoRegistro(TipoRegistro tipoRegistro) {
        this.tipoRegistro = tipoRegistro;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Fornecedores getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedores fornecedor) {
        this.fornecedor = fornecedor;
    }

    public Funcionario getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Funcionario responsavel) {
        this.responsavel = responsavel;
    }

    public LocalDateTime getDataHoraMovimentacao() {
        return dataHoraMovimentacao;
    }

    public void setDataHoraMovimentacao(LocalDateTime dataHoraMovimentacao) {
        this.dataHoraMovimentacao = dataHoraMovimentacao;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public String getLocalDestino() {
        return localDestino;
    }

    public void setLocalDestino(String localDestino) {
        this.localDestino = localDestino;
    }

    public StatusMovimentacao getStatus() {
        return status;
    }

    public void setStatus(StatusMovimentacao status) {
        this.status = status;
    }

    // Métodos de compatibilidade (para código antigo)
    public Material getSelecionarMaterial() {
        return material;
    }

    public void setSelecionarMaterial(Material selecionarMaterial) {
        this.material = selecionarMaterial;
    }

    public TipoRegistro getTipoResgi() {
        return tipoRegistro;
    }

    public void setTipoResgi(TipoRegistro tipoResgi) {
        this.tipoRegistro = tipoResgi;
    }

    public Fornecedores getResponsavelOld() {
        return fornecedor;
    }

    public void setResponsavelOld(Fornecedores responsavel) {
        this.fornecedor = responsavel;
    }

    public LocalDate getDataMovimentacao() {
        return dataHoraMovimentacao != null ? dataHoraMovimentacao.toLocalDate() : null;
    }

    public void setDataMovimentacao(LocalDate dataMovimentacao) {
        this.dataHoraMovimentacao = dataMovimentacao != null ? 
            dataMovimentacao.atStartOfDay() : LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Registro{" + "idRegistro=" + idRegistro + 
               ", tipoRegistro=" + tipoRegistro + 
               ", quantidade=" + quantidade + 
               ", material=" + (material != null ? material.getNomeMaterial() : "N/A") + 
               ", produto=" + (produto != null ? produto.getNome() : "N/A") +
               ", dataHora=" + dataHoraMovimentacao + '}';
    }
}