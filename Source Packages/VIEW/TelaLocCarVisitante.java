/*     */ package VIEW;
/*     */ import com.itextpdf.text.Document;
/*     */ import com.itextpdf.text.Element;
/*     */ import com.itextpdf.text.Image;
/*     */ import com.itextpdf.text.Paragraph;
/*     */ import com.itextpdf.text.pdf.PdfPTable;
/*     */ import java.awt.Color;
/*     */ import java.awt.Font;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.KeyEvent;
/*     */ import java.beans.PropertyChangeEvent;
/*     */ import java.beans.PropertyChangeListener;
/*     */ import java.sql.SQLException;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.Random;
/*     */ import javax.swing.BorderFactory;
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JComboBox;
/*     */ import javax.swing.JFormattedTextField;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JMenuBar;
/*     */ import javax.swing.JOptionPane;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JTable;
/*     */ import javax.swing.LayoutStyle;
/*     */ import javax.swing.text.DefaultFormatterFactory;
/*     */ 
/*     */ public class TelaLocCarVisitante extends JInternalFrame {
/*  34 */   Connection conexao = null;
/*  35 */   PreparedStatement pst = null;
/*  36 */   ResultSet rs = null; private JComboBox<String> cbbPagamento; private JComboBox<String> cbbVeiculo; private JButton jButton1; private JButton jButton2; private JButton jButton3; private JButton jButton4; private JLabel jLabel1; private JLabel jLabel2; private JLabel jLabel4; private JMenuBar jMenuBar1; private JPanel jPanel1;
/*     */   
/*     */   public TelaLocCarVisitante() {
/*  39 */     initComponents();
/*  40 */     this.conexao = ModuloConexao.conector();
/*     */   }
/*     */   private JPanel jPanel2; private JPanel jPanel3; private JPanel jPanel4; private JScrollPane jScrollPane1; private JScrollPane jScrollPane2;
/*     */   private JTabbedPane jTabbedPane1;
/*     */   private JTable tblClientes;
/*     */   private JFormattedTextField txtCpf;
/*     */   private JTextField txtNome;
/*     */   private JTextArea txtObs;
/*     */   private JFormattedTextField txtTelefone;
/*     */   private JFormattedTextField txtValor;
/*     */   
/*     */   private void initComponents() {
/*  52 */     this.jTabbedPane1 = new JTabbedPane();
/*  53 */     this.jPanel2 = new JPanel();
/*  54 */     this.jPanel4 = new JPanel();
/*  55 */     this.jPanel3 = new JPanel();
/*  56 */     this.jButton1 = new JButton();
/*  57 */     this.jButton2 = new JButton();
/*  58 */     this.jButton3 = new JButton();
/*  59 */     this.jButton4 = new JButton();
/*  60 */     this.jScrollPane2 = new JScrollPane();
/*  61 */     this.tblClientes = new JTable();
/*  62 */     this.jPanel1 = new JPanel();
/*  63 */     this.cbbVeiculo = new JComboBox<>();
/*  64 */     this.cbbPagamento = new JComboBox<>();
/*  65 */     this.jScrollPane1 = new JScrollPane();
/*  66 */     this.txtObs = new JTextArea();
/*  67 */     this.txtValor = new JFormattedTextField();
/*  68 */     this.txtNome = new JTextField();
/*  69 */     this.txtCpf = new JFormattedTextField();
/*  70 */     this.txtTelefone = new JFormattedTextField();
/*  71 */     this.jLabel2 = new JLabel();
/*  72 */     this.jLabel1 = new JLabel();
/*  73 */     this.jLabel4 = new JLabel();
/*  74 */     this.jMenuBar1 = new JMenuBar();
/*     */     
/*  76 */     setClosable(true);
/*  77 */     setTitle("ALUGUEL DE GOLF CART PARA VISITANTE");
/*     */     
/*  79 */     GroupLayout jPanel2Layout = new GroupLayout(this.jPanel2);
/*  80 */     this.jPanel2.setLayout(jPanel2Layout);
/*  81 */     jPanel2Layout.setHorizontalGroup(jPanel2Layout
/*  82 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  83 */         .addGap(0, 595, 32767));
/*     */     
/*  85 */     jPanel2Layout.setVerticalGroup(jPanel2Layout
/*  86 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  87 */         .addGap(0, 288, 32767));
/*     */ 
/*     */     
/*  90 */     this.jTabbedPane1.addTab("(02) DOIS LUGARES", this.jPanel2);
/*     */     
/*  92 */     GroupLayout jPanel4Layout = new GroupLayout(this.jPanel4);
/*  93 */     this.jPanel4.setLayout(jPanel4Layout);
/*  94 */     jPanel4Layout.setHorizontalGroup(jPanel4Layout
/*  95 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  96 */         .addGap(0, 595, 32767));
/*     */     
/*  98 */     jPanel4Layout.setVerticalGroup(jPanel4Layout
/*  99 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 100 */         .addGap(0, 288, 32767));
/*     */ 
/*     */     
/* 103 */     this.jTabbedPane1.addTab("(04) LUGARES", this.jPanel4);
/*     */     
/* 105 */     this.jButton1.setText("LANCÇAR");
/* 106 */     this.jButton1.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 108 */             TelaLocCarVisitante.this.jButton1ActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 112 */     this.jButton2.setText("PESQUISAR");
/*     */     
/* 114 */     this.jButton3.setText("LIMPAR");
/* 115 */     this.jButton3.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 117 */             TelaLocCarVisitante.this.jButton3ActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 121 */     this.jButton4.setText("RECIBO");
/* 122 */     this.jButton4.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 124 */             TelaLocCarVisitante.this.jButton4ActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 128 */     this.tblClientes.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6" }));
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
/* 141 */     this.jScrollPane2.setViewportView(this.tblClientes);
/*     */     
/* 143 */     this.jPanel1.setBorder(BorderFactory.createTitledBorder(null, "ALUGUEL DE VEÍCULO ELÉTRICO PARA VISITANTE", 0, 0, new Font("Consolas", 1, 18), new Color(204, 0, 51)));
/*     */     
/* 145 */     this.cbbVeiculo.setFont(new Font("Arial", 1, 12));
/* 146 */     this.cbbVeiculo.setModel(new DefaultComboBoxModel<>(new String[] { "GOLF CART 2 LUGARES (09 BURACOS)", "GOLF CART 2 LUGARES (18 BURACOS)", "GOLF CART 2 LUGARES (36 BURACOS)", "GOLF CART 4 LUGARES (09 BURACOS)", "GOLF CART 4 LUGARES (18 BURACOS)", "GOLF CART 4 LUGARES (36 BURACOS)", "TRICICULO (09 BURACOS)", "TRICICULO (18 BURACOS)", "TRICICULO (36 BURACOS)", "ESCOOTER ELÉTRICA (09 BURACOS)", "ESCOOTER ELÉTRICA (18 BURACOS)", "ESCOOTER ELÉTRICA (36 BURACOS)" }));
/* 147 */     this.cbbVeiculo.setBorder(BorderFactory.createTitledBorder(null, "TIPO DE VEÍCULO", 0, 0, new Font("Arial", 1, 14)));
/* 148 */     this.cbbVeiculo.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 150 */             TelaLocCarVisitante.this.cbbVeiculoActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 154 */     this.cbbPagamento.setFont(new Font("Arial", 1, 12));
/* 155 */     this.cbbPagamento.setModel(new DefaultComboBoxModel<>(new String[] { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO  (MASTERCARD)", "CARTÃO DE DÉBITO   (VISA)", "DINHEIRO", "OUTROS" }));
/* 156 */     this.cbbPagamento.setBorder(BorderFactory.createTitledBorder(null, "FORMA DE PAGAMENTO", 0, 0, new Font("Arial", 1, 14)));
/* 157 */     this.cbbPagamento.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 159 */             TelaLocCarVisitante.this.cbbPagamentoActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 163 */     this.txtObs.setColumns(20);
/* 164 */     this.txtObs.setRows(5);
/* 165 */     this.txtObs.setBorder(BorderFactory.createTitledBorder(null, "OBSERVAÇÕES", 0, 0, new Font("Arial", 1, 14)));
/* 166 */     this.jScrollPane1.setViewportView(this.txtObs);
/*     */     
/* 168 */     this.txtValor.setBorder(BorderFactory.createTitledBorder(null, "VALOR R$", 0, 0, new Font("Arial", 1, 14)));
/* 169 */     this.txtValor.setFormatterFactory(new DefaultFormatterFactory(new NumberFormatter(new DecimalFormat("#,##0.00"))));
/* 170 */     this.txtValor.setHorizontalAlignment(2);
/* 171 */     this.txtValor.setFont(new Font("Arial", 1, 12));
/*     */     
/* 173 */     this.txtNome.setFont(new Font("Arial", 1, 12));
/* 174 */     this.txtNome.setHorizontalAlignment(0);
/* 175 */     this.txtNome.setBorder(BorderFactory.createTitledBorder(null, "NOME DO VISITANTE", 0, 0, new Font("Arial", 1, 14)));
/* 176 */     this.txtNome.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 178 */             TelaLocCarVisitante.this.txtNomeActionPerformed(evt);
/*     */           }
/*     */         });
/* 181 */     this.txtNome.addKeyListener(new KeyAdapter() {
/*     */           public void keyReleased(KeyEvent evt) {
/* 183 */             TelaLocCarVisitante.this.txtNomeKeyReleased(evt);
/*     */           }
/*     */         });
/*     */     
/* 187 */     this.txtCpf.setBorder(BorderFactory.createTitledBorder(null, "Nº CPF", 0, 0, new Font("Arial", 1, 14)));
/*     */     try {
/* 189 */       this.txtCpf.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("###.###.###-##")));
/* 190 */     } catch (ParseException ex) {
/* 191 */       ex.printStackTrace();
/*     */     } 
/* 193 */     this.txtCpf.setHorizontalAlignment(0);
/* 194 */     this.txtCpf.setFont(new Font("Arial", 1, 12));
/*     */     
/* 196 */     this.txtTelefone.setBorder(BorderFactory.createTitledBorder(null, "TELEFONE", 0, 0, new Font("Arial", 1, 14)));
/*     */     try {
/* 198 */       this.txtTelefone.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("(##)#####-####")));
/* 199 */     } catch (ParseException ex) {
/* 200 */       ex.printStackTrace();
/*     */     } 
/*     */     
/* 203 */     GroupLayout jPanel1Layout = new GroupLayout(this.jPanel1);
/* 204 */     this.jPanel1.setLayout(jPanel1Layout);
/* 205 */     jPanel1Layout.setHorizontalGroup(jPanel1Layout
/* 206 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 207 */         .addGroup(jPanel1Layout.createSequentialGroup()
/* 208 */           .addGap(6, 6, 6)
/* 209 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 210 */             .addComponent(this.txtNome)
/* 211 */             .addComponent(this.txtCpf, -1, 180, 32767))
/* 212 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 213 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 214 */             .addGroup(jPanel1Layout.createSequentialGroup()
/* 215 */               .addComponent(this.txtTelefone, -2, 163, -2)
/* 216 */               .addGap(18, 18, 18)
/* 217 */               .addComponent(this.cbbPagamento, -2, 210, -2)
/* 218 */               .addGap(255, 255, 255)
/* 219 */               .addComponent(this.txtValor))
/* 220 */             .addGroup(jPanel1Layout.createSequentialGroup()
/* 221 */               .addComponent(this.cbbVeiculo, -2, 247, -2)
/* 222 */               .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 223 */               .addComponent(this.jScrollPane1, -2, 186, -2)
/* 224 */               .addGap(0, 0, 32767)))
/* 225 */           .addContainerGap()));
/*     */     
/* 227 */     jPanel1Layout.setVerticalGroup(jPanel1Layout
/* 228 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 229 */         .addGroup(jPanel1Layout.createSequentialGroup()
/* 230 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 231 */             .addComponent(this.txtCpf, -2, -1, -2)
/* 232 */             .addComponent(this.cbbVeiculo)
/* 233 */             .addComponent(this.jScrollPane1, -2, 45, -2))
/* 234 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 235 */             .addGroup(jPanel1Layout.createSequentialGroup()
/* 236 */               .addGap(11, 11, 11)
/* 237 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 238 */                 .addGroup(jPanel1Layout.createSequentialGroup()
/* 239 */                   .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 240 */                     .addComponent(this.txtNome, -2, -1, -2)
/* 241 */                     .addComponent(this.txtTelefone, -2, -1, -2))
/* 242 */                   .addGap(0, 0, 32767))
/* 243 */                 .addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
/* 244 */                   .addComponent(this.txtValor)
/* 245 */                   .addGap(120, 120, 120))))
/* 246 */             .addGroup(jPanel1Layout.createSequentialGroup()
/* 247 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 248 */               .addComponent(this.cbbPagamento, -2, -1, -2)
/* 249 */               .addContainerGap()))));
/*     */ 
/*     */     
/* 252 */     this.jLabel2.setFont(new Font("Arial", 1, 36));
/* 253 */     this.jLabel2.setForeground(new Color(0, 204, 0));
/* 254 */     this.jLabel2.setBorder(BorderFactory.createTitledBorder(null, "HORA ATUAL", 0, 0, new Font("Arial", 1, 12)));
/* 255 */     this.jLabel2.addPropertyChangeListener(new PropertyChangeListener() {
/*     */           public void propertyChange(PropertyChangeEvent evt) {
/* 257 */             TelaLocCarVisitante.this.jLabel2PropertyChange(evt);
/*     */           }
/*     */         });
/*     */     
/* 261 */     this.jLabel1.setFont(new Font("Arial", 1, 36));
/* 262 */     this.jLabel1.setForeground(new Color(102, 204, 0));
/* 263 */     this.jLabel1.setBorder(BorderFactory.createTitledBorder(null, "DATA", 0, 0, new Font("Arial", 1, 14)));
/* 264 */     this.jLabel1.addPropertyChangeListener(new PropertyChangeListener() {
/*     */           public void propertyChange(PropertyChangeEvent evt) {
/* 266 */             TelaLocCarVisitante.this.jLabel1PropertyChange(evt);
/*     */           }
/*     */         });
/*     */     
/* 270 */     GroupLayout jPanel3Layout = new GroupLayout(this.jPanel3);
/* 271 */     this.jPanel3.setLayout(jPanel3Layout);
/* 272 */     jPanel3Layout.setHorizontalGroup(jPanel3Layout
/* 273 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 274 */         .addGroup(jPanel3Layout.createSequentialGroup()
/* 275 */           .addContainerGap(-1, 32767)
/* 276 */           .addComponent(this.jLabel1, -2, 84, -2)
/* 277 */           .addGap(5, 5, 5)
/* 278 */           .addGroup(jPanel3Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 279 */             .addGroup(jPanel3Layout.createSequentialGroup()
/* 280 */               .addComponent(this.jLabel2, -2, 111, -2)
/* 281 */               .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 282 */               .addComponent(this.jScrollPane2, -2, 148, -2))
/* 283 */             .addGroup(jPanel3Layout.createSequentialGroup()
/* 284 */               .addComponent(this.jButton1)
/* 285 */               .addGap(18, 18, 18)
/* 286 */               .addComponent(this.jButton2)
/* 287 */               .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 288 */               .addComponent(this.jButton3)
/* 289 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 290 */               .addComponent(this.jButton4)))
/* 291 */           .addContainerGap(-1, 32767))
/* 292 */         .addGroup(GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
/* 293 */           .addContainerGap(-1, 32767)
/* 294 */           .addComponent(this.jPanel1, -2, 431, -2)
/* 295 */           .addGap(232, 232, 232)));
/*     */     
/* 297 */     jPanel3Layout.setVerticalGroup(jPanel3Layout
/* 298 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 299 */         .addGroup(GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
/* 300 */           .addContainerGap()
/* 301 */           .addComponent(this.jPanel1, -2, 138, -2)
/* 302 */           .addGap(6, 6, 6)
/* 303 */           .addGroup(jPanel3Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 304 */             .addComponent(this.jLabel1)
/* 305 */             .addGroup(jPanel3Layout.createSequentialGroup()
/* 306 */               .addGroup(jPanel3Layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/* 307 */                 .addComponent(this.jLabel2, -1, 45, 32767)
/* 308 */                 .addComponent(this.jScrollPane2, -2, 0, 32767))
/* 309 */               .addGap(18, 18, 18)
/* 310 */               .addGroup(jPanel3Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 311 */                 .addComponent(this.jButton1)
/* 312 */                 .addComponent(this.jButton2)
/* 313 */                 .addComponent(this.jButton3)
/* 314 */                 .addComponent(this.jButton4))))
/* 315 */           .addContainerGap(43, 32767)));
/*     */ 
/*     */     
/* 318 */     this.jTabbedPane1.addTab("tab2", this.jPanel3);
/*     */     
/* 320 */     this.jLabel4.setHorizontalAlignment(0);
/* 321 */     this.jLabel4.setIcon(new ImageIcon(getClass().getResource("/VIEW/golfCartLabel4600x467.jpg")));
/* 322 */     setJMenuBar(this.jMenuBar1);
/*     */     
/* 324 */     GroupLayout layout = new GroupLayout(getContentPane());
/* 325 */     getContentPane().setLayout(layout);
/* 326 */     layout.setHorizontalGroup(layout
/* 327 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 328 */         .addGroup(layout.createSequentialGroup()
/* 329 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 330 */             .addComponent(this.jLabel4, -1, -1, 32767)
/* 331 */             .addComponent(this.jTabbedPane1, -2, 0, 32767))
/* 332 */           .addGap(0, 0, 32767)));
/*     */     
/* 334 */     layout.setVerticalGroup(layout
/* 335 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 336 */         .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
/* 337 */           .addComponent(this.jLabel4)
/* 338 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 339 */           .addComponent(this.jTabbedPane1, -2, 315, -2)
/* 340 */           .addContainerGap(-1, 32767)));
/*     */ 
/*     */     
/* 343 */     pack();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtNomeActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */   
/*     */   private void txtNomeKeyReleased(KeyEvent evt) {
/* 352 */     pesquisar_clientes();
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
/*     */   private void jLabel1PropertyChange(PropertyChangeEvent evt) {
/* 365 */     Date dhata = new Date();
/*     */     
/* 367 */     SimpleDateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");
/* 368 */     String dataFormatada = formatar.format(dhata);
/* 369 */     this.jLabel1.setText(dataFormatada);
/*     */   }
/*     */ 
/*     */   
/*     */   private void jLabel2PropertyChange(PropertyChangeEvent evt) {
/* 374 */     Date hora = new Date();
/* 375 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 376 */     String horaFormatada = formata.format(hora);
/* 377 */     this.jLabel2.setText(horaFormatada);
/*     */   }
/*     */   
/*     */   private void jButton1ActionPerformed(ActionEvent evt) {
/* 381 */     cadastrar();
/* 382 */     gerarRecibo();
/*     */   }
/*     */   
/*     */   private void jButton3ActionPerformed(ActionEvent evt) {
/* 386 */     LimpaCampo();
/*     */   }
/*     */   
/*     */   private void jButton4ActionPerformed(ActionEvent evt) {
/* 390 */     gerarRecibo();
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
/*     */ 
/*     */ 
/*     */   
/*     */   private void cadastrar() {
/* 422 */     String sql = "INSERT INTO loc_visitante(CPF,NOME,TEL,VEICULO,PAGAMENTO,VALOR,DATA,OBSERVACAO) VALUES (?,?,?,?,?,?,?,?)";
/*     */ 
/*     */     
/*     */     try {
/* 426 */       this.pst = this.conexao.prepareStatement(sql);
/* 427 */       this.pst.setString(1, this.txtCpf.getText());
/* 428 */       this.pst.setString(2, this.txtNome.getText());
/* 429 */       this.pst.setString(3, this.txtTelefone.getText());
/* 430 */       this.pst.setString(4, this.cbbVeiculo.getSelectedItem().toString());
/* 431 */       this.pst.setString(5, this.cbbPagamento.getSelectedItem().toString());
/* 432 */       this.pst.setString(6, this.txtValor.getText());
/* 433 */       this.pst.setString(7, this.jLabel1.getText());
/* 434 */       this.pst.setString(8, this.txtObs.getText());
/* 435 */       System.out.println(this.pst);
/*     */       
/* 437 */       String NmArquivo = this.txtNome.getText();
/*     */       
/* 439 */       int resultado = this.pst.executeUpdate();
/* 440 */       if (resultado == 1) {
/* 441 */         JOptionPane.showMessageDialog(null, "ALUGUEL DE GOLF CART REGISTRADO :" + NmArquivo);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 446 */         JOptionPane.showMessageDialog(null, "ALUGUEL DE GOLF CART NÃO PODE SER REGISTRADO");
/*     */       } 
/* 448 */     } catch (SQLException e) {
/* 449 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void consultar() {
/* 454 */     String sql = "SELECT * FROM loc_visitante WHERE CPF=?";
/*     */     
/*     */     try {
/* 457 */       this.pst = this.conexao.prepareStatement(sql);
/* 458 */       this.pst.setString(1, this.txtCpf.getText());
/*     */       
/* 460 */       this.rs = this.pst.executeQuery();
/*     */       
/* 462 */       if (this.rs.next()) {
/* 463 */         this.txtNome.setText(this.rs.getString("NOME"));
/* 464 */         this.txtTelefone.setText(this.rs.getString("TELEFONE"));
/* 465 */         this.cbbVeiculo.setSelectedItem(this.rs.getString("VEICULO"));
/* 466 */         this.cbbPagamento.setSelectedItem(this.rs.getString("PAGAMENTO"));
/* 467 */         this.txtValor.setText(this.rs.getString("VALOR"));
/* 468 */         this.jLabel1.setText(this.rs.getString("DATA"));
/* 469 */         this.txtObs.setText(this.rs.getString("OBSERVACAO"));
/*     */       } else {
/* 471 */         JOptionPane.showMessageDialog(null, "Não encontrado");
/*     */       } 
/* 473 */     } catch (SQLException e) {
/* 474 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void gerarRecibo() {
/* 484 */     Document documentoPDF = new Document();
/* 485 */     String NmArquivo = this.txtNome.getText();
/*     */ 
/*     */     
/* 488 */     int N1 = 1 + (int)(Math.random() * 9999.0D);
/*     */     
/* 490 */     Random N2 = new Random();
/* 491 */     int numero = 1 + N2.nextInt(100);
/*     */     
/* 493 */     Date dhata = new Date();
/* 494 */     Date hora = new Date();
/* 495 */     SimpleDateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");
/* 496 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm:ss");
/* 497 */     String dataFormatada = formatar.format(dhata);
/* 498 */     String horaFormatada = formata.format(hora);
/*     */ 
/*     */ 
/*     */     
/* 502 */     double Nrecibo = N2.nextExponential();
/* 503 */     Object Veiculo = this.cbbVeiculo.getSelectedItem();
/* 504 */     Object Pagamento = this.cbbPagamento.getSelectedItem();
/* 505 */     String Valor = this.txtValor.getText();
/* 506 */     String Observacao = this.txtObs.getText();
/* 507 */     String Data = this.jLabel1.getText();
/* 508 */     String Nome = this.txtNome.getText();
/* 509 */     String Titulo = this.txtCpf.getText();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 515 */       PdfWriter.getInstance(documentoPDF, new FileOutputStream("C:\\Users\\operador\\Desktop\\GOLF_CART-" + NmArquivo + ".pdf"));
/*     */ 
/*     */ 
/*     */       
/* 519 */       documentoPDF.open();
/*     */ 
/*     */       
/* 522 */       documentoPDF.setPageSize(PageSize.A4);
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
/* 533 */       Image imagem1 = Image.getInstance("C:\\Users\\operador\\Documents\\NetBeansProjects\\Starter_BetaV1\\imagens\\golf-cart-regra.png");
/* 534 */       Image imagem2 = Image.getInstance("C:\\Users\\operador\\Documents\\NetBeansProjects\\Starter_BetaV1\\imagens\\golf-cart-fita.png");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 539 */       imagem1.scaleToFit(500.0F, 196.0F);
/* 540 */       imagem2.scaleToFit(500.0F, 196.0F);
/*     */       
/* 542 */       PdfPTable tbl0 = new PdfPTable(1);
/* 543 */       tbl0.setWidthPercentage(100.0F);
/* 544 */       tbl0.addCell(imagem1);
/* 545 */       documentoPDF.add((Element)tbl0);
/*     */       
/* 547 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */       
/* 549 */       PdfPTable tbl1 = new PdfPTable(1);
/* 550 */       tbl1.setWidthPercentage(100.0F);
/*     */       
/* 552 */       tbl1.addCell("   Nome : " + Nome);
/* 553 */       documentoPDF.add((Element)tbl1);
/*     */       
/* 555 */       PdfPTable tbl2 = new PdfPTable(1);
/* 556 */       tbl2.setWidthPercentage(100.0F);
/*     */       
/* 558 */       tbl2.addCell("   Veículo :   " + Veiculo);
/* 559 */       documentoPDF.add((Element)tbl2);
/*     */ 
/*     */       
/* 562 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 565 */       PdfPTable tbl12 = new PdfPTable(1);
/* 566 */       tbl12.setWidthPercentage(100.0F);
/* 567 */       tbl12.addCell("   Forma de pagamento:   " + Pagamento);
/* 568 */       documentoPDF.add((Element)tbl12);
/*     */       
/* 570 */       PdfPTable tbl3 = new PdfPTable(3);
/* 571 */       tbl3.setWidthPercentage(100.0F);
/*     */       
/* 573 */       tbl3.addCell("   Valor     R$" + Valor);
/* 574 */       tbl3.addCell("      " + dataFormatada + " - " + horaFormatada);
/* 575 */       tbl3.addCell("   Nº - " + Nrecibo);
/*     */       
/* 577 */       documentoPDF.add((Element)tbl3);
/*     */       
/* 579 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 582 */       documentoPDF.add((Element)new Paragraph("                                                                 Observações"));
/*     */       
/* 584 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 587 */       PdfPTable tbl6 = new PdfPTable(1);
/* 588 */       tbl6.setWidthPercentage(100.0F);
/* 589 */       tbl6.addCell("                                                     " + Observacao);
/* 590 */       documentoPDF.add((Element)tbl6);
/*     */       
/* 592 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */       
/* 594 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 597 */       documentoPDF.add((Element)new Paragraph(" (Starter)Ass: ................................................................................................................................."));
/*     */       
/* 599 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 602 */       documentoPDF.add((Element)new Paragraph(" --------------------------------------------------------------------------------------------------------------------------------"));
/* 603 */       documentoPDF.add((Element)new Paragraph(" --------------------------------------------------------------------------------------------------------------------------------"));
/*     */       
/* 605 */       PdfPTable tbl19 = new PdfPTable(1);
/* 606 */       tbl19.setWidthPercentage(100.0F);
/* 607 */       tbl19.addCell(imagem2);
/* 608 */       documentoPDF.add((Element)tbl19);
/*     */       
/* 610 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 613 */       PdfPTable tbl14 = new PdfPTable(2);
/* 614 */       tbl14.setWidthPercentage(100.0F);
/* 615 */       tbl14.addCell("  Nome : " + Nome);
/* 616 */       tbl14.addCell("  Nº CPF : " + Titulo);
/*     */       
/* 618 */       documentoPDF.add((Element)tbl14);
/*     */       
/* 620 */       PdfPTable tbl15 = new PdfPTable(1);
/* 621 */       tbl15.setWidthPercentage(100.0F);
/* 622 */       tbl15.addCell("F.Pagamento: " + Pagamento);
/* 623 */       documentoPDF.add((Element)tbl15);
/*     */ 
/*     */       
/* 626 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 629 */       PdfPTable tbl17 = new PdfPTable(2);
/* 630 */       tbl17.setWidthPercentage(100.0F);
/* 631 */       tbl17.addCell("        Valor  R$" + Valor);
/* 632 */       tbl17.addCell("        " + dataFormatada + " - " + horaFormatada);
/* 633 */       documentoPDF.add((Element)tbl17);
/*     */       
/* 635 */       PdfPTable tbl18 = new PdfPTable(1);
/* 636 */       tbl18.setWidthPercentage(100.0F);
/* 637 */       tbl18.addCell("        Nº Recibo -" + Nrecibo);
/* 638 */       documentoPDF.add((Element)tbl18);
/*     */       
/* 640 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 643 */       documentoPDF.add((Element)new Paragraph("                                                                 Observações"));
/*     */       
/* 645 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 648 */       PdfPTable tbl8 = new PdfPTable(1);
/* 649 */       tbl8.setWidthPercentage(100.0F);
/* 650 */       tbl8.addCell(" " + Observacao);
/* 651 */       documentoPDF.add((Element)tbl8);
/*     */ 
/*     */       
/* 654 */       documentoPDF.add((Element)new Paragraph("           "));
/*     */ 
/*     */       
/* 657 */       documentoPDF.add((Element)new Paragraph(" (Visitante)Ass: ................................................................................................................................."));
/*     */       
/* 659 */       documentoPDF.add((Element)new Paragraph("           "));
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
/* 696 */       this.txtCpf.setText("");
/* 697 */       this.txtNome.setText((String)null);
/* 698 */       this.txtTelefone.setText((String)null);
/* 699 */       this.cbbVeiculo.setSelectedItem((Object)null);
/* 700 */       this.cbbPagamento.setSelectedItem((Object)null);
/* 701 */       this.txtValor.setText((String)null);
/*     */       
/* 703 */       this.txtObs.setText((String)null);
/*     */     
/*     */     }
/* 706 */     catch (DocumentException de) {
/* 707 */       de.printStackTrace();
/*     */     }
/* 709 */     catch (IOException ioe) {
/* 710 */       ioe.printStackTrace();
/*     */     } finally {
/* 712 */       JOptionPane.showInternalMessageDialog(null, "Recibo salvo como: " + Nrecibo + "GOLF_CART", "ATENÇÃO", 0);
/* 713 */       JOptionPane.showInternalMessageDialog(null, "NÚMERO DO RECIBO: " + Nrecibo, "Favor imprimir e assinar o recibo", 0);
/* 714 */       documentoPDF.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void pesquisar_clientes() {
/* 720 */     String sql = "SELECT NOME,CPF,VEICULO,PAGAMENTO,VALOR,DATA,OBSERVACAO FROM loc_visitante WHERE NOME like ?";
/*     */     
/*     */     try {
/* 723 */       this.pst = this.conexao.prepareStatement(sql);
/* 724 */       this.pst.setString(1, this.txtNome.getText() + "%");
/* 725 */       this.rs = this.pst.executeQuery();
/* 726 */       this.tblClientes.setModel(DbUtils.resultSetToTableModel(this.rs));
/*     */     }
/* 728 */     catch (SQLException e) {
/* 729 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void LimpaCampo() {
/* 737 */     this.txtNome.setText("");
/* 738 */     this.txtTelefone.setText("");
/* 739 */     this.cbbVeiculo.setSelectedItem("");
/* 740 */     this.cbbPagamento.setSelectedItem("");
/* 741 */     this.txtValor.setText("");
/*     */     
/* 743 */     this.txtCpf.setText("");
/* 744 */     this.txtObs.setText("");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\TelaLocCarVisitante.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */