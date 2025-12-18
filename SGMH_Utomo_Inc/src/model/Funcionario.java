/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Pedro
 */
public class Funcionario {
    private int idFuncionario;
    private String nome;
    private String matricula;
    private String cargo;
    private String departamento;

    // Construtor vazio
    public Funcionario() {
    }

    // Construtor completo
    public Funcionario(int idFuncionario, String nome, String matricula, 
                      String cargo, String departamento) {
        this.idFuncionario = idFuncionario;
        this.nome = nome;
        this.matricula = matricula;
        this.cargo = cargo;
        this.departamento = departamento;
    }

    // Construtor simplificado
    public Funcionario(int idFuncionario, String nome, String cargo) {
        this.idFuncionario = idFuncionario;
        this.nome = nome;
        this.cargo = cargo;
        this.matricula = "MAT-" + idFuncionario;
    }

    // Getters e Setters
    public int getIdFuncionario() { 
        return idFuncionario; 
    }
    
    public void setIdFuncionario(int idFuncionario) { 
        this.idFuncionario = idFuncionario; 
    }
    
    public String getNome() { 
        return nome; 
    }
    
    public void setNome(String nome) { 
        this.nome = nome; 
    }
    
    public String getMatricula() { 
        return matricula; 
    }
    
    public void setMatricula(String matricula) { 
        this.matricula = matricula; 
    }
    
    public String getCargo() { 
        return cargo; 
    }
    
    public void setCargo(String cargo) { 
        this.cargo = cargo; 
    }
    
    public String getDepartamento() { 
        return departamento; 
    }
    
    public void setDepartamento(String departamento) { 
        this.departamento = departamento; 
    }

    @Override
    public String toString() {
        return "Funcionario{" + "idFuncionario=" + idFuncionario + 
               ", nome=" + nome + 
               ", cargo=" + cargo + 
               ", matricula=" + matricula + '}';
    }
}