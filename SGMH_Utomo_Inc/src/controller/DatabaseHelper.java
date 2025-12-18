package controller;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {
    // Listas para armazenar os dados
    private static List<Fornecedores> fornecedores = new ArrayList<>();
    private static List<Material> materiais = new ArrayList<>();
    private static List<Produto> produtos = new ArrayList<>();
    private static List<Venda> vendas = new ArrayList<>();
    private static List<Registro> registros = new ArrayList<>();
    
    // Contadores para IDs
    private static int fornecedorIdCounter = 1;
    private static int materialIdCounter = 1;
    private static int produtoIdCounter = 1;
    private static int vendaIdCounter = 1;
    private static int registroIdCounter = 1;
    
    // Métodos para Fornecedores
    public static void addFornecedor(Fornecedores fornecedor) {
        fornecedor.setIdFornecedor(fornecedorIdCounter++);
        fornecedores.add(fornecedor);
    }
    
    public static List<Fornecedores> getAllFornecedores() {
        return new ArrayList<>(fornecedores);
    }
    
    public static Fornecedores getFornecedorById(int id) {
        for (Fornecedores f : fornecedores) {
            if (f.getIdFornecedor() == id) {
                return f;
            }
        }
        return null;
    }
    
    public static void updateFornecedor(Fornecedores fornecedor) {
        for (int i = 0; i < fornecedores.size(); i++) {
            if (fornecedores.get(i).getIdFornecedor() == fornecedor.getIdFornecedor()) {
                fornecedores.set(i, fornecedor);
                break;
            }
        }
    }
    
    public static void deleteFornecedor(int id) {
        fornecedores.removeIf(f -> f.getIdFornecedor() == id);
    }
    
    public static List<Fornecedores> searchFornecedorByNome(String nome) {
        List<Fornecedores> resultado = new ArrayList<>();
        for (Fornecedores f : fornecedores) {
            if (f.getNomeFornecedor().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(f);
            }
        }
        return resultado;
    }
    
    // Métodos para Materiais
    public static void addMaterial(Material material) {
        material.setCodigo(materialIdCounter++);
        materiais.add(material);
    }
    
    public static List<Material> getAllMateriais() {
        return new ArrayList<>(materiais);
    }
    
    public static Material getMaterialById(int id) {
        for (Material m : materiais) {
            if (m.getCodigo() == id) {
                return m;
            }
        }
        return null;
    }
    
    public static void updateMaterial(Material material) {
        for (int i = 0; i < materiais.size(); i++) {
            if (materiais.get(i).getCodigo() == material.getCodigo()) {
                materiais.set(i, material);
                break;
            }
        }
    }
    
    public static void deleteMaterial(int id) {
        materiais.removeIf(m -> m.getCodigo() == id);
    }
    
    public static List<Material> searchMaterialByNome(String nome) {
        List<Material> resultado = new ArrayList<>();
        for (Material m : materiais) {
            if (m.getNomeMaterial().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(m);
            }
        }
        return resultado;
    }
    
    // Métodos para Produtos
    public static void addProduto(Produto produto) {
        produto.setIdProduto(produtoIdCounter++);
        produtos.add(produto);
    }
    
    public static List<Produto> getAllProdutos() {
        return new ArrayList<>(produtos);
    }
    
    public static Produto getProdutoById(int id) {
        for (Produto p : produtos) {
            if (p.getIdProduto() == id) {
                return p;
            }
        }
        return null;
    }
    
    public static List<Produto> searchProdutoByNome(String nome) {
        List<Produto> resultado = new ArrayList<>();
        for (Produto p : produtos) {
            if (p.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(p);
            }
        }
        return resultado;
    }
    
    // Métodos para Vendas
    public static void addVenda(Venda venda) {
        venda.setIdVenda(vendaIdCounter++);
        vendas.add(venda);
    }
    
    public static List<Venda> getAllVendas() {
        return new ArrayList<>(vendas);
    }
    
    public static Venda getVendaById(int id) {
        for (Venda v : vendas) {
            if (v.getIdVenda() == id) {
                return v;
            }
        }
        return null;
    }
    
    // Métodos para Registros
    public static void addRegistro(Registro novoRegistro) {
        novoRegistro.setIdRegistro(registroIdCounter++);
        registros.add(novoRegistro);
    }
    
    public static List<Registro> getAllRegistros() {
        return new ArrayList<>(registros);
    }
    
    public static Registro getRegistroById(int id) {
        for (Registro r : registros) {
            if (r.getTipoRegistro() == id) {
                return r;
            }
        }
        return null;
    }
    
    // Métodos auxiliares
    public static List<String> getNomesMateriais() {
        List<String> nomes = new ArrayList<>();
        for (Material m : materiais) {
            nomes.add(m.getNomeMaterial());
        }
        return nomes;
    }
    
    public static List<String> getNomesFornecedores() {
        List<String> nomes = new ArrayList<>();
        for (Fornecedores f : fornecedores) {
            nomes.add(f.getNomeFornecedor());
        }
        return nomes;
    }
    
    public static List<String> getNomesProdutos() {
        List<String> nomes = new ArrayList<>();
        for (Produto p : produtos) {
            nomes.add(p.getNome());
        }
        return nomes;
    }
}