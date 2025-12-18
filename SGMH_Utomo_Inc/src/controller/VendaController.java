/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import model.Material;
import model.Produto;
import model.Venda;

/**
 *
 * @author Pedro
 */
public class VendaController {
  
     private List<Venda> vendas = new ArrayList<>();
    private List<VendaItem> itensVenda = new ArrayList<>();
    private int proximoIdVenda = 1;
    private int proximoIdItem = 1;
    
    // Classe interna para itens da venda
    public class VendaItem {
        private int idItem;
        private int idVenda;
        private Material material;
        private Produto produto;
        private int quantidade;
        private double precoUnitario;
        
        public VendaItem(int idVenda, Material material, Produto produto, int quantidade, double precoUnitario) {
            this.idItem = proximoIdItem++;
            this.idVenda = idVenda;
            this.material = material;
            this.produto = produto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
        }
        
        // Getters
        public int getIdItem() { return idItem; }
        public int getIdVenda() { return idVenda; }
        public Material getMaterial() { return material; }
        public Produto getProduto() { return produto; }
        public int getQuantidade() { return quantidade; }
        public double getPrecoUnitario() { return precoUnitario; }
        public double getSubtotal() { return quantidade * precoUnitario; }
    }
    
    // Registrar venda
    public Venda registrarVenda(float valorTotal, float valorRecebido, 
                               LocalDate dataVenda, Venda.StatusVenda status) {
        Venda venda = new Venda();
        venda.setIdVenda(proximoIdVenda++);
        venda.setValorTotal(valorTotal);
        venda.setValorRecebido(valorRecebido);
        venda.setDataVenda(dataVenda);
        venda.setStatusVenda(status);
        vendas.add(venda);
        return venda;
    }

    
    
   


    // Adicionar item à venda
    public void adicionarItemVenda(int idVenda, Material material, Produto produto, 
                                  int quantidade, double precoUnitario) {
        VendaItem item = new VendaItem(idVenda, material, produto, quantidade, precoUnitario);
        itensVenda.add(item);
    }
    
    // CRUD de vendas
    public List<Venda> listarVendas() {
        return new ArrayList<>(vendas);
    }
    
    public Venda buscarVendaPorId(int id) {
        return vendas.stream()
                .filter(v -> v.getIdVenda() == id)
                .findFirst()
                .orElse(null);
    }
    
    public List<Venda> buscarVendasPorData(LocalDate data) {
        return vendas.stream()
                .filter(v -> v.getDataVenda().equals(data))
                .collect(Collectors.toList());
    }
    
    public List<Venda> buscarVendasPorStatus(Venda.StatusVenda status) {
        return vendas.stream()
                .filter(v -> v.getStatusVenda() == status)
                .collect(Collectors.toList());
    }
    
    public void atualizarStatusVenda(int idVenda, Venda.StatusVenda novoStatus) {
        Venda venda = buscarVendaPorId(idVenda);
        if (venda != null) {
            venda.setStatusVenda(novoStatus);
        }
    }
    
    // Métodos para itens da venda
    public List<VendaItem> buscarItensPorVenda(int idVenda) {
        return itensVenda.stream()
                .filter(item -> item.getIdVenda() == idVenda)
                .collect(Collectors.toList());
    }
    
    public double calcularTroco(int idVenda) {
        Venda venda = buscarVendaPorId(idVenda);
        if (venda != null) {
            return venda.getValorRecebido() - venda.getValorTotal();
        }
        return 0;
    }
    
    // Relatórios
    public double calcularTotalVendasPeriodo(LocalDate dataInicio, LocalDate dataFim) {
        return vendas.stream()
                .filter(v -> !v.getDataVenda().isBefore(dataInicio) && 
                           !v.getDataVenda().isAfter(dataFim))
                .mapToDouble(Venda::getValorTotal)
                .sum();
    }
    
    public List<Venda> listarVendasPendentes() {
        return vendas.stream()
                .filter(v -> v.getStatusVenda() == Venda.StatusVenda.PENDENTE)
                .collect(Collectors.toList());
    }
}
