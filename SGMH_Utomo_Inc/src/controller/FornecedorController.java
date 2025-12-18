package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import model.Fornecedores;
import model.Material;

public class FornecedorController {
    
    private List<Fornecedores> fornecedores = new ArrayList<>();
    private int proximoId = 1;
    
    // CRUD
    public void cadastrarFornecedor(String nomeFornecedor, Fornecedores.Tipo tipoForn, 
                                   Fornecedores.Status statusForn, String contacto, Material produto) {
        Fornecedores fornecedor = new Fornecedores(proximoId++, nomeFornecedor, tipoForn, 
                                                  statusForn, contacto, produto);
        fornecedores.add(fornecedor);
    }
    
    public List<Fornecedores> listarFornecedores() {
        return new ArrayList<>(fornecedores);
    }
    
    public Fornecedores buscarFornecedorPorId(int id) {
        return fornecedores.stream()
                .filter(f -> f.getIdFornecedor() == id)
                .findFirst()
                .orElse(null);
    }
    
    public List<Fornecedores> buscarFornecedorPorNome(String nome) {
        return fornecedores.stream()
                .filter(f -> f.getNomeFornecedor().toLowerCase().contains(nome.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public void atualizarFornecedor(int id, String nomeFornecedor, Fornecedores.Tipo tipoForn, 
                                   Fornecedores.Status statusForn, String contacto, Material produto) {
        Fornecedores fornecedor = buscarFornecedorPorId(id);
        if (fornecedor != null) {
            fornecedor.setNomeFornecedor(nomeFornecedor);
            fornecedor.setTipoForn(tipoForn);
            fornecedor.setStatusForn(statusForn);
            fornecedor.setContacto(contacto);
            fornecedor.setProduto(produto);
        }
    }
    
    public void removerFornecedor(int id) {
        fornecedores.removeIf(f -> f.getIdFornecedor() == id);
    }
    
    public List<Fornecedores> listarFornecedoresAtivos() {
        return fornecedores.stream()
                .filter(f -> f.getStatusForn() == Fornecedores.Status.ATIVO)
                .collect(Collectors.toList());
    }
    
    public List<Fornecedores> buscarFornecedorPorTipo(Fornecedores.Tipo tipo) {
        return fornecedores.stream()
                .filter(f -> f.getTipoForn() == tipo)
                .collect(Collectors.toList());
    }
    
    public List<Fornecedores> buscarFornecedorPorProduto(String nomeProduto) {
        return fornecedores.stream()
                .filter(f -> f.getProduto() != null && 
                           f.getProduto().getNomeMaterial().toLowerCase().contains(nomeProduto.toLowerCase()))
                .collect(Collectors.toList());
    }
}
