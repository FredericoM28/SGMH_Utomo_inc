/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.DatabaseHelper;
import javax.swing.*;

/**
 *
 * @author Pedro
 */
public class TelaAdmin extends javax.swing.JFrame {

    /**
     * Creates new form TelaAdmin
     */
    public TelaAdmin() {
        initComponents();
        configurarBotoes();
        setLocationRelativeTo(null);
    }
    
    private void configurarBotoes() {
        // Configurar ação dos botões
        jButton2.addActionListener(e -> abrirTelaFornecedores());
        jButton4.addActionListener(e -> mostrarEstatisticas());
        jButton6.addActionListener(e -> mostrarRelatorios());
        jButton5.addActionListener(e -> sair());
    }
    
    private void abrirTelaFornecedores() {
        TelaFornecedores telaFornecedores = new TelaFornecedores();
        telaFornecedores.setVisible(true);
    }
    
    private void mostrarEstatisticas() {
        StringBuilder estatisticas = new StringBuilder();
        estatisticas.append("=== ESTATÍSTICAS DO SISTEMA ===\n\n");
        
        // Contar fornecedores
        int totalFornecedores = DatabaseHelper.getAllFornecedores().size();
        estatisticas.append("Fornecedores cadastrados: ").append(totalFornecedores).append("\n");
        
        // Contar materiais
        int totalMateriais = DatabaseHelper.getAllMateriais().size();
        estatisticas.append("Materiais cadastrados: ").append(totalMateriais).append("\n");
        
        // Contar produtos
        int totalProdutos = DatabaseHelper.getAllProdutos().size();
        estatisticas.append("Produtos cadastrados: ").append(totalProdutos).append("\n");
        
        // Contar vendas
        int totalVendas = DatabaseHelper.getAllVendas().size();
        estatisticas.append("Vendas realizadas: ").append(totalVendas).append("\n");
        
        // Contar registros
        int totalRegistros = DatabaseHelper.getAllRegistros().size();
        estatisticas.append("Registros de movimentação: ").append(totalRegistros).append("\n\n");
        
        estatisticas.append("=== SISTEMA FUNCIONALIDADES ===\n");
        estatisticas.append("✓ Gerenciamento de Fornecedores\n");
        estatisticas.append("✓ Gestão de Materiais\n");
        estatisticas.append("✓ Registro de Movimentações\n");
        estatisticas.append("✓ Gestão de Vendas\n");
        estatisticas.append("✓ Sistema de Pesquisa\n");
        estatisticas.append("✓ Controle de Estoque\n");
        
        JOptionPane.showMessageDialog(this, estatisticas.toString(), 
            "Estatísticas do Sistema", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void mostrarRelatorios() {
        String[] opcoes = {
            "Relatório de Fornecedores", 
            "Relatório de Materiais", 
            "Relatório de Estoque", 
            "Relatório de Vendas",
            "Relatório de Movimentações"
        };
        
        String selecionado = (String) JOptionPane.showInputDialog(
            this,
            "Selecione o tipo de relatório:",
            "Relatórios",
            JOptionPane.QUESTION_MESSAGE,
            null,
            opcoes,
            opcoes[0]
        );
        
        if (selecionado != null) {
            switch (selecionado) {
                case "Relatório de Fornecedores":
                    gerarRelatorioFornecedores();
                    break;
                case "Relatório de Materiais":
                    gerarRelatorioMateriais();
                    break;
                case "Relatório de Estoque":
                    gerarRelatorioEstoque();
                    break;
                case "Relatório de Vendas":
                    gerarRelatorioVendas();
                    break;
                case "Relatório de Movimentações":
                    gerarRelatorioMovimentacoes();
                    break;
            }
        }
    }
    
    private void gerarRelatorioFornecedores() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("=== RELATÓRIO DE FORNECEDORES ===\n\n");
        
        var fornecedores = DatabaseHelper.getAllFornecedores();
        if (fornecedores.isEmpty()) {
            relatorio.append("Nenhum fornecedor cadastrado.\n");
        } else {
            for (var fornecedor : fornecedores) {
                relatorio.append(String.format("ID: %d\n", fornecedor.getIdFornecedor()));
                relatorio.append(String.format("Nome: %s\n", fornecedor.getNomeFornecedor()));
                relatorio.append(String.format("Tipo: %s\n", fornecedor.getTipoFornecedor()));
                relatorio.append(String.format("Status: %s\n", fornecedor.getStatusForn()));
                //relatorio.append(String.format("Contato: %s\n", fornecedor.getTelefone()));
                relatorio.append(String.format("Categoria: %s\n", 
                    fornecedor.getCategoriaFornecedor() != null ? fornecedor.getCategoriaFornecedor() : "N/A"));
                relatorio.append("--------------------------------\n");
            }
        }
        
        mostrarRelatorioDialog(relatorio.toString(), "Relatório de Fornecedores");
    }
    
    private void gerarRelatorioMateriais() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("=== RELATÓRIO DE MATERIAIS ===\n\n");
        
        var materiais = DatabaseHelper.getAllMateriais();
        if (materiais.isEmpty()) {
            relatorio.append("Nenhum material cadastrado.\n");
        } else {
            for (var material : materiais) {
                relatorio.append(String.format("Código: %d\n", material.getCodigo()));
                relatorio.append(String.format("Nome: %s\n", material.getNomeMaterial()));
                relatorio.append(String.format("Quantidade: %d %s\n", 
                    material.getQuantiidade(), 
                    material.getUnidadeMedida() != null ? material.getUnidadeMedida() : "unid."));
                relatorio.append(String.format("Tipo: %s\n", material.getTipoMaterial()));
                relatorio.append(String.format("Categoria: %s\n", 
                    material.getCategoria() != null ? material.getCategoria() : "N/A"));
                relatorio.append(String.format("Local: %s\n", 
                    material.getLocalArmazenamento() != null ? material.getLocalArmazenamento() : "N/A"));
                relatorio.append("--------------------------------\n");
            }
        }
        
        mostrarRelatorioDialog(relatorio.toString(), "Relatório de Materiais");
    }
    
    private void gerarRelatorioEstoque() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("=== RELATÓRIO DE ESTOQUE ===\n\n");
        
        var materiais = DatabaseHelper.getAllMateriais();
        if (materiais.isEmpty()) {
            relatorio.append("Nenhum material em estoque.\n");
        } else {
            // Materiais com estoque baixo (menos de 10 unidades)
            relatorio.append("=== MATERIAIS COM ESTOQUE BAIXO (< 10 unidades) ===\n");
            int estoqueBaixo = 0;
            for (var material : materiais) {
                if (material.getQuantiidade() < 10) {
                    estoqueBaixo++;
                    relatorio.append(String.format("• %s: %d %s\n", 
                        material.getNomeMaterial(), 
                        material.getQuantiidade(),
                        material.getUnidadeMedida() != null ? material.getUnidadeMedida() : "unid."));
                }
            }
            if (estoqueBaixo == 0) {
                relatorio.append("Nenhum material com estoque baixo.\n");
            }
            
            relatorio.append("\n=== RESUMO GERAL ===\n");
            int totalUnidades = 0;
            for (var material : materiais) {
                totalUnidades += material.getQuantiidade();
            }
            relatorio.append(String.format("Total de materiais diferentes: %d\n", materiais.size()));
            relatorio.append(String.format("Total de unidades em estoque: %d\n", totalUnidades));
            relatorio.append(String.format("Materiais com estoque baixo: %d\n", estoqueBaixo));
        }
        
        mostrarRelatorioDialog(relatorio.toString(), "Relatório de Estoque");
    }
    
    private void gerarRelatorioVendas() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("=== RELATÓRIO DE VENDAS ===\n\n");
        
        var vendas = DatabaseHelper.getAllVendas();
        if (vendas.isEmpty()) {
            relatorio.append("Nenhuma venda registrada.\n");
        } else {
            double totalVendas = 0;
            for (var venda : vendas) {
                relatorio.append(String.format("Venda ID: %d\n", venda.getIdVenda()));
                relatorio.append(String.format("Data: %s\n", venda.getDataVenda()));
                relatorio.append(String.format("Valor Total: R$ %.2f\n", venda.getValorTotal()));
                relatorio.append(String.format("Status: %s\n", venda.getStatusVenda()));
                relatorio.append(String.format("Pagamento: %s\n", 
                    venda.getFormaPagamento() != null ? venda.getFormaPagamento() : "N/A"));
                relatorio.append("--------------------------------\n");
                totalVendas += venda.getValorTotal();
            }
            relatorio.append(String.format("\nTOTAL GERAL DE VENDAS: R$ %.2f\n", totalVendas));
            relatorio.append(String.format("QUANTIDADE DE VENDAS: %d\n", vendas.size()));
        }
        
        mostrarRelatorioDialog(relatorio.toString(), "Relatório de Vendas");
    }
    
    private void gerarRelatorioMovimentacoes() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("=== RELATÓRIO DE MOVIMENTAÇÕES ===\n\n");
        
        var registros = DatabaseHelper.getAllRegistros();
        if (registros.isEmpty()) {
            relatorio.append("Nenhuma movimentação registrada.\n");
        } else {
            int entradas = 0, saidas = 0;
            for (var registro : registros) {
                if (registro.getTipoRegistro() == model.Registro.TipoRegistro.ENTRADA) {
                    entradas++;
                } else if (registro.getTipoRegistro() == model.Registro.TipoRegistro.SAIDA) {
                    saidas++;
                }
            }
            
            relatorio.append(String.format("Total de movimentações: %d\n", registros.size()));
            relatorio.append(String.format("Entradas: %d\n", entradas));
            relatorio.append(String.format("Saídas: %d\n", saidas));
            relatorio.append(String.format("Outras movimentações: %d\n", registros.size() - entradas - saidas));
        }
        
        mostrarRelatorioDialog(relatorio.toString(), "Relatório de Movimentações");
    }
    
    private void mostrarRelatorioDialog(String conteudo, String titulo) {
        JTextArea textArea = new JTextArea(conteudo);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new java.awt.Dimension(500, 400));
        
        JOptionPane.showMessageDialog(this, scrollPane, titulo, JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void sair() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Deseja realmente sair do sistema?", 
            "Confirmar Saída", 
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jButton1.setText("jButton1");

        jButton3.setText("jButton3");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Painel Administrativo");

        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 204), 4));

        jPanel4.setBackground(new java.awt.Color(204, 204, 204));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 4));

        jButton2.setBackground(new java.awt.Color(0, 153, 204));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Gerenciar Fornecedores");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(0, 153, 204));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Estatísticas");

        jButton5.setBackground(new java.awt.Color(204, 0, 0));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Sair");

        jButton6.setBackground(new java.awt.Color(0, 153, 204));
        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Relatórios");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(0, 18, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(23, Short.MAX_VALUE))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 124, Short.MAX_VALUE)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jPanel5.setBackground(new java.awt.Color(204, 204, 204));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 204), 2));
        jPanel5.setForeground(new java.awt.Color(255, 255, 255));

        jButton7.setBackground(new java.awt.Color(0, 153, 204));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Gestão de Materiais");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(0, 153, 204));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("Registro de Movimentações");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton9.setBackground(new java.awt.Color(0, 153, 204));
        jButton9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setText("Gestão de Vendas");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton9, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(185, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel2.setBackground(new java.awt.Color(0, 153, 204));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Painel Administrativo - Sistema de Gestão Hospitalar");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(180, 180, 180)
                .addComponent(jLabel1)
                .addContainerGap(181, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // Gerenciar Fornecedores
        abrirTelaFornecedores();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // Estatísticas
        mostrarEstatisticas();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // Sair
        sair();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // Relatórios
        mostrarRelatorios();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // Gestão de Materiais
        GestaoMaterial telaMaterial = new GestaoMaterial();
        telaMaterial.setVisible(true);
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // Registro de Movimentações
        TelaRegistro telaRegistro = new TelaRegistro();
        telaRegistro.setVisible(true);
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // Gestão de Vendas
        TelaGestaoVenda telaVenda = new TelaGestaoVenda();
        telaVenda.setVisible(true);
    }//GEN-LAST:event_jButton9ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TelaAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaAdmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    // End of variables declaration//GEN-END:variables
}