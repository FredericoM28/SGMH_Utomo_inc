/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import controller.DatabaseHelper;
import model.Registro;
import model.Material;
import model.Fornecedores;
import model.Produto;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Pedro
 */
public class TelaRegistro extends javax.swing.JFrame {
    
    private DefaultTableModel tableModel;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /**
     * Creates new form TelaRegistro
     */
    public TelaRegistro() {
        initComponents();
        inicializarComponentes();
        carregarDadosNaTabela();
    }
    
    private void inicializarComponentes() {
        // Inicializar tableModel
        tableModel = (DefaultTableModel) jTable1.getModel();
        
        // Configurar comboboxes
        configurarComboboxes();
    }
    
    private void configurarComboboxes() {
        // Configurar ComboBox de Material
        jComboBox1.removeAllItems();
        jComboBox1.addItem("Selecione um material");
        for (String nomeMaterial : DatabaseHelper.getNomesMateriais()) {
            jComboBox1.addItem(nomeMaterial);
        }
        
        // Configurar ComboBox de Tipo de Registro
        jComboBox2.removeAllItems();
        for (Registro.TipoRegistro tipo : Registro.TipoRegistro.values()) {
            jComboBox2.addItem(tipo.toString());
        }
        
        // Configurar ComboBox de Status
        jComboBox3.removeAllItems();
        for (Registro.StatusMovimentacao status : Registro.StatusMovimentacao.values()) {
            jComboBox3.addItem(status.toString());
        }
        
        // Configurar ComboBox de Responsável
        jTextField2.setText("Funcionário Padrão"); // Valor padrão
        
        // Configurar ComboBox de pesquisa
        comboPesquisa.removeAllItems();
        comboPesquisa.addItem("ID");
        comboPesquisa.addItem("Material");
        comboPesquisa.addItem("Responsável");
        comboPesquisa.addItem("Tipo");
        comboPesquisa.addItem("Status");
    }
    
    private void carregarDadosNaTabela() {
        tableModel.setRowCount(0); // Limpar tabela
        List<Registro> registros = DatabaseHelper.getAllRegistros();
        
        for (Registro registro : registros) {
            Object[] row = {
                registro.getIdRegistro(),
                registro.getSelecionarMaterial() != null ? registro.getSelecionarMaterial().getNomeMaterial() : 
                    registro.getProduto() != null ? registro.getProduto().getNome() : "N/A",
                registro.getTipoResgi().toString(),
                registro.getResponsavel() != null ? registro.getResponsavel().getNome() : "N/A",
                registro.getQuantidade(),
                registro.getStatus().toString(),
                registro.getDataMovimentacao() != null ? 
                    registro.getDataMovimentacao().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")) : "N/A"
            };
            tableModel.addRow(row);
        }
    }
    
    private void limparCampos() {
        jComboBox1.setSelectedIndex(0);
        jComboBox2.setSelectedIndex(0);
        jTextField1.setText("");
        jTextField2.setText("Funcionário Padrão");
        jTextField3.setText("");
        jComboBox3.setSelectedIndex(0);
        pesquisar.setText("");
    }
    
    private boolean validarCampos() {
        if (jComboBox1.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione um material!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (jComboBox2.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, selecione um tipo de registro!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (jTextField1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, preencha a quantidade!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            int quantidade = Integer.parseInt(jTextField1.getText().trim());
            if (quantidade <= 0) {
                JOptionPane.showMessageDialog(this, "Quantidade deve ser maior que zero!", 
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantidade deve ser um número inteiro!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (jTextField2.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, preencha o responsável!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validar data se preenchida
        if (!jTextField3.getText().trim().isEmpty()) {
            try {
                LocalDate.parse(jTextField3.getText().trim(), dateFormatter);
            } catch (DateTimeParseException e) {
                JOptionPane.showMessageDialog(this, "Data inválida! Use o formato dd/MM/aaaa", 
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        }
        
        return true;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jComboBox3 = new javax.swing.JComboBox<>();
        pesquisar = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        comboPesquisa = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        editTabela = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registro de Movimentações");

        jPanel2.setBackground(new java.awt.Color(0, 153, 255));
        jPanel2.setForeground(new java.awt.Color(51, 51, 51));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Registro De Materiais Hospitalares");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(247, 247, 247)
                .addComponent(jLabel1)
                .addContainerGap(255, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 51, 204));
        jLabel2.setText("Registro");

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jPanel3.setForeground(new java.awt.Color(0, 51, 204));

        jLabel3.setText("Material");

        jLabel4.setText("Tipo");

        jLabel5.setText("Quantidade");

        jLabel6.setText("Responsavel:");

        jLabel7.setText("Data Movimentação (dd/MM/aaaa)");

        jLabel8.setText("Status");

        jButton1.setBackground(new java.awt.Color(0, 204, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Registrar Movimentação");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(102, 102, 102));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Listar Movimentações");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 102, 255));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Limpar Campos");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Pesquisar");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Material", "Tipo", "Responsável", "Quantidade", "Status", "Data/Hora"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jLabel10.setText("Pesquise por ID, material, responsável ou tipo");

        editTabela.setBackground(new java.awt.Color(255, 153, 102));
        editTabela.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        editTabela.setText("Editar");
        editTabela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editTabelaActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(255, 0, 0));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Excluir");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(0, 102, 255));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Pesquisar");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 3, 14)); // NOI18N
        jLabel11.setText("Faça o registro das movimentações");

        jButton6.setBackground(new java.awt.Color(102, 102, 102));
        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setText("Atualizar Lista");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel10)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(pesquisar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(comboPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton5)
                                        .addGap(18, 18, 18)
                                        .addComponent(editTabela)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton4)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton6)))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel11)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel4)
                                            .addComponent(jLabel5)
                                            .addComponent(jLabel6))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jComboBox1, 0, 150, Short.MAX_VALUE)
                                            .addComponent(jComboBox2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jTextField1)
                                            .addComponent(jTextField2))
                                        .addGap(50, 50, 50)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel7)
                                            .addComponent(jLabel8))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jTextField3, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                                            .addComponent(jComboBox3, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGap(50, 50, 50)
                                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                .addGap(0, 82, Short.MAX_VALUE)))
                        .addContainerGap())))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pesquisar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboPesquisa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5)
                    .addComponent(editTabela)
                    .addComponent(jButton4)
                    .addComponent(jButton6))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // Registrar Movimentação
        if (!validarCampos()) {
            return;
        }
        
        try {
            // Obter material selecionado
            String nomeMaterial = jComboBox1.getSelectedItem().toString();
            Material materialSelecionado = null;
            for (Material m : DatabaseHelper.getAllMateriais()) {
                if (m.getNomeMaterial().equals(nomeMaterial)) {
                    materialSelecionado = m;
                    break;
                }
            }
            
            if (materialSelecionado == null) {
                JOptionPane.showMessageDialog(this, "Material não encontrado!", 
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Obter tipo de registro
            Registro.TipoRegistro tipo = Registro.TipoRegistro.valueOf(
                jComboBox2.getSelectedItem().toString()
            );
            
            // Obter quantidade
            int quantidade = Integer.parseInt(jTextField1.getText().trim());
            
            // Obter responsável
            String responsavelNome = jTextField2.getText().trim();
            
            // Criar objeto Funcionario simples
            model.Funcionario responsavel = new model.Funcionario();
            responsavel.setNome(responsavelNome);
            
            // Obter data
            LocalDateTime dataHoraMovimentacao = LocalDateTime.now();
            if (!jTextField3.getText().trim().isEmpty()) {
                LocalDate data = LocalDate.parse(jTextField3.getText().trim(), dateFormatter);
                dataHoraMovimentacao = data.atTime(LocalDateTime.now().toLocalTime());
            }
            
            // Obter status
            Registro.StatusMovimentacao status = Registro.StatusMovimentacao.valueOf(
                jComboBox3.getSelectedItem().toString()
            );
            
            // Criar novo registro
            Registro novoRegistro = new Registro(
                0, // ID será gerado automaticamente
                materialSelecionado,
                null, // produto (pode ser null por enquanto)
                tipo,
                quantidade,
                "Movimentação registrada via sistema", // motivo
                null, // fornecedor (pode ser null)
                responsavel,
                dataHoraMovimentacao,
                "REG-" + System.currentTimeMillis(), // número documento
                "Registro automático", // observações
                "Almoxarifado", // local destino
                status
            );
            
            // Atualizar estoque do material
            if (tipo == Registro.TipoRegistro.ENTRADA) {
                materialSelecionado.setQuantiidade(materialSelecionado.getQuantiidade() + quantidade);
            } else if (tipo == Registro.TipoRegistro.SAIDA) {
                if (materialSelecionado.getQuantiidade() >= quantidade) {
                    materialSelecionado.setQuantiidade(materialSelecionado.getQuantiidade() - quantidade);
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Estoque insuficiente! Estoque atual: " + materialSelecionado.getQuantiidade(), 
                        "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            // Atualizar material no banco de dados
            DatabaseHelper.updateMaterial(materialSelecionado);
            
            // Adicionar registro
            DatabaseHelper.addRegistro(novoRegistro);
            carregarDadosNaTabela();
            limparCampos();
            
            JOptionPane.showMessageDialog(this, 
                "Movimentação registrada com sucesso!\n" +
                "Material: " + materialSelecionado.getNomeMaterial() + "\n" +
                "Tipo: " + tipo + "\n" +
                "Quantidade: " + quantidade + "\n" +
                "Novo estoque: " + materialSelecionado.getQuantiidade(), 
                "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao registrar movimentação: " + e.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // Listar Movimentações
        carregarDadosNaTabela();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // Limpar Campos
        limparCampos();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // Pesquisar
        String criterio = comboPesquisa.getSelectedItem().toString();
        String termo = pesquisar.getText().trim();
        
        if (termo.isEmpty()) {
            carregarDadosNaTabela();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Registro> todosRegistros = DatabaseHelper.getAllRegistros();
        List<Registro> resultados = new ArrayList<>();
        
        switch (criterio) {
            case "ID":
                try {
                    int id = Integer.parseInt(termo);
                    Registro r = DatabaseHelper.getRegistroById(id);
                    if (r != null) {
                        resultados.add(r);
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "ID deve ser um número!", 
                        "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                break;
            case "Material":
                for (Registro r : todosRegistros) {
                    if (r.getSelecionarMaterial() != null && 
                        r.getSelecionarMaterial().getNomeMaterial().toLowerCase().contains(termo.toLowerCase())) {
                        resultados.add(r);
                    }
                }
                break;
            case "Responsável":
                for (Registro r : todosRegistros) {
                    if (r.getResponsavel() != null && 
                        r.getResponsavel().getNome().toLowerCase().contains(termo.toLowerCase())) {
                        resultados.add(r);
                    }
                }
                break;
            case "Tipo":
                for (Registro r : todosRegistros) {
                    if (r.getTipoResgi().toString().toLowerCase().contains(termo.toLowerCase())) {
                        resultados.add(r);
                    }
                }
                break;
            case "Status":
                for (Registro r : todosRegistros) {
                    if (r.getStatus().toString().toLowerCase().contains(termo.toLowerCase())) {
                        resultados.add(r);
                    }
                }
                break;
        }
        
        for (Registro registro : resultados) {
            Object[] row = {
                registro.getIdRegistro(),
                registro.getSelecionarMaterial() != null ? registro.getSelecionarMaterial().getNomeMaterial() : 
                    registro.getProduto() != null ? registro.getProduto().getNome() : "N/A",
                registro.getTipoResgi().toString(),
                registro.getResponsavel() != null ? registro.getResponsavel().getNome() : "N/A",
                registro.getQuantidade(),
                registro.getStatus().toString(),
                registro.getDataMovimentacao() != null ? 
                    registro.getDataMovimentacao().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")) : "N/A"
            };
            tableModel.addRow(row);
        }
        
        if (resultados.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum registro encontrado!", 
                "Informação", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void editTabelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editTabelaActionPerformed
        // Editar - Carregar dados do registro selecionado
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um registro para editar!", 
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            int id = (int) tableModel.getValueAt(selectedRow, 0);
            Registro registro = DatabaseHelper.getRegistroById(id);
            
            if (registro != null) {
                // Preencher campos com dados do registro
                if (registro.getSelecionarMaterial() != null) {
                    String nomeMaterial = registro.getSelecionarMaterial().getNomeMaterial();
                    for (int i = 0; i < jComboBox1.getItemCount(); i++) {
                        if (jComboBox1.getItemAt(i).equals(nomeMaterial)) {
                            jComboBox1.setSelectedIndex(i);
                            break;
                        }
                    }
                }
                
                // Tipo de registro
                for (int i = 0; i < jComboBox2.getItemCount(); i++) {
                    if (jComboBox2.getItemAt(i).equals(registro.getTipoResgi().toString())) {
                        jComboBox2.setSelectedIndex(i);
                        break;
                    }
                }
                
                // Quantidade
                jTextField1.setText(String.valueOf(registro.getQuantidade()));
                
                // Responsável
                if (registro.getResponsavel() != null) {
                    jTextField2.setText(registro.getResponsavel().getNome());
                }
                
                // Data
                if (registro.getDataMovimentacao() != null) {
                    jTextField3.setText(registro.getDataMovimentacao().format(dateFormatter));
                }
                
                // Status
                for (int i = 0; i < jComboBox3.getItemCount(); i++) {
                    if (jComboBox3.getItemAt(i).equals(registro.getStatus().toString())) {
                        jComboBox3.setSelectedIndex(i);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar dados do registro: " + e.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_editTabelaActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // Excluir Registro
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um registro para excluir!", 
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja excluir este registro?\n" +
            "Esta ação não pode ser desfeita.", 
            "Confirmar Exclusão", 
            JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                // Aqui seria necessário adicionar um método deleteRegistro no DatabaseHelper
                // Por enquanto, apenas mostra mensagem
                JOptionPane.showMessageDialog(this, 
                    "Funcionalidade de exclusão em desenvolvimento.\n" +
                    "Para o projeto acadêmico, esta função está desativada.", 
                    "Informação", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir registro: " + e.getMessage(),
                    "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // Quando clicar na tabela, carregar dados nos campos
        int row = jTable1.getSelectedRow();
        if (row >= 0) {
            try {
                int id = (int) tableModel.getValueAt(row, 0);
                Registro registro = DatabaseHelper.getRegistroById(id);
                
                if (registro != null) {
                    if (registro.getSelecionarMaterial() != null) {
                        String nomeMaterial = registro.getSelecionarMaterial().getNomeMaterial();
                        for (int i = 0; i < jComboBox1.getItemCount(); i++) {
                            if (jComboBox1.getItemAt(i).equals(nomeMaterial)) {
                                jComboBox1.setSelectedIndex(i);
                                break;
                            }
                        }
                    }
                    
                    // Tipo de registro
                    for (int i = 0; i < jComboBox2.getItemCount(); i++) {
                        if (jComboBox2.getItemAt(i).equals(registro.getTipoResgi().toString())) {
                            jComboBox2.setSelectedIndex(i);
                            break;
                        }
                    }
                    
                    // Quantidade
                    jTextField1.setText(String.valueOf(registro.getQuantidade()));
                    
                    // Responsável
                    if (registro.getResponsavel() != null) {
                        jTextField2.setText(registro.getResponsavel().getNome());
                    }
                    
                    // Data
                    if (registro.getDataMovimentacao() != null) {
                        jTextField3.setText(registro.getDataMovimentacao().format(dateFormatter));
                    }
                    
                    // Status
                    for (int i = 0; i < jComboBox3.getItemCount(); i++) {
                        if (jComboBox3.getItemAt(i).equals(registro.getStatus().toString())) {
                            jComboBox3.setSelectedIndex(i);
                            break;
                        }
                    }
                }
            } catch (Exception e) {
                // Não mostrar erro se não conseguir carregar
            }
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // Atualizar Lista
        carregarDadosNaTabela();
        // Atualizar lista de materiais no combobox
        jComboBox1.removeAllItems();
        jComboBox1.addItem("Selecione um material");
        for (String nomeMaterial : DatabaseHelper.getNomesMateriais()) {
            jComboBox1.addItem(nomeMaterial);
        }
    }//GEN-LAST:event_jButton6ActionPerformed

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
            java.util.logging.Logger.getLogger(TelaRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaRegistro().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> comboPesquisa;
    private javax.swing.JButton editTabela;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField pesquisar;
    // End of variables declaration//GEN-END:variables
}