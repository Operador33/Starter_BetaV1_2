/*     */ package VIEW;
/*     */ import com.itextpdf.text.Document;
/*     */ import com.itextpdf.text.DocumentException;
/*     */ import com.itextpdf.text.Element;
/*     */ import com.itextpdf.text.Image;
/*     */ import com.itextpdf.text.Paragraph;
/*     */ import com.itextpdf.text.pdf.PdfPTable;
/*     */ import java.awt.Color;
/*     */ import java.awt.Font;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.KeyEvent;
/*     */ import java.awt.event.MouseAdapter;
/*     */ import java.awt.event.MouseEvent;
/*     */ import java.beans.PropertyChangeEvent;
/*     */ import java.beans.PropertyChangeListener;
/*     */ import java.sql.SQLException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.Random;
/*     */ import javax.swing.BorderFactory;
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.ImageIcon;
/*     */ import javax.swing.JComboBox;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JMenu;
/*     */ import javax.swing.JMenuBar;
/*     */ import javax.swing.JOptionPane;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JTable;
/*     */ import javax.swing.JTextArea;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.LayoutStyle;
/*     */ 
/*     */ public class TelaLocCarSocio extends JInternalFrame {
/*  36 */   Connection conexao = null;
/*  37 */   PreparedStatement pst = null;
/*  38 */   ResultSet rs = null; private JComboBox<String> cbbPagamento; private JComboBox<String> cbbVeiculo; private JLabel jLabel1; private JLabel jLabel2; private JMenu jMenu1; private JMenu jMenu2; private JMenu jMenu3; private JMenu jMenu4; private JMenuBar jMenuBar1; private JPanel jPanel1; private JScrollPane jScrollPane1; private JScrollPane jScrollPane2; private JTable tblClientes; private JTextField txtNome; private JTextField txtNtitulo; private JTextArea txtObs; private JFormattedTextField txtValor;
/*     */   
/*     */   public TelaLocCarSocio() {
/*  41 */     initComponents();
/*  42 */     this.conexao = ModuloConexao.conector();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void initComponents() {
/*  54 */     this.jPanel1 = new JPanel();
/*  55 */     this.cbbVeiculo = new JComboBox<>();
/*  56 */     this.cbbPagamento = new JComboBox<>();
/*  57 */     this.jScrollPane1 = new JScrollPane();
/*  58 */     this.txtObs = new JTextArea();
/*  59 */     this.txtValor = new JFormattedTextField();
/*  60 */     this.txtNtitulo = new JTextField();
/*  61 */     this.txtNome = new JTextField();
/*  62 */     this.jScrollPane2 = new JScrollPane();
/*  63 */     this.tblClientes = new JTable();
/*  64 */     this.jLabel1 = new JLabel();
/*  65 */     this.jLabel2 = new JLabel();
/*  66 */     this.jMenuBar1 = new JMenuBar();
/*  67 */     this.jMenu1 = new JMenu();
/*  68 */     this.jMenu2 = new JMenu();
/*  69 */     this.jMenu3 = new JMenu();
/*  70 */     this.jMenu4 = new JMenu();
/*     */     
/*  72 */     setClosable(true);
/*  73 */     setTitle("ALUGUEL DE GOLF CART PARA ASSOCIADO");
/*     */     
/*  75 */     this.jPanel1.setBorder(BorderFactory.createTitledBorder(null, "ALUGUEL DE VEÍCULO ELÉTRICO PARA SÓCIO", 0, 0, new Font("Consolas", 1, 18), new Color(0, 153, 51)));
/*     */     
/*  77 */     this.cbbVeiculo.setFont(new Font("Arial", 1, 12));
/*  78 */     this.cbbVeiculo.setModel(new DefaultComboBoxModel<>(new String[] { "GOLF CART 2 LUGARES (09 BURACOS)", "GOLF CART 2 LUGARES (18 BURACOS)", "GOLF CART 2 LUGARES (36 BURACOS)", "GOLF CART 4 LUGARES (09 BURACOS)", "GOLF CART 4 LUGARES (18 BURACOS)", "GOLF CART 4 LUGARES (36 BURACOS)", "TRICICULO (09 BURACOS)", "TRICICULO (18 BURACOS)", "TRICICULO (36 BURACOS)", "ESCOOTER ELÉTRICA (09 BURACOS)", "ESCOOTER ELÉTRICA (18 BURACOS)", "ESCOOTER ELÉTRICA (36 BURACOS)" }));
/*  79 */     this.cbbVeiculo.setBorder(BorderFactory.createTitledBorder(null, "TIPO DE VEÍCULO", 0, 0, new Font("Arial", 1, 14)));
/*  80 */     this.cbbVeiculo.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  82 */             TelaLocCarSocio.this.cbbVeiculoActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  86 */     this.cbbPagamento.setFont(new Font("Arial", 1, 12));
/*  87 */     this.cbbPagamento.setModel(new DefaultComboBoxModel<>(new String[] { "LAÇAR NA MENSALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO  (MASTERCARD)", "CARTÃO DE DÉBITO   (VISA)", "CARTÃO DE DÉBITO   (OUTROS)", "DINHEIRO" }));
/*  88 */     this.cbbPagamento.setBorder(BorderFactory.createTitledBorder(null, "FORMA DE PAGAMENTO", 0, 0, new Font("Arial", 1, 14)));
/*  89 */     this.cbbPagamento.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  91 */             TelaLocCarSocio.this.cbbPagamentoActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  95 */     this.txtObs.setColumns(20);
/*  96 */     this.txtObs.setRows(5);
/*  97 */     this.txtObs.setBorder(BorderFactory.createTitledBorder(null, "OBSERVAÇÕES", 0, 0, new Font("Arial", 1, 14)));
/*  98 */     this.jScrollPane1.setViewportView(this.txtObs);
/*     */     
/* 100 */     this.txtValor.setBorder(BorderFactory.createTitledBorder(null, "VALOR R$", 0, 0, new Font("Arial", 1, 14)));
/* 101 */     this.txtValor.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(new DecimalFormat("#,##0.00"))));
/* 102 */     this.txtValor.setHorizontalAlignment(2);
/* 103 */     this.txtValor.setFont(new Font("Arial", 1, 12));
/*     */     
/* 105 */     this.txtNtitulo.setFont(new Font("Arial", 1, 12));
/* 106 */     this.txtNtitulo.setBorder(BorderFactory.createTitledBorder(null, "Nº TITULO", 0, 0, new Font("Arial", 1, 14)));
/*     */     
/* 108 */     this.txtNome.setFont(new Font("Arial", 1, 12));
/* 109 */     this.txtNome.setBorder(BorderFactory.createTitledBorder(null, "NOME DO ASOCIADO", 0, 0, new Font("Arial", 1, 14)));
/* 110 */     this.txtNome.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 112 */             TelaLocCarSocio.this.txtNomeActionPerformed(evt);
/*     */           }
/*     */         });
/* 115 */     this.txtNome.addKeyListener(new KeyAdapter() {
/*     */           public void keyReleased(KeyEvent evt) {
/* 117 */             TelaLocCarSocio.this.txtNomeKeyReleased(evt);
/*     */           }
/*     */         });
/*     */     
/* 121 */     GroupLayout jPanel1Layout = new GroupLayout(this.jPanel1);
/* 122 */     this.jPanel1.setLayout(jPanel1Layout);
/* 123 */     jPanel1Layout.setHorizontalGroup(jPanel1Layout
/* 124 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 125 */         .addGroup(jPanel1Layout.createSequentialGroup()
/* 126 */           .addGap(6, 6, 6)
/* 127 */           .addComponent(this.txtNtitulo, -2, 105, -2)
/* 128 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 129 */           .addComponent(this.txtNome, -2, 243, -2)
/* 130 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 131 */           .addComponent(this.cbbVeiculo, -2, 247, -2)
/* 132 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 133 */           .addComponent(this.cbbPagamento, -2, 210, -2)
/* 134 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 135 */           .addComponent(this.txtValor, -1, 108, 32767)
/* 136 */           .addContainerGap())
/* 137 */         .addComponent(this.jScrollPane1));
/*     */     
/* 139 */     jPanel1Layout.setVerticalGroup(jPanel1Layout
/* 140 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 141 */         .addGroup(jPanel1Layout.createSequentialGroup()
/* 142 */           .addContainerGap(-1, 32767)
/* 143 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE, false)
/* 144 */             .addComponent(this.txtValor)
/* 145 */             .addComponent(this.cbbPagamento)
/* 146 */             .addComponent(this.cbbVeiculo)
/* 147 */             .addComponent(this.txtNome)
/* 148 */             .addComponent(this.txtNtitulo))
/* 149 */           .addGap(20, 20, 20)
/* 150 */           .addComponent(this.jScrollPane1, -2, 98, -2)));
/*     */ 
/*     */     
/* 153 */     this.tblClientes.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6" }));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 166 */     this.jScrollPane2.setViewportView(this.tblClientes);
/*     */     
/* 168 */     this.jLabel1.setFont(new Font("Arial", 1, 36));
/* 169 */     this.jLabel1.setForeground(new Color(102, 204, 0));
/* 170 */     this.jLabel1.setBorder(BorderFactory.createTitledBorder(null, "DATA", 0, 0, new Font("Arial", 1, 14)));
/* 171 */     this.jLabel1.addPropertyChangeListener(new PropertyChangeListener() {
/*     */           public void propertyChange(PropertyChangeEvent evt) {
/* 173 */             TelaLocCarSocio.this.jLabel1PropertyChange(evt);
/*     */           }
/*     */         });
/*     */     
/* 177 */     this.jLabel2.setFont(new Font("Arial", 1, 36));
/* 178 */     this.jLabel2.setForeground(new Color(0, 204, 0));
/* 179 */     this.jLabel2.setBorder(BorderFactory.createTitledBorder(null, "HORA ATUAL", 0, 0, new Font("Arial", 1, 12)));
/* 180 */     this.jLabel2.addPropertyChangeListener(new PropertyChangeListener() {
/*     */           public void propertyChange(PropertyChangeEvent evt) {
/* 182 */             TelaLocCarSocio.this.jLabel2PropertyChange(evt);
/*     */           }
/*     */         });
/*     */     
/* 186 */     this.jMenu1.setIcon(new ImageIcon(getClass().getResource("/VIEW/ico-golf-cart.png")));
/* 187 */     this.jMenu1.setText("LANÇAR     ");
/* 188 */     this.jMenu1.setFont(new Font("Arial", 1, 18));
/* 189 */     this.jMenu1.addMouseListener(new MouseAdapter() {
/*     */           public void mouseClicked(MouseEvent evt) {
/* 191 */             TelaLocCarSocio.this.jMenu1MouseClicked(evt);
/*     */           }
/*     */         });
/* 194 */     this.jMenuBar1.add(this.jMenu1);
/*     */     
/* 196 */     this.jMenu2.setIcon(new ImageIcon(getClass().getResource("/VIEW/car.png")));
/* 197 */     this.jMenu2.setText("PESQUISAR");
/* 198 */     this.jMenu2.setFont(new Font("Arial", 1, 18));
/* 199 */     this.jMenu2.addMouseListener(new MouseAdapter() {
/*     */           public void mouseClicked(MouseEvent evt) {
/* 201 */             TelaLocCarSocio.this.jMenu2MouseClicked(evt);
/*     */           }
/*     */         });
/* 204 */     this.jMenuBar1.add(this.jMenu2);
/*     */     
/* 206 */     this.jMenu3.setIcon(new ImageIcon(getClass().getResource("/VIEW/broom.png")));
/* 207 */     this.jMenu3.setText("LIMPAR    ");
/* 208 */     this.jMenu3.setFont(new Font("Arial", 1, 18));
/* 209 */     this.jMenu3.addMouseListener(new MouseAdapter() {
/*     */           public void mouseClicked(MouseEvent evt) {
/* 211 */             TelaLocCarSocio.this.jMenu3MouseClicked(evt);
/*     */           }
/*     */         });
/* 214 */     this.jMenuBar1.add(this.jMenu3);
/*     */     
/* 216 */     this.jMenu4.setIcon(new ImageIcon(getClass().getResource("/VIEW/imprimir.png")));
/* 217 */     this.jMenu4.setText("RECIBO");
/* 218 */     this.jMenu4.setFont(new Font("Arial", 1, 18));
/* 219 */     this.jMenu4.addMouseListener(new MouseAdapter() {
/*     */           public void mouseClicked(MouseEvent evt) {
/* 221 */             TelaLocCarSocio.this.jMenu4MouseClicked(evt);
/*     */           }
/*     */         });
/* 224 */     this.jMenu4.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 226 */             TelaLocCarSocio.this.jMenu4ActionPerformed(evt);
/*     */           }
/*     */         });
/* 229 */     this.jMenuBar1.add(this.jMenu4);
/*     */     
/* 231 */     setJMenuBar(this.jMenuBar1);
/*     */     
/* 233 */     GroupLayout layout = new GroupLayout(getContentPane());
/* 234 */     getContentPane().setLayout(layout);
/* 235 */     layout.setHorizontalGroup(layout
/* 236 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 237 */         .addGroup(layout.createSequentialGroup()
/* 238 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 239 */             .addComponent(this.jScrollPane2)
/* 240 */             .addComponent(this.jPanel1, -1, -1, 32767)
/* 241 */             .addGroup(layout.createSequentialGroup()
/* 242 */               .addContainerGap()
/* 243 */               .addComponent(this.jLabel1, -2, 447, -2)
/* 244 */               .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 245 */               .addComponent(this.jLabel2, -1, -1, 32767)))
/* 246 */           .addContainerGap()));
/*     */     
/* 248 */     layout.setVerticalGroup(layout
/* 249 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 250 */         .addGroup(layout.createSequentialGroup()
/* 251 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 252 */             .addComponent(this.jLabel1, -1, 105, 32767)
/* 253 */             .addComponent(this.jLabel2, -1, -1, 32767))
/* 254 */           .addGap(13, 13, 13)
/* 255 */           .addComponent(this.jPanel1, -2, -1, -2)
/* 256 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 257 */           .addComponent(this.jScrollPane2, -2, 271, -2)
/* 258 */           .addGap(0, 0, 32767)));
/*     */ 
/*     */     
/* 261 */     pack();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtNomeActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */   
/*     */   private void txtNomeKeyReleased(KeyEvent evt) {
/* 270 */     pesquisar_clientes();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void cbbVeiculoActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */ 
/*     */   
/*     */   private void cbbPagamentoActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */   
/*     */   private void jMenu1MouseClicked(MouseEvent evt) {
/* 283 */     cadastrar();
/* 284 */     gerarRecibo();
/*     */   }
/*     */   
/*     */   private void jMenu2MouseClicked(MouseEvent evt) {
/* 288 */     consultar();
/*     */   }
/*     */   
/*     */   private void jMenu3MouseClicked(MouseEvent evt) {
/* 292 */     LimpaCampo();
/*     */   }
/*     */   
/*     */   private void jMenu4MouseClicked(MouseEvent evt) {
/* 296 */     gerarRecibo();
/*     */   }
/*     */   
/*     */   private void jLabel1PropertyChange(PropertyChangeEvent evt) {
/* 300 */     Date dhata = new Date();
/*     */     
/* 302 */     SimpleDateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");
/* 303 */     String dataFormatada = formatar.format(dhata);
/* 304 */     this.jLabel1.setText(dataFormatada);
/*     */   }
/*     */ 
/*     */   
/*     */   private void jLabel2PropertyChange(PropertyChangeEvent evt) {
/* 309 */     Date hora = new Date();
/* 310 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 311 */     String horaFormatada = formata.format(hora);
/* 312 */     this.jLabel2.setText(horaFormatada);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void jMenu4ActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void cadastrar() {
/* 342 */     String sql = "INSERT INTO loc_associado(TITULO, NOME,VEICULO,PAGAMENTO,VALOR,DATA,OBSERVACAO) VALUES (?,?,?,?,?,?,?)";
/*     */ 
/*     */     
/*     */     try {
/* 346 */       this.pst = this.conexao.prepareStatement(sql);
/* 347 */       this.pst.setString(1, this.txtNtitulo.getText());
/* 348 */       this.pst.setString(2, this.txtNome.getText());
/* 349 */       this.pst.setString(3, this.cbbVeiculo.getSelectedItem().toString());
/* 350 */       this.pst.setString(4, this.cbbPagamento.getSelectedItem().toString());
/* 351 */       this.pst.setString(5, this.txtValor.getText());
/* 352 */       this.pst.setString(6, this.jLabel1.getText());
/* 353 */       this.pst.setString(7, this.txtObs.getText());
/* 354 */       System.out.println(this.pst);
/*     */       
/* 356 */       String NmArquivo = this.txtNome.getText();
/*     */       
/* 358 */       int resultado = this.pst.executeUpdate();
/* 359 */       if (resultado == 1) {
/* 360 */         JOptionPane.showMessageDialog(null, "ALUGUEL DE GOLF CART REGISTRADO :" + NmArquivo);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 365 */         JOptionPane.showMessageDialog(null, "ALUGUEL DE GOLF CART NÃO PODE SER REGISTRADO");
/*     */       } 
/* 367 */     } catch (SQLException e) {
/* 368 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void consultar() {
/* 373 */     String sql = "SELECT * FROM loc_associado WHERE TITULO=?";
/*     */     
/*     */     try {
/* 376 */       this.pst = this.conexao.prepareStatement(sql);
/* 377 */       this.pst.setString(1, this.txtNtitulo.getText());
/*     */       
/* 379 */       this.rs = this.pst.executeQuery();
/*     */       
/* 381 */       if (this.rs.next()) {
/* 382 */         this.txtNome.setText(this.rs.getString("NOME"));
/* 383 */         this.cbbVeiculo.setSelectedItem(this.rs.getString("VEICULO"));
/* 384 */         this.cbbPagamento.setSelectedItem(this.rs.getString("PAGAMENTO"));
/* 385 */         this.txtValor.setText(this.rs.getString("VALOR"));
/* 386 */         this.jLabel1.setText(this.rs.getString("DATA"));
/* 387 */         this.txtObs.setText(this.rs.getString("OBSERVACAO"));
/*     */       } else {
/* 389 */         JOptionPane.showMessageDialog(null, "Não encontrado");
/*     */       } 
/* 391 */     } catch (SQLException e) {
/* 392 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void gerarRecibo() {
/* 401 */     Document documentoPDF = new Document();
/* 402 */     String NmArquivo = this.txtNome.getText();
/*     */ 
/*     */     
/* 405 */     int N1 = 1 + (int)(Math.random() * 9999.0D);
/*     */     
/* 407 */     Random N2 = new Random();
/* 408 */     int numero = 1 + N2.nextInt(100);
/*     */     
/* 410 */     Date dhata = new Date();
/* 411 */     Date hora = new Date();
/* 412 */     SimpleDateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");
/* 413 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm:ss");
/* 414 */     String dataFormatada = formatar.format(dhata);
/* 415 */     String horaFormatada = formata.format(hora);
/*     */ 
/*     */ 
/*     */     
/* 419 */     double Nrecibo = N2.nextExponential();
/* 420 */     Object Veiculo = this.cbbVeiculo.getSelectedItem();
/* 421 */     Object Pagamento = this.cbbPagamento.getSelectedItem();
/* 422 */     String Valor = this.txtValor.getText();
/* 423 */     String Observacao = this.txtObs.getText();
/* 424 */     String Data = this.jLabel1.getText();
/* 425 */     String Nome = this.txtNome.getText();
/* 426 */     String Titulo = this.txtNtitulo.getText();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 432 */       PdfWriter.getInstance(documentoPDF, new FileOutputStream("C:\\Users\\operador\\Desktop\\GOLF_CART-" + NmArquivo + ".pdf"));
/*     */ 
/*     */ 
/*     */       
/* 436 */       documentoPDF.open();
/*     */ 
/*     */       
/* 439 */       documentoPDF.setPageSize(PageSize.A4);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 450 */       Image imagem1 = Image.getInstance("C:\\Users\\operador\\Documents\\NetBeansProjects\\Starter_BetaV1\\imagens\\golf-cart-regra.png");
/* 451 */       Image imagem2 = Image.getInstance("C:\\Users\\operador\\Documents\\NetBeansProjects\\Starter_BetaV1\\imagens\\golf-cart-fita.png");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 456 */       imagem1.scaleToFit(500.0F, 196.0F);
/* 457 */       imagem2.scaleToFit(500.0F, 196.0F);
/*     */       
/* 459 */       PdfPTable tbl0 = new PdfPTable(1);
/* 460 */       tbl0.setWidthPercentage(100.0F);
/* 461 */       tbl0.addCell(imagem1);
/* 462 */       documentoPDF.add((Element)tbl0);
/*     */       
/* 464 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */       
/* 466 */       PdfPTable tbl1 = new PdfPTable(1);
/* 467 */       tbl1.setWidthPercentage(100.0F);
/*     */       
/* 469 */       tbl1.addCell("   Nome : " + Nome);
/*     */ 
/*     */       
/* 472 */       documentoPDF.add((Element)tbl1);
/*     */ 
/*     */       
/* 475 */       PdfPTable tbl2 = new PdfPTable(1);
/* 476 */       tbl2.setWidthPercentage(100.0F);
/* 477 */       tbl2.addCell("   Veículo :   " + Veiculo);
/* 478 */       documentoPDF.add((Element)tbl2);
/*     */ 
/*     */       
/* 481 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 484 */       PdfPTable tbl12 = new PdfPTable(1);
/* 485 */       tbl12.setWidthPercentage(100.0F);
/* 486 */       tbl12.addCell("   Forma de pagamento:   " + Pagamento);
/* 487 */       documentoPDF.add((Element)tbl12);
/*     */       
/* 489 */       PdfPTable tbl3 = new PdfPTable(3);
/* 490 */       tbl3.setWidthPercentage(100.0F);
/*     */       
/* 492 */       tbl3.addCell("   Valor     R$" + Valor);
/* 493 */       tbl3.addCell("      " + dataFormatada + " - " + horaFormatada);
/* 494 */       tbl3.addCell(" Nº - " + Nrecibo);
/*     */       
/* 496 */       documentoPDF.add((Element)tbl3);
/*     */       
/* 498 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 501 */       documentoPDF.add((Element)new Paragraph("                                                                 Observações"));
/*     */       
/* 503 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 506 */       PdfPTable tbl6 = new PdfPTable(1);
/* 507 */       tbl6.setWidthPercentage(100.0F);
/* 508 */       tbl6.addCell("                                                        " + Observacao);
/* 509 */       documentoPDF.add((Element)tbl6);
/*     */       
/* 511 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */       
/* 513 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 516 */       documentoPDF.add((Element)new Paragraph(" (Starter)Ass: ................................................................................................................................."));
/*     */       
/* 518 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 521 */       documentoPDF.add((Element)new Paragraph(" --------------------------------------------------------------------------------------------------------------------------------"));
/* 522 */       documentoPDF.add((Element)new Paragraph(" --------------------------------------------------------------------------------------------------------------------------------"));
/*     */       
/* 524 */       PdfPTable tbl19 = new PdfPTable(1);
/* 525 */       tbl19.setWidthPercentage(100.0F);
/* 526 */       tbl19.addCell(imagem2);
/* 527 */       documentoPDF.add((Element)tbl19);
/*     */       
/* 529 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 532 */       PdfPTable tbl14 = new PdfPTable(2);
/* 533 */       tbl14.setWidthPercentage(100.0F);
/* 534 */       tbl14.addCell("   Nome : " + Nome);
/* 535 */       tbl14.addCell("   Nº Titulo : " + Titulo);
/*     */       
/* 537 */       documentoPDF.add((Element)tbl14);
/*     */       
/* 539 */       PdfPTable tbl15 = new PdfPTable(1);
/* 540 */       tbl15.setWidthPercentage(100.0F);
/* 541 */       tbl15.addCell("   Pagamento: " + Pagamento);
/* 542 */       documentoPDF.add((Element)tbl15);
/*     */ 
/*     */       
/* 545 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 548 */       PdfPTable tbl17 = new PdfPTable(2);
/* 549 */       tbl17.setWidthPercentage(100.0F);
/* 550 */       tbl17.addCell("        Valor  R$" + Valor);
/* 551 */       tbl17.addCell("        " + dataFormatada + " - " + horaFormatada);
/* 552 */       documentoPDF.add((Element)tbl17);
/*     */       
/* 554 */       PdfPTable tbl18 = new PdfPTable(1);
/* 555 */       tbl18.setWidthPercentage(100.0F);
/* 556 */       tbl18.addCell("        Nº Recibo -" + Nrecibo);
/* 557 */       documentoPDF.add((Element)tbl18);
/*     */       
/* 559 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 562 */       documentoPDF.add((Element)new Paragraph("                                                                 Observações"));
/*     */       
/* 564 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 567 */       PdfPTable tbl8 = new PdfPTable(1);
/* 568 */       tbl8.setWidthPercentage(100.0F);
/* 569 */       tbl8.addCell("                                                    " + Observacao);
/* 570 */       documentoPDF.add((Element)tbl8);
/*     */ 
/*     */       
/* 573 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 576 */       documentoPDF.add((Element)new Paragraph(" (Associado)Ass: ................................................................................................................................."));
/*     */       
/* 578 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 583 */       this.txtNtitulo.setText("");
/* 584 */       this.txtNome.setText((String)null);
/* 585 */       this.cbbVeiculo.setSelectedItem((Object)null);
/* 586 */       this.cbbPagamento.setSelectedItem((Object)null);
/* 587 */       this.txtValor.setText((String)null);
/*     */       
/* 589 */       this.txtObs.setText((String)null);
/*     */     
/*     */     }
/* 592 */     catch (DocumentException de) {
/* 593 */       de.printStackTrace();
/*     */     }
/* 595 */     catch (IOException ioe) {
/* 596 */       ioe.printStackTrace();
/*     */     } finally {
/* 598 */       JOptionPane.showInternalMessageDialog(null, "Recibo salvo como: " + Nrecibo + "GOLF_CART", "ATENÇÃO", 0);
/* 599 */       JOptionPane.showInternalMessageDialog(null, "NÚMERO DO RECIBO: " + Nrecibo, "Favor imprimir e assinar o recibo", 0);
/* 600 */       documentoPDF.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void pesquisar_clientes() {
/* 606 */     String sql = "SELECT Nome,Titulo,Veiculo,Pagamento,Valor,Data,Observacao FROM loc_associado WHERE nome like ?";
/*     */     
/*     */     try {
/* 609 */       this.pst = this.conexao.prepareStatement(sql);
/* 610 */       this.pst.setString(1, this.txtNome.getText() + "%");
/* 611 */       this.rs = this.pst.executeQuery();
/* 612 */       this.tblClientes.setModel(DbUtils.resultSetToTableModel(this.rs));
/*     */     }
/* 614 */     catch (SQLException e) {
/* 615 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void LimpaCampo() {
/* 624 */     this.txtNome.setText("");
/* 625 */     this.cbbVeiculo.setSelectedItem("");
/* 626 */     this.cbbPagamento.setSelectedItem("");
/* 627 */     this.txtValor.setText("");
/*     */     
/* 629 */     this.txtNtitulo.setText("");
/* 630 */     this.txtObs.setText("");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\TelaLocCarSocio.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */