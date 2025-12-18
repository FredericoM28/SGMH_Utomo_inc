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
public class Material {
    
    
    
    

    private int codigo;
    private String nomeMaterial;
    private String descricao;
    private String TipoMaterial;
    private int quantiidade;

    private String localArmazenamento;
    private LocalDate datavalidade;

    private String numMaterial;

    private String unidadeMedida;
    private double precoUnitario;
    private String categoria;

    public Material(int codigo, String nomeMaterial, String descricao, String tipoMaterial, int quantiidade,
            LocalDate datavalidade, String numMaterial) {
        this.codigo = codigo;
        this.nomeMaterial = nomeMaterial;
        this.descricao = descricao;
        TipoMaterial = tipoMaterial;
        this.quantiidade = quantiidade;
        this.datavalidade = datavalidade;
        this.numMaterial = numMaterial;
    }

    public Material(int i, String nomeMaterial2, String descricao2, String tipoMaterial2, int quantidade,
            LocalDate dataValidade2, String numMaterial2, String categoria2, String unidadeMedida2, double d,
            String localArmazenamento2) {
        //TODO Auto-generated constructor stub
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNomeMaterial() {
        return nomeMaterial;
    }

    public void setNomeMaterial(String nomeMaterial) {
        this.nomeMaterial = nomeMaterial;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTipoMaterial() {
        return TipoMaterial;
    }

    public void setTipoMaterial(String tipoMaterial) {
        TipoMaterial = tipoMaterial;
    }

    public int getQuantiidade() {
        return quantiidade;
    }

    public void setQuantiidade(int quantiidade) {
        this.quantiidade = quantiidade;
    }

    public LocalDate getDatavalidade() {
        return datavalidade;
    }

    public void setDatavalidade(LocalDate datavalidade) {
        this.datavalidade = datavalidade;
    }

    public String getNumMaterial() {
        return numMaterial;
    }

    public void setNumMaterial(String numMaterial) {
        this.numMaterial = numMaterial;
    }


    // Na classe Material, adicione estes métodos:

// Getter para localArmazenamento
public String getLocalArmazenamento() {
   // String localArmazenamento;
    return localArmazenamento;
}

// Setter para localArmazenamento
public void setLocalArmazenamento(String localArmazenamento) {
    this.localArmazenamento = localArmazenamento;
}

// Getter para unidadeMedida
public String getUnidadeMedida() {
    return unidadeMedida;
}

// Setter para unidadeMedida
public void setUnidadeMedida(String unidadeMedida) {
    this.unidadeMedida = unidadeMedida;
}

// Getter para precoUnitario
public double getPrecoUnitario() {
    return precoUnitario;
}

// Setter para precoUnitario
public void setPrecoUnitario(double precoUnitario) {
    this.precoUnitario = precoUnitario;
}

// Getter para categoria
public String getCategoria() {
    return categoria;
}

// Setter para categoria
public void setCategoria(String categoria) {
    this.categoria = categoria;
}

//implementar registrar venda, listas vendas etc,, em interface e metodos
}
