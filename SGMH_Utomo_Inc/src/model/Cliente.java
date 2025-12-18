/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Pedro
 */
public class Cliente {
    private int idCliente;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String endereco;
    private TipoCliente tipo;

    public enum TipoCliente {
        PARTICULAR, CONVENIO, FUNCIONARIO, VISITANTE
    }

    // Construtor vazio
    public Cliente() {
    }

    // Construtor completo
    public Cliente(int idCliente, String nome, String cpf, String telefone, 
                  String email, String endereco, TipoCliente tipo) {
        this.idCliente = idCliente;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
        this.tipo = tipo;
    }

    // Construtor simplificado
    public Cliente(int idCliente, String nome, String cpf, String telefone) {
        this.idCliente = idCliente;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.tipo = TipoCliente.PARTICULAR;
    }

    // Getters e Setters
    public int getIdCliente() { 
        return idCliente; 
    }
    
    public void setIdCliente(int idCliente) { 
        this.idCliente = idCliente; 
    }
    
    public String getNome() { 
        return nome; 
    }
    
    public void setNome(String nome) { 
        this.nome = nome; 
    }
    
    public String getCpf() { 
        return cpf; 
    }
    
    public void setCpf(String cpf) { 
        this.cpf = cpf; 
    }
    
    public String getTelefone() { 
        return telefone; 
    }
    
    public void setTelefone(String telefone) { 
        this.telefone = telefone; 
    }
    
    public String getEmail() { 
        return email; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }
    
    public String getEndereco() { 
        return endereco; 
    }
    
    public void setEndereco(String endereco) { 
        this.endereco = endereco; 
    }
    
    public TipoCliente getTipo() { 
        return tipo; 
    }
    
    public void setTipo(TipoCliente tipo) { 
        this.tipo = tipo; 
    }

    @Override
    public String toString() {
        return "Cliente{" + "idCliente=" + idCliente + 
               ", nome=" + nome + 
               ", cpf=" + cpf + 
               ", tipo=" + tipo + '}';
    }
}