package controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import model.Material;

public class MaterialController {
    
    private List<Material> materiais = new ArrayList<>();
    private int proximoCodigo = 1;
    
    // CRUD
    public void cadastrarMaterial(String nomeMaterial, String descricao, String tipoMaterial, 
                                 int quantidade, LocalDate dataValidade, String numMaterial) {
        Material material = new Material(proximoCodigo++, nomeMaterial, descricao, tipoMaterial, 
                                       quantidade, dataValidade, numMaterial);
        materiais.add(material);
    }
    
    public List<Material> listarMateriais() {
        return new ArrayList<>(materiais);
    }
    
    public Material buscarMaterialPorCodigo(int codigo) {
        return materiais.stream()
                .filter(m -> m.getCodigo() == codigo)
                .findFirst()
                .orElse(null);
    }
    
    public List<Material> buscarMaterialPorNome(String nome) {
        return materiais.stream()
                .filter(m -> m.getNomeMaterial().toLowerCase().contains(nome.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public List<Material> buscarMaterialPorTipo(String tipo) {
        return materiais.stream()
                .filter(m -> m.getTipoMaterial().equalsIgnoreCase(tipo))
                .collect(Collectors.toList());
    }
    
    public void atualizarMaterial(int codigo, String nomeMaterial, String descricao, 
                                 String tipoMaterial, int quantidade, LocalDate dataValidade, String numMaterial) {
        Material material = buscarMaterialPorCodigo(codigo);
        if (material != null) {
            material.setNomeMaterial(nomeMaterial);
            material.setDescricao(descricao);
            material.setTipoMaterial(tipoMaterial);
            material.setQuantiidade(quantidade);
            material.setDatavalidade(dataValidade);
            material.setNumMaterial(numMaterial);
        }
    }
    
    public void removerMaterial(int codigo) {
        materiais.removeIf(m -> m.getCodigo() == codigo);
    }
    
    // Métodos de ordenação
    public List<Material> ordenarMateriaisPorNome() {
        return materiais.stream()
                .sorted(Comparator.comparing(Material::getNomeMaterial))
                .collect(Collectors.toList());
    }
    
    public List<Material> ordenarMateriaisPorTipo() {
        return materiais.stream()
                .sorted(Comparator.comparing(Material::getTipoMaterial))
                .collect(Collectors.toList());
    }
    
    public List<Material> ordenarMateriaisPorQuantidade() {
        return materiais.stream()
                .sorted(Comparator.comparingInt(Material::getQuantiidade).reversed())
                .collect(Collectors.toList());
    }
    
    // Métodos específicos para gestão hospitalar
    public List<Material> listarMateriaisComBaixoEstoque(int limite) {
        return materiais.stream()
                .filter(m -> m.getQuantiidade() <= limite)
                .collect(Collectors.toList());
    }
    
    public List<Material> listarMateriaisProximoValidade(int dias) {
        LocalDate dataLimite = LocalDate.now().plusDays(dias);
        return materiais.stream()
                .filter(m -> m.getDatavalidade() != null && 
                           !m.getDatavalidade().isAfter(dataLimite))
                .sorted(Comparator.comparing(Material::getDatavalidade))
                .collect(Collectors.toList());
    }
    
    public void adicionarEstoque(int codigo, int quantidade) {
        Material material = buscarMaterialPorCodigo(codigo);
        if (material != null) {
            int novaQuantidade = material.getQuantiidade() + quantidade;
            material.setQuantiidade(novaQuantidade);
        }
    }
    
    public void removerEstoque(int codigo, int quantidade) {
        Material material = buscarMaterialPorCodigo(codigo);
        if (material != null) {
            int novaQuantidade = material.getQuantiidade() - quantidade;
            if (novaQuantidade >= 0) {
                material.setQuantiidade(novaQuantidade);
            }
        }
    }
}