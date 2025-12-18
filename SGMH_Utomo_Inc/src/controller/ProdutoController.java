/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import model.Produto;

/**
 *
 * @author Pedro
 */
public class ProdutoController {
    
     private List<Produto> produtos = new ArrayList<>();
    private int proximoId = 1;
    
    // CRUD
    public void cadastrarProduto(String nome, String descricao, String categoria, 
                                double preco, int quantidadeEstoque, LocalDate dataValidade, 
                                boolean precisaReceita, String codigoBarras) {
        Produto produto = new Produto(proximoId++, nome, descricao, categoria, preco, 
                                     quantidadeEstoque, dataValidade, precisaReceita, codigoBarras);
        produtos.add(produto);
    }
    
    public List<Produto> listarProdutos() {
        return new ArrayList<>(produtos);
    }
    
    public Produto buscarProdutoPorId(int id) {
        return produtos.stream()
                .filter(p -> p.getIdProduto() == id)
                .findFirst()
                .orElse(null);
    }
    
    public Produto buscarProdutoPorCodigoBarras(String codigoBarras) {
        return produtos.stream()
                .filter(p -> p.getCodigoBarras().equals(codigoBarras))
                .findFirst()
                .orElse(null);
    }
    
    public List<Produto> buscarProdutoPorNome(String nome) {
        return produtos.stream()
                .filter(p -> p.getNome().toLowerCase().contains(nome.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public List<Produto> buscarProdutoPorCategoria(String categoria) {
        return produtos.stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }
    
    public void atualizarProduto(int id, String nome, String descricao, String categoria, 
                                double preco, int quantidadeEstoque, LocalDate dataValidade, 
                                boolean precisaReceita, String codigoBarras) {
        Produto produto = buscarProdutoPorId(id);
        if (produto != null) {
            produto.setNome(nome);
            produto.setDescricao(descricao);
            produto.setCategoria(categoria);
            produto.setPreco(preco);
            produto.setQuantidadeEstoque(quantidadeEstoque);
            produto.setDataValidade(dataValidade);
            produto.setPrecisaReceita(precisaReceita);
            produto.setCodigoBarras(codigoBarras);
        }
    }
    
    public void removerProduto(int id) {
        produtos.removeIf(p -> p.getIdProduto() == id);
    }
    
    // Métodos específicos
    public List<Produto> listarProdutosComBaixoEstoque(int limite) {
        return produtos.stream()
                .filter(p -> p.getQuantidadeEstoque() <= limite)
                .collect(Collectors.toList());
    }
    
    public List<Produto> listarProdutosProximoValidade(int dias) {
        LocalDate dataLimite = LocalDate.now().plusDays(dias);
        return produtos.stream()
                .filter(p -> p.getDataValidade() != null && 
                           !p.getDataValidade().isAfter(dataLimite))
                .sorted(Comparator.comparing(Produto::getDataValidade))
                .collect(Collectors.toList());
    }
    
    public List<Produto> listarProdutosQuePrecisamReceita() {
        return produtos.stream()
                .filter(Produto::isPrecisaReceita)
                .collect(Collectors.toList());
    }
    
    // Controle de estoque
    public void adicionarEstoqueProduto(int idProduto, int quantidade) {
        Produto produto = buscarProdutoPorId(idProduto);
        if (produto != null) {
            produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() + quantidade);
        }
    }
    
    public void removerEstoqueProduto(int idProduto, int quantidade) {
        Produto produto = buscarProdutoPorId(idProduto);
        if (produto != null && produto.getQuantidadeEstoque() >= quantidade) {
            produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - quantidade);
        }
    }
    
    // Ordenação
    public List<Produto> ordenarProdutosPorNome() {
        return produtos.stream()
                .sorted(Comparator.comparing(Produto::getNome))
                .collect(Collectors.toList());
    }
    
    public List<Produto> ordenarProdutosPorPreco() {
        return produtos.stream()
                .sorted(Comparator.comparingDouble(Produto::getPreco))
                .collect(Collectors.toList());
    }
    
    public List<Produto> ordenarProdutosPorEstoque() {
        return produtos.stream()
                .sorted(Comparator.comparingInt(Produto::getQuantidadeEstoque).reversed())
                .collect(Collectors.toList());
    }
    
    // Busca por preço
    public List<Produto> buscarProdutosPorFaixaPreco(double precoMin, double precoMax) {
        return produtos.stream()
                .filter(p -> p.getPreco() >= precoMin && p.getPreco() <= precoMax)
                .collect(Collectors.toList());
    }

}
