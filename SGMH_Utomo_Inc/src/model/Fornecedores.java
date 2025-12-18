/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Pedro
 */
public class Fornecedores {
    
    private int idFornecedor;
    private String nomeFornecedor;
    private String razaoSocial;
    private String cnpj;
    private String inscricaoEstadual;
    private TipoFornecedor tipoFornecedor;
    private Status status;
    private String email;
    private String telefone;
    private String celular;
    private String endereco;
    private String cidade;
    private String estado;
    private String cep;
    private String responsavel;
    private String observacoes;
    private Material materialPrincipal;
    private String categoriaFornecedor;

    // ENUMS CORRETOS - ADICIONE ESTES
    public enum TipoFornecedor {
        PRINCIPAL, SECUNDARIO, EMERGENCIA, EXCLUSIVO
    }

    public enum Status {
        ATIVO, INATIVO, SUSPENSO, BLOQUEADO
    }

    // REMOVA ESTE ENUM QUE NÃO É USADO
    // public enum Tipo {}

    // Construtor vazio
    public Fornecedores() {
    }

    // Construtor completo
    public Fornecedores(int idFornecedor, String nomeFornecedor, String razaoSocial, 
                       String cnpj, String inscricaoEstadual, TipoFornecedor tipoFornecedor, 
                       Status status, String email, String telefone, String celular, 
                       String endereco, String cidade, String estado, String cep, 
                       String responsavel, String observacoes, Material materialPrincipal, 
                       String categoriaFornecedor) {
        this.idFornecedor = idFornecedor;
        this.nomeFornecedor = nomeFornecedor;
        this.razaoSocial = razaoSocial;
        this.cnpj = cnpj;
        this.inscricaoEstadual = inscricaoEstadual;
        this.tipoFornecedor = tipoFornecedor;
        this.status = status;
        this.email = email;
        this.telefone = telefone;
        this.celular = celular;
        this.endereco = endereco;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.responsavel = responsavel;
        this.observacoes = observacoes;
        this.materialPrincipal = materialPrincipal;
        this.categoriaFornecedor = categoriaFornecedor;
    }

    // Construtor simplificado (mantendo compatibilidade)
    public Fornecedores(int idFornecedor, String nomeFornecedor, TipoFornecedor tipoFornecedor,
            Status status, String contacto, Material produto) {
        this.idFornecedor = idFornecedor;
        this.nomeFornecedor = nomeFornecedor;
        this.tipoFornecedor = tipoFornecedor;
        this.status = status;
        this.telefone = contacto;
        this.materialPrincipal = produto;
    }

    // Getters e Setters
    public int getIdFornecedor() {
        return idFornecedor;
    }

    public void setIdFornecedor(int idFornecedor) {
        this.idFornecedor = idFornecedor;
    }

    public String getNomeFornecedor() {
        return nomeFornecedor;
    }

    public void setNomeFornecedor(String nomeFornecedor) {
        this.nomeFornecedor = nomeFornecedor;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getInscricaoEstadual() {
        return inscricaoEstadual;
    }

    public void setInscricaoEstadual(String inscricaoEstadual) {
        this.inscricaoEstadual = inscricaoEstadual;
    }

    public TipoFornecedor getTipoFornecedor() {
        return tipoFornecedor;
    }

    public void setTipoFornecedor(TipoFornecedor tipoFornecedor) {
        this.tipoFornecedor = tipoFornecedor;
    }

    // Método de compatibilidade (para código antigo)
    public TipoFornecedor getTipoForn() {
        return tipoFornecedor;
    }

    public void setTipoForn(TipoFornecedor tipoFornecedor) {
        this.tipoFornecedor = tipoFornecedor;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    // Método de compatibilidade (para código antigo)
    public Status getStatusForn() {
        return status;
    }

    public void setStatusForn(Status status) {
        this.status = status;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    // Método de compatibilidade (para código antigo)
    public String getContacto() {
        return telefone;
    }

    public void setContacto(String contacto) {
        this.telefone = contacto;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Material getMaterialPrincipal() {
        return materialPrincipal;
    }

    public void setMaterialPrincipal(Material materialPrincipal) {
        this.materialPrincipal = materialPrincipal;
    }

    // Método de compatibilidade (para código antigo)
    public Material getProduto() {
        return materialPrincipal;
    }

    public void setProduto(Material produto) {
        this.materialPrincipal = produto;
    }

    public String getCategoriaFornecedor() {
        return categoriaFornecedor;
    }

    public void setCategoriaFornecedor(String categoriaFornecedor) {
        this.categoriaFornecedor = categoriaFornecedor;
    }

    @Override
    public String toString() {
        return "Fornecedores{" + "idFornecedor=" + idFornecedor + 
               ", nomeFornecedor=" + nomeFornecedor + 
               ", status=" + status + 
               ", tipoFornecedor=" + tipoFornecedor + '}';
    }
}