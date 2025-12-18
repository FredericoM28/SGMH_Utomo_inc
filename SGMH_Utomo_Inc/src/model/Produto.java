/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;

/**
 *
 * @author Pedro
 */
public class Produto {
    
    
   private int idProduto;
    private String nome;
    private String descricao;
    private String categoria; // Ex: Medicamento, Equipamento, Consumo
    private double preco;
    private int quantidadeEstoque;
    private LocalDate dataValidade;
    private boolean precisaReceita;
    private String codigoBarras;
    private String unidadeMedida;

    public Produto(int idProduto, String nome, String descricao, String categoria, 
                   double preco, int quantidadeEstoque, LocalDate dataValidade, 
                   boolean precisaReceita, String codigoBarras) {
        this.idProduto = idProduto;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
        this.dataValidade = dataValidade;
        this.precisaReceita = precisaReceita;
        this.codigoBarras = codigoBarras;
    }

    // Getters e Setters


    // Getter para unidadeMedida
public String getUnidadeMedida() {
    return unidadeMedida;
}

// Setter para unidadeMedida
public void setUnidadeMedida(String unidadeMedida) {
    this.unidadeMedida = unidadeMedida;
}
    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
    }

    public boolean isPrecisaReceita() {
        return precisaReceita;
    }

    public void setPrecisaReceita(boolean precisaReceita) {
        this.precisaReceita = precisaReceita;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    } 
}
