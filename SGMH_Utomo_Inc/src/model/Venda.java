/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Pedro
 */
public class Venda {
    
    private int idVenda;
    private String numeroNotaFiscal;
    private LocalDate dataVenda;
    private LocalTime horaVenda;
    private Cliente cliente;
    private Funcionario funcionario;
    private List<ItemVenda> itens;
    private double valorSubtotal;
    private double valorDesconto;
    private double valorTotal;
    private double valorRecebido;
    private double valorTroco;
    private FormaPagamento formaPagamento;
    private StatusVenda statusVenda;
    private String observacoes;

    public enum FormaPagamento {
        DINHEIRO, CARTAO_CREDITO, CARTAO_DEBITO, PIX, TRANSFERENCIA, BOLETO, CONVENIO
    }

    public enum StatusVenda {
        PENDENTE, CONCLUIDA, CANCELADA, ESTORNADA, AGUARDANDO_PAGAMENTO
    }

    // Construtor vazio
    public Venda() {
        this.itens = new ArrayList<>();
        this.valorSubtotal = 0.0;
        this.valorDesconto = 0.0;
        this.valorTotal = 0.0;
        this.valorRecebido = 0.0;
        this.valorTroco = 0.0;
    }

    // Construtor completo
    public Venda(int idVenda, String numeroNotaFiscal, LocalDate dataVenda, 
                LocalTime horaVenda, Cliente cliente, Funcionario funcionario, 
                List<ItemVenda> itens, double valorSubtotal, double valorDesconto, 
                double valorTotal, double valorRecebido, double valorTroco, 
                FormaPagamento formaPagamento, StatusVenda statusVenda, String observacoes) {
        this.idVenda = idVenda;
        this.numeroNotaFiscal = numeroNotaFiscal;
        this.dataVenda = dataVenda;
        this.horaVenda = horaVenda;
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.itens = itens != null ? itens : new ArrayList<>();
        this.valorSubtotal = valorSubtotal;
        this.valorDesconto = valorDesconto;
        this.valorTotal = valorTotal;
        this.valorRecebido = valorRecebido;
        this.valorTroco = valorTroco;
        this.formaPagamento = formaPagamento;
        this.statusVenda = statusVenda;
        this.observacoes = observacoes;
    }

    // Construtor simplificado (mantendo compatibilidade)
    public Venda(int idVenda, float valorTotal, float valorRecebido, LocalDate dataDeVenda, StatusVenda statusVenda) {
        this.idVenda = idVenda;
        this.valorTotal = valorTotal;
        this.valorRecebido = valorRecebido;
        this.dataVenda = dataDeVenda;
        this.statusVenda = statusVenda;
        this.itens = new ArrayList<>();
        this.valorSubtotal = valorTotal;
        this.valorDesconto = 0.0;
        this.valorTroco = valorRecebido - valorTotal;
    }

    // Getters e Setters
    public int getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public String getNumeroNotaFiscal() {
        return numeroNotaFiscal;
    }

    public void setNumeroNotaFiscal(String numeroNotaFiscal) {
        this.numeroNotaFiscal = numeroNotaFiscal;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDate dataVenda) {
        this.dataVenda = dataVenda;
    }

    public LocalTime getHoraVenda() {
        return horaVenda;
    }

    public void setHoraVenda(LocalTime horaVenda) {
        this.horaVenda = horaVenda;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public List<ItemVenda> getItens() {
        if (itens == null) {
            itens = new ArrayList<>();
        }
        return itens;
    }

    public void setItens(List<ItemVenda> itens) {
        this.itens = itens;
        recalcularTotais();
    }

    public double getValorSubtotal() {
        return valorSubtotal;
    }

    public void setValorSubtotal(double valorSubtotal) {
        this.valorSubtotal = valorSubtotal;
    }

    public double getValorDesconto() {
        return valorDesconto;
    }

    public void setValorDesconto(double valorDesconto) {
        this.valorDesconto = valorDesconto;
        this.valorTotal = this.valorSubtotal - this.valorDesconto;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public double getValorRecebido() {
        return valorRecebido;
    }

    public void setValorRecebido(double valorRecebido) {
        this.valorRecebido = valorRecebido;
        calcularTroco();
    }

    public double getValorTroco() {
        return valorTroco;
    }

    public void setValorTroco(double valorTroco) {
        this.valorTroco = valorTroco;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public StatusVenda getStatusVenda() {
        return statusVenda;
    }

    public void setStatusVenda(StatusVenda statusVenda) {
        this.statusVenda = statusVenda;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    // Métodos de negócio
    public void adicionarItem(ItemVenda item) {
        if (itens == null) {
            itens = new ArrayList<>();
        }
        itens.add(item);
        recalcularTotais();
    }

    public void removerItem(ItemVenda item) {
        if (itens != null) {
            itens.remove(item);
            recalcularTotais();
        }
    }

    public void recalcularTotais() {
        this.valorSubtotal = 0.0;
        if (itens != null) {
            for (ItemVenda item : itens) {
                this.valorSubtotal += item.getSubtotal();
            }
        }
        this.valorTotal = this.valorSubtotal - this.valorDesconto;
        calcularTroco();
    }

    public void calcularTroco() {
        this.valorTroco = this.valorRecebido - this.valorTotal;
        if (this.valorTroco < 0) {
            this.valorTroco = 0.0;
        }
    }

    @Override
    public String toString() {
        return "Venda{" + "idVenda=" + idVenda + ", dataVenda=" + dataVenda + 
               ", cliente=" + (cliente != null ? cliente.getNome() : "N/A") + 
               ", valorTotal=" + valorTotal + ", status=" + statusVenda + '}';
    }

    // =========================================================================
    // CLASSE INTERNA ItemVenda
    // =========================================================================
    public class ItemVenda {
        private int idItem;
        private Material material;
        private Produto produto;
        private int quantidade;
        private double precoUnitario;
        private double descontoItem;
        private double subtotal;

        // Construtor vazio
        public ItemVenda() {
            this.subtotal = 0.0;
        }

        // Construtor completo
        public ItemVenda(int idItem, Material material, Produto produto, int quantidade, 
                        double precoUnitario, double descontoItem) {
            this.idItem = idItem;
            this.material = material;
            this.produto = produto;
            this.quantidade = quantidade;
            this.precoUnitario = precoUnitario;
            this.descontoItem = descontoItem;
            calcularSubtotal();
        }

        // Getters e Setters
        public int getIdItem() { 
            return idItem; 
        }
        
        public void setIdItem(int idItem) { 
            this.idItem = idItem; 
        }
        
        public Material getMaterial() { 
            return material; 
        }
        
        public void setMaterial(Material material) { 
            this.material = material; 
        }
        
        public Produto getProduto() { 
            return produto; 
        }
        
        public void setProduto(Produto produto) { 
            this.produto = produto; 
        }
        
        public int getQuantidade() { 
            return quantidade; 
        }
        
        public void setQuantidade(int quantidade) { 
            this.quantidade = quantidade; 
            calcularSubtotal();
        }
        
        public double getPrecoUnitario() { 
            return precoUnitario; 
        }
        
        public void setPrecoUnitario(double precoUnitario) { 
            this.precoUnitario = precoUnitario; 
            calcularSubtotal();
        }
        
        public double getDescontoItem() { 
            return descontoItem; 
        }
        
        public void setDescontoItem(double descontoItem) { 
            this.descontoItem = descontoItem; 
            calcularSubtotal();
        }
        
        public double getSubtotal() { 
            return subtotal; 
        }
        
        private void calcularSubtotal() {
            this.subtotal = (quantidade * precoUnitario) - descontoItem;
        }
    }
}


