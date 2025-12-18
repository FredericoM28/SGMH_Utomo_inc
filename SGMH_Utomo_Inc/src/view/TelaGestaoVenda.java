/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import controller.DatabaseHelper;
import model.Material;
import model.Produto;
import model.Venda;

/**
 *
 * @author Pedro
 */
public class TelaGestaoVenda extends javax.swing.JFrame {
    
    private DefaultTableModel tableModel;
    private List<Venda.ItemVenda> itensVendaAtual = new ArrayList<>();
    private double valorTotalVenda = 0.0;

    /**
     * Creates new form TelaGestaoVenda
     */
    public TelaGestaoVenda() {
        initComponents();
        inicializarComponentes();
        carregarDadosNaTabela();
    }
    
    private void inicializarComponentes() {
        // Inicializar tableModel
        tableModel = (DefaultTableModel) jTable1.getModel();
        
        // Configurar comboboxes
        configurarComboboxes();
        
        // Configurar valor padrão
        jTextField2.setText("0.00");
    }
    
    private void configurarComboboxes() {
        // Configurar ComboBox de Material
        jComboBox1.removeAllItems();
        jComboBox1.addItem("Selecione um material");
        for (String nomeMaterial : DatabaseHelper.getNomesMateriais()) {
            jComboBox1.addItem(nomeMaterial);
        }
        
        // Configurar ComboBox de Produto
        jComboBox2.removeAllItems();
        jComboBox2.addItem("Selecione um produto");
        for (String nomeProduto : DatabaseHelper.getNomesProdutos()) {
            jComboBox2.addItem(nomeProduto);
        }
        
        // Configurar ComboBox de Status
        jComboBox6.removeAllItems();
        for (Venda.StatusVenda status : Venda.StatusVenda.values()) {
            jComboBox6.addItem(status.toString());
        }
        
        // Configurar ComboBox de Método de Pagamento
        jComboBox7.removeAllItems();
        for (Venda.FormaPagamento forma : Venda.FormaPagamento.values()) {
            jComboBox7.addItem(forma.toString());
        }
        
        // Configurar ComboBox de pesquisa
        jComboBox4.removeAllItems();
        jComboBox4.addItem("Material");
        jComboBox4.addItem("Produto");
        jComboBox4.addItem("ID Venda");
        jComboBox4.addItem("Status");
        jComboBox4.addItem("Forma Pagamento");
    }
    
    private void carregarDadosNaTabela() {
        tableModel.setRowCount(0); // Limpar tabela
        List<Venda> vendas = DatabaseHelper.getAllVendas();
        
        for (Venda venda : vendas) {
            // Para simplificar, vamos mostrar apenas dados básicos
            String materialOuProduto = "N/A";
            int quantidade = 0;
            
            if (venda.getItens() != null && !venda.getItens().isEmpty()) {
                Venda.ItemVenda primeiroItem = venda.getItens().get(0);
                if (primeiroItem.getMaterial() != null) {
                    materialOuProduto = primeiroItem.getMaterial().getNomeMaterial();
                } else if (primeiroItem.getProduto() != null) {
                    materialOuProduto = primeiroItem.getProduto().getNome();
                }
                quantidade = primeiroItem.getQuantidade();
            }
            
            Object[] row = {
                venda.getIdVenda(),
                materialOuProduto,
                "Venda múltipla", // Para simplificar
                venda.getFuncionario() != null ? venda.getFuncionario().getNome() : "N/A",
                venda.getValorRecebido(),
                venda.getValorTotal(),
                venda.getFormaPagamento() != null ? venda.getFormaPagamento().toString() : "N/A",
                quantidade
            };
            tableModel.addRow(row);
        }
    }
    
    private void limparCampos() {
        jComboBox1.setSelectedIndex(0);
        jComboBox2.setSelectedIndex(0);
        jComboBox4.setSelectedIndex(0);
        jComboBox6.setSelectedIndex(0);
        jComboBox7.setSelectedIndex(0);
        jTextField1.setText("");
        jTextField2.setText("0.00");
        jTextField3.setText("");
        itensVendaAtual.clear();
        valorTotalVenda = 0.0;
        atualizarTotalVenda();
    }
    
    private void atualizarTotalVenda() {
        jTextField1.setText(String.format("%.2f", valorTotalVenda));
    }
    
    private boolean validarCamposVenda() {
        if (itensVendaAtual.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Adicione pelo menos um item à venda!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (jTextField2.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, informe o valor recebido!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            double valorRecebido = Double.parseDouble(jTextField2.getText().trim());
            if (valorRecebido < valorTotalVenda) {
                JOptionPane.showMessageDialog(this, 
                    "Valor recebido insuficiente!\n" +
                    "Total: MT$ " + String.format("%.2f", valorTotalVenda) + "\n" +
                    "Recebido: MT$ " + String.format("%.2f", valorRecebido), 
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Valor recebido deve ser um número!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    private boolean validarCamposItem() {
        if (jComboBox1.getSelectedIndex() == 0 && jComboBox2.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Selecione um material ou produto!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (jComboBox4.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma quantidade!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            int quantidade = Integer.parseInt(jComboBox4.getSelectedItem().toString());
            if (quantidade <= 0) {
                JOptionPane.showMessageDialog(this, "Quantidade deve ser maior que zero!", 
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantidade inválida!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
            return false;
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

        jComboBox5 = new javax.swing.JComboBox<>();
        jButton6 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jComboBox3 = new javax.swing.JComboBox<>();
        jTextField1 = new javax.swing.JTextField();
        jComboBox4 = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jComboBox6 = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jTextField3 = new javax.swing.JTextField();
        pesquisarVenda = new javax.swing.JButton();
        jComboBox7 = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();

        jComboBox5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jButton6.setText("jButton6");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Gestão de Vendas");

        jPanel1.setBackground(new java.awt.Color(0, 102, 204));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Gestão de Vendas de Materiais");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(237, 237, 237)
                .addComponent(jLabel1)
                .addContainerGap(306, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel1)
                .addContainerGap(19, Short.MAX_VALUE))
        ;

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        jPanel4.setBackground(new java.awt.Color(204, 204, 204));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 204), 3));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Registro de Vendas");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Material/Produto", "Tipo", "Responsável", "Valor Recebido", "Valor Total", "Método Pagamento", "Quantidade"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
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

        jLabel4.setText("Material");

        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jLabel5.setText("Produto");

        jLabel6.setText("Funcionário");

        jLabel7.setText("Quantidade");

        jLabel8.setText("Valor Total");

        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "10", "15", "20", "25", "30", "50", "100" }));

        jLabel9.setText("Valor Recebido");

        jLabel2.setText("Status");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jLabel10.setText("Faça a Venda dos materiais de qualidade para o hospital");

        jButton1.setBackground(new java.awt.Color(0, 153, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Realizar Venda");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(0, 51, 204));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Limpar Campos");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 153, 0));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Adicionar Item");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(255, 0, 0));
        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Cancelar Venda");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(255, 153, 51));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Listar Vendas");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });

        pesquisarVenda.setBackground(new java.awt.Color(0, 51, 153));
        pesquisarVenda.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        pesquisarVenda.setForeground(new java.awt.Color(255, 255, 255));
        pesquisarVenda.setText("Pesquisar");
        pesquisarVenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pesquisarVendaActionPerformed(evt);
            }
        });

        jLabel11.setText("Método Pagamento");

        jButton7.setBackground(new java.awt.Color(102, 102, 102));
        jButton7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton7.setForeground(new java.awt.Color(255, 255, 255));
        jButton7.setText("Ver Itens Atuais");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(255, 0, 0));
        jButton8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton8.setForeground(new java.awt.Color(255, 255, 255));
        jButton8.setText("Excluir Venda");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton9.setBackground(new java.awt.Color(102, 102, 102));
        jButton9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton9.setForeground(new java.awt.Color(255, 255, 255));
        jButton9.setText("Ver Estoque");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        jButton10.setBackground(new java.awt.Color(0, 102, 102));
        jButton10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton10.setForeground(new java.awt.Color(255, 255, 255));
        jButton10.setText("Calcular Troco");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(5, 5, 5)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(jLabel4)
                                                .addGap(18, 18, 18)
                                                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(30, 30, 30)
                                                .addComponent(jLabel5)
                                                .addGap(18, 18, 18)
                                                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(jLabel6)
                                                .addGap(18, 18, 18)
                                                .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(30, 30, 30)
                                                .addComponent(jLabel7)
                                                .addGap(18, 18, 18)
                                                .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(jLabel8)
                                                .addGap(18, 18, 18)
                                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(30, 30, 30)
                                                .addComponent(jLabel9)
                                                .addGap(18, 18, 18)
                                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel4Layout.createSequentialGroup()
                                                .addComponent(jLabel2)
                                                .addGap(18, 18, 18)
                                                .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(30, 30, 30)
                                                .addComponent(jLabel11)
                                                .addGap(18, 18, 18)
                                                .addComponent(jComboBox7, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(50, 50, 50)
                                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jButton10, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(pesquisarVenda)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton5)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton7)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton8))))
                        .addGap(0, 32, Short.MAX_VALUE)))
                //.addContainerGap())
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton9))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton10))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(jComboBox7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2)
                    .addComponent(jButton4))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pesquisarVenda)
                    .addComponent(jButton5)
                    .addComponent(jButton7)
                    .addComponent(jButton8))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
        String materialSelecionado = (String) jComboBox1.getSelectedItem();
        if (materialSelecionado != null && !materialSelecionado.equals("Selecione um material")) {
            // Lógica quando material é selecionado
        }
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // Adicionar Item à Venda
        if (!validarCamposItem()) {
            return;
        }
        
        try {
            int quantidade = Integer.parseInt(jComboBox4.getSelectedItem().toString());
            double precoUnitario = 0.0;
            String nomeItem = "";
            Material materialSelecionado = null;
            Produto produtoSelecionado = null;
            
            // Verificar se é material ou produto
            if (jComboBox1.getSelectedIndex() > 0) {
                // É material
                String nomeMaterial = jComboBox1.getSelectedItem().toString();
                for (Material m : DatabaseHelper.getAllMateriais()) {
                    if (m.getNomeMaterial().equals(nomeMaterial)) {
                        materialSelecionado = m;
                        precoUnitario = m.getPrecoUnitario() > 0 ? m.getPrecoUnitario() : 10.0; // Valor padrão
                        nomeItem = m.getNomeMaterial();
                        break;
                    }
                }
            } else if (jComboBox2.getSelectedIndex() > 0) {
                // É produto
                String nomeProduto = jComboBox2.getSelectedItem().toString();
                for (Produto p : DatabaseHelper.getAllProdutos()) {
                    if (p.getNome().equals(nomeProduto)) {
                        produtoSelecionado = p;
                        precoUnitario = p.getPreco() > 0 ? p.getPreco() : 15.0; // Valor padrão
                        nomeItem = p.getNome();
                        break;
                    }
                }
            }
            
            if (materialSelecionado == null && produtoSelecionado == null) {
                JOptionPane.showMessageDialog(this, "Item não encontrado!", 
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Verificar estoque se for material
            if (materialSelecionado != null && materialSelecionado.getQuantiidade() < quantidade) {
                JOptionPane.showMessageDialog(this, 
                    "Estoque insuficiente!\n" +
                    "Estoque disponível: " + materialSelecionado.getQuantiidade() + "\n" +
                    "Quantidade solicitada: " + quantidade, 
                    "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // CORREÇÃO DO BUG: Criar ItemVenda corretamente
            Venda vendaTemp = new Venda();
            Venda.ItemVenda item = vendaTemp.new ItemVenda(
                itensVendaAtual.size() + 1,
                materialSelecionado,
                produtoSelecionado,
                quantidade,
                precoUnitario,
                0.0 // desconto
            );
            
            itensVendaAtual.add(item);
            valorTotalVenda += item.getSubtotal();
            atualizarTotalVenda();
            
            JOptionPane.showMessageDialog(this, 
                "Item adicionado à venda!\n" +
                "Item: " + nomeItem + "\n" +
                "Quantidade: " + quantidade + "\n" +
                "Preço unitário: MT$ " + String.format("%.2f", precoUnitario) + "\n" +
                "Subtotal: MT$ " + String.format("%.2f", item.getSubtotal()) + "\n" +
                "Total atual: MT$ " + String.format("%.2f", valorTotalVenda), 
                "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            
            // Limpar seleção
            jComboBox1.setSelectedIndex(0);
            jComboBox2.setSelectedIndex(0);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao adicionar item: " + e.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
        pesquisarVendaActionPerformed(evt); // Pesquisar automaticamente ao pressionar Enter
    }//GEN-LAST:event_jTextField3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // Listar Vendas
        carregarDadosNaTabela();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // Realizar Venda
        if (!validarCamposVenda()) {
            return;
        }
        
        try {
            // Obter valores
            double valorRecebido = Double.parseDouble(jTextField2.getText().trim());
            double troco = valorRecebido - valorTotalVenda;
            
            // Obter status
            Venda.StatusVenda status = Venda.StatusVenda.valueOf(
                jComboBox6.getSelectedItem().toString()
            );
            
            // Obter forma de pagamento
            Venda.FormaPagamento formaPagamento = Venda.FormaPagamento.valueOf(
                jComboBox7.getSelectedItem().toString()
            );
            
            // Criar funcionário (simplificado)
            model.Funcionario funcionario = new model.Funcionario();
            funcionario.setNome("Vendedor Padrão");
            funcionario.setCargo("Vendedor");
            
            // Criar cliente (simplificado)
            model.Cliente cliente = new model.Cliente();
            cliente.setNome("Cliente Geral");
            cliente.setTipo(model.Cliente.TipoCliente.PARTICULAR);
            
            // Criar venda
            Venda novaVenda = new Venda(
                0, // ID será gerado automaticamente
                "VENDA-" + System.currentTimeMillis(), // número nota fiscal
                LocalDate.now(),
                LocalTime.now(),
                cliente,
                funcionario,
                itensVendaAtual, // lista de itens
                valorTotalVenda, // valor subtotal
                0.0, // desconto
                valorTotalVenda, // valor total
                valorRecebido,
                troco,
                formaPagamento,
                status,
                "Venda realizada via sistema"
            );
            
            // Atualizar estoque dos materiais vendidos
            for (Venda.ItemVenda item : itensVendaAtual) {
                if (item.getMaterial() != null) {
                    Material material = item.getMaterial();
                    if (material.getQuantiidade() >= item.getQuantidade()) {
                        material.setQuantiidade(material.getQuantiidade() - item.getQuantidade());
                        DatabaseHelper.updateMaterial(material);
                    }
                }
            }
            
            // Adicionar venda ao banco de dados
            DatabaseHelper.addVenda(novaVenda);
            
            // Mostrar resumo da venda
            StringBuilder resumo = new StringBuilder();
            resumo.append("=== VENDA REALIZADA COM SUCESSO ===\n\n");
            resumo.append("Número: ").append(novaVenda.getNumeroNotaFiscal()).append("\n");
            resumo.append("Data: ").append(novaVenda.getDataVenda()).append("\n");
            resumo.append("Hora: ").append(novaVenda.getHoraVenda()).append("\n");
            resumo.append("Itens vendidos: ").append(itensVendaAtual.size()).append("\n");
            resumo.append("Valor total: MT$ ").append(String.format("%.2f", valorTotalVenda)).append("\n");
            resumo.append("Valor recebido: MT$ ").append(String.format("%.2f", valorRecebido)).append("\n");
            resumo.append("Troco: MT$ ").append(String.format("%.2f", troco)).append("\n");
            resumo.append("Forma de pagamento: ").append(formaPagamento).append("\n");
            resumo.append("Status: ").append(status).append("\n");
            
            JOptionPane.showMessageDialog(this, resumo.toString(), 
                "Venda Realizada", JOptionPane.INFORMATION_MESSAGE);
            
            // Limpar campos e recarregar dados
            limparCampos();
            carregarDadosNaTabela();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao realizar venda: " + e.getMessage(),
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // Limpar Campos
        limparCampos();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void pesquisarVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pesquisarVendaActionPerformed
        // Pesquisar Vendas
        String criterio = jComboBox3.getSelectedItem() != null ? 
            jComboBox3.getSelectedItem().toString() : "Material";
        String termo = jTextField3.getText().trim();
        
        if (termo.isEmpty()) {
            carregarDadosNaTabela();
            return;
        }
        
        tableModel.setRowCount(0);
        List<Venda> todasVendas = DatabaseHelper.getAllVendas();
        List<Venda> resultados = new ArrayList<>();
        
        for (Venda venda : todasVendas) {
            boolean encontrou = false;
            
            switch (criterio) {
                case "Material":
                    if (venda.getItens() != null) {
                        for (Venda.ItemVenda item : venda.getItens()) {
                            if (item.getMaterial() != null && 
                                item.getMaterial().getNomeMaterial().toLowerCase().contains(termo.toLowerCase())) {
                                encontrou = true;
                                break;
                            }
                        }
                    }
                    break;
                case "Produto":
                    if (venda.getItens() != null) {
                        for (Venda.ItemVenda item : venda.getItens()) {
                            if (item.getProduto() != null && 
                                item.getProduto().getNome().toLowerCase().contains(termo.toLowerCase())) {
                                encontrou = true;
                                break;
                            }
                        }
                    }
                    break;
                case "ID Venda":
                    try {
                        int id = Integer.parseInt(termo);
                        if (venda.getIdVenda() == id) {
                            encontrou = true;
                        }
                    } catch (NumberFormatException e) {
                        // Ignorar
                    }
                    break;
                case "Status":
                    if (venda.getStatusVenda().toString().toLowerCase().contains(termo.toLowerCase())) {
                        encontrou = true;
                    }
                    break;
                case "Forma Pagamento":
                    if (venda.getFormaPagamento() != null && 
                        venda.getFormaPagamento().toString().toLowerCase().contains(termo.toLowerCase())) {
                        encontrou = true;
                    }
                    break;
            }
            
            if (encontrou) {
                resultados.add(venda);
            }
        }
        
        for (Venda venda : resultados) {
            String materialOuProduto = "N/A";
            int quantidade = 0;
            
            if (venda.getItens() != null && !venda.getItens().isEmpty()) {
                Venda.ItemVenda primeiroItem = venda.getItens().get(0);
                if (primeiroItem.getMaterial() != null) {
                    materialOuProduto = primeiroItem.getMaterial().getNomeMaterial();
                } else if (primeiroItem.getProduto() != null) {
                    materialOuProduto = primeiroItem.getProduto().getNome();
                }
                quantidade = primeiroItem.getQuantidade();
            }
            
            Object[] row = {
                venda.getIdVenda(),
                materialOuProduto,
                "Venda múltipla",
                venda.getFuncionario() != null ? venda.getFuncionario().getNome() : "N/A",
                venda.getValorRecebido(),
                venda.getValorTotal(),
                venda.getFormaPagamento() != null ? venda.getFormaPagamento().toString() : "N/A",
                quantidade
            };
            tableModel.addRow(row);
        }
        
        if (resultados.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhuma venda encontrada!", 
                "Informação", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_pesquisarVendaActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // Ver Itens Atuais
        if (itensVendaAtual.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum item adicionado à venda atual.", 
                "Informação", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder itensInfo = new StringBuilder();
        itensInfo.append("=== ITENS DA VENDA ATUAL ===\n\n");
        
        for (int i = 0; i < itensVendaAtual.size(); i++) {
            Venda.ItemVenda item = itensVendaAtual.get(i);
            String nomeItem = item.getMaterial() != null ? 
                item.getMaterial().getNomeMaterial() : 
                item.getProduto().getNome();
            
            itensInfo.append(String.format("Item %d:\n", i + 1));
            itensInfo.append(String.format("  Nome: %s\n", nomeItem));
            itensInfo.append(String.format("  Quantidade: %d\n", item.getQuantidade()));
            itensInfo.append(String.format("  Preço unitário: MT$ %.2f\n", item.getPrecoUnitario()));
            itensInfo.append(String.format("  Subtotal: MT$ %.2f\n", item.getSubtotal()));
            itensInfo.append("--------------------------------\n");
        }
        
        itensInfo.append(String.format("\nTOTAL DA VENDA: MT$ %.2f", valorTotalVenda));
        
        JOptionPane.showMessageDialog(this, itensInfo.toString(), 
            "Itens da Venda Atual", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // Excluir Venda
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma venda para excluir!", 
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja excluir esta venda?\n" +
            "Esta ação não pode ser desfeita.", 
            "Confirmar Exclusão", 
            JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, 
                "Funcionalidade de exclusão em desenvolvimento.\n" +
                "Para o projeto acadêmico, esta função está desativada.", 
                "Informação", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        // Ver Estoque
        StringBuilder estoqueInfo = new StringBuilder();
        estoqueInfo.append("=== ESTOQUE DISPONÍVEL ===\n\n");
        
        List<Material> materiais = DatabaseHelper.getAllMateriais();
        if (materiais.isEmpty()) {
            estoqueInfo.append("Nenhum material cadastrado.\n");
        } else {
            for (Material material : materiais) {
                estoqueInfo.append(String.format("Material: %s\n", material.getNomeMaterial()));
                estoqueInfo.append(String.format("  Código: %d\n", material.getCodigo()));
                estoqueInfo.append(String.format("  Quantidade: %d %s\n", 
                    material.getQuantiidade(), 
                    material.getUnidadeMedida() != null ? material.getUnidadeMedida() : "unid."));
                estoqueInfo.append(String.format("  Preço: MT$ %.2f\n", material.getPrecoUnitario()));
                estoqueInfo.append("--------------------------------\n");
            }
        }
        
        List<Produto> produtos = DatabaseHelper.getAllProdutos();
        if (!produtos.isEmpty()) {
            estoqueInfo.append("\n=== PRODUTOS DISPONÍVEIS ===\n\n");
            for (Produto produto : produtos) {
                estoqueInfo.append(String.format("Produto: %s\n", produto.getNome()));
                estoqueInfo.append(String.format("  Código: %d\n", produto.getIdProduto()));
                estoqueInfo.append(String.format("  Estoque: %d %s\n", 
                    produto.getQuantidadeEstoque(), 
                    produto.getUnidadeMedida() != null ? produto.getUnidadeMedida() : "unid."));
                estoqueInfo.append(String.format("  Preço venda: R$ %.2f\n", produto.getPreco()));
                estoqueInfo.append("--------------------------------\n");
            }
        }
        
        JOptionPane.showMessageDialog(this, estoqueInfo.toString(), 
            "Estoque Disponível", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        // Calcular Troco
        try {
            if (valorTotalVenda <= 0) {
                JOptionPane.showMessageDialog(this, "Adicione itens à venda primeiro!", 
                    "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String valorRecebidoStr = JOptionPane.showInputDialog(this, 
                "Informe o valor recebido:\n" +
                "Total da venda: MT$ " + String.format("%.2f", valorTotalVenda),
                "Calcular Troco", JOptionPane.QUESTION_MESSAGE);
            
            if (valorRecebidoStr != null && !valorRecebidoStr.trim().isEmpty()) {
                double valorRecebido = Double.parseDouble(valorRecebidoStr.trim());
                double troco = valorRecebido - valorTotalVenda;
                
                if (troco < 0) {
                    JOptionPane.showMessageDialog(this, 
                        "Valor insuficiente!\n" +
                        "Faltam: MT$ " + String.format("%.2f", Math.abs(troco)), 
                        "Erro", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "=== CÁLCULO DO TROCO ===\n\n" +
                        "Total da venda: MT$ " + String.format("%.2f", valorTotalVenda) + "\n" +
                        "Valor recebido: MT$ " + String.format("%.2f", valorRecebido) + "\n" +
                        "Troco: MT$ " + String.format("%.2f", troco), 
                        "Troco Calculado", JOptionPane.INFORMATION_MESSAGE);
                    
                    // Preencher automaticamente o campo de valor recebido
                    jTextField2.setText(String.format("%.2f", valorRecebido));
                }
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Valor inválido!", 
                "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // Cancelar Venda
        if (itensVendaAtual.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Não há venda em andamento para cancelar.", 
                "Informação", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Tem certeza que deseja cancelar a venda atual?\n" +
            "Todos os itens adicionados serão removidos.", 
            "Cancelar Venda", 
            JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            itensVendaAtual.clear();
            valorTotalVenda = 0.0;
            atualizarTotalVenda();
            JOptionPane.showMessageDialog(this, "Venda cancelada com sucesso!", 
                "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        // TODO add your handling code here:
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow >= 0) {
            // Carregar dados da venda selecionada
            Object id = tableModel.getValueAt(selectedRow, 0);
            // Implementar lógica de carregamento
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        // TODO add your handling code here:
        String produtoSelecionado = (String) jComboBox2.getSelectedItem();
        if (produtoSelecionado != null && !produtoSelecionado.equals("Selecione um produto")) {
            // Lógica quando produto é selecionado
        }
    }//GEN-LAST:event_jComboBox2ActionPerformed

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
            java.util.logging.Logger.getLogger(TelaGestaoVenda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaGestaoVenda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaGestaoVenda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaGestaoVenda.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaGestaoVenda().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private javax.swing.JComboBox<String> jComboBox4;
    private javax.swing.JComboBox<String> jComboBox5;
    private javax.swing.JComboBox<String> jComboBox6;
    private javax.swing.JComboBox<String> jComboBox7;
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
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JButton pesquisarVenda;
    // End of variables declaration//GEN-END:variables
}