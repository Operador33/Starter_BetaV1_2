/*     */ package VIEW;
/*     */ import com.itextpdf.text.Document;
/*     */ import com.itextpdf.text.DocumentException;
/*     */ import com.itextpdf.text.Element;
/*     */ import com.itextpdf.text.Image;
/*     */ import com.itextpdf.text.Paragraph;
/*     */ import java.awt.Color;
/*     */ import java.awt.Font;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.KeyAdapter;
/*     */ import java.awt.event.KeyEvent;
/*     */ import java.io.IOException;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.Random;
/*     */ import javax.swing.DefaultComboBoxModel;
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.ImageIcon;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JComboBox;
/*     */ import javax.swing.JFormattedTextField;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JOptionPane;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JTable;
/*     */ import javax.swing.JTextArea;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.LayoutStyle;
/*     */ import javax.swing.table.DefaultTableModel;
/*     */ import javax.swing.text.DefaultFormatterFactory;
/*     */ import javax.swing.text.MaskFormatter;
/*     */ 
/*     */ public class TelaLocCarVisitanteAdm extends JInternalFrame {
/*  39 */   Connection conexao = null;
/*  40 */   PreparedStatement pst = null; private JButton btnCliCad; private JButton btnCliEdit; private JButton btnCliExc; private JButton btnCliPes; private JButton btnLimpaCampo; private JButton btnRelCli; private JComboBox<String> cbbPagamento; private JComboBox<String> cbbVeiculo;
/*  41 */   ResultSet rs = null; private JLabel jLabel1; private JLabel jLabel10; private JLabel jLabel11; private JLabel jLabel12; private JLabel jLabel13; private JLabel jLabel14; private JLabel jLabel2; private JLabel jLabel3;
/*     */   
/*     */   public TelaLocCarVisitanteAdm() {
/*  44 */     initComponents();
/*  45 */     this.conexao = ModuloConexao.conector();
/*     */   }
/*     */   private JLabel jLabel4; private JLabel jLabel5; private JLabel jLabel6; private JLabel jLabel7; private JLabel jLabel8; private JLabel jLabel9; private JPanel jPanel1; private JScrollPane jScrollPane1; private JScrollPane jScrollPane2;
/*     */   private JTable tblClientes;
/*     */   private JFormattedTextField txtCpf;
/*     */   private JFormattedTextField txtData;
/*     */   private JTextField txtNome;
/*     */   private JTextArea txtObs;
/*     */   private JFormattedTextField txtTelefone;
/*     */   private JFormattedTextField txtValor;
/*     */   
/*     */   private void initComponents() {
/*  57 */     this.jLabel1 = new JLabel();
/*  58 */     this.txtNome = new JTextField();
/*  59 */     this.btnCliCad = new JButton();
/*  60 */     this.btnCliPes = new JButton();
/*  61 */     this.btnCliEdit = new JButton();
/*  62 */     this.btnCliExc = new JButton();
/*  63 */     this.btnRelCli = new JButton();
/*  64 */     this.jPanel1 = new JPanel();
/*  65 */     this.cbbVeiculo = new JComboBox<>();
/*  66 */     this.cbbPagamento = new JComboBox<>();
/*  67 */     this.txtData = new JFormattedTextField();
/*  68 */     this.jLabel2 = new JLabel();
/*  69 */     this.txtValor = new JFormattedTextField();
/*  70 */     this.jLabel4 = new JLabel();
/*  71 */     this.jLabel5 = new JLabel();
/*  72 */     this.jScrollPane1 = new JScrollPane();
/*  73 */     this.txtObs = new JTextArea();
/*  74 */     this.jLabel6 = new JLabel();
/*  75 */     this.jLabel7 = new JLabel();
/*  76 */     this.btnLimpaCampo = new JButton();
/*  77 */     this.jLabel3 = new JLabel();
/*  78 */     this.jScrollPane2 = new JScrollPane();
/*  79 */     this.tblClientes = new JTable();
/*  80 */     this.jLabel8 = new JLabel();
/*  81 */     this.jLabel9 = new JLabel();
/*  82 */     this.jLabel10 = new JLabel();
/*  83 */     this.jLabel11 = new JLabel();
/*  84 */     this.jLabel12 = new JLabel();
/*  85 */     this.jLabel13 = new JLabel();
/*  86 */     this.txtCpf = new JFormattedTextField();
/*  87 */     this.txtTelefone = new JFormattedTextField();
/*  88 */     this.jLabel14 = new JLabel();
/*     */     
/*  90 */     setClosable(true);
/*  91 */     setTitle("ALUGUEL DE GOLF CART PARA VISITANTE");
/*     */     
/*  93 */     this.jLabel1.setFont(new Font("Consolas", 1, 18));
/*  94 */     this.jLabel1.setText("CPF");
/*     */     
/*  96 */     this.txtNome.setFont(new Font("Consolas", 0, 14));
/*  97 */     this.txtNome.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  99 */             TelaLocCarVisitanteAdm.this.txtNomeActionPerformed(evt);
/*     */           }
/*     */         });
/* 102 */     this.txtNome.addKeyListener(new KeyAdapter() {
/*     */           public void keyReleased(KeyEvent evt) {
/* 104 */             TelaLocCarVisitanteAdm.this.txtNomeKeyReleased(evt);
/*     */           }
/*     */         });
/*     */     
/* 108 */     this.btnCliCad.setIcon(new ImageIcon(getClass().getResource("/VIEW/cadastrar.png")));
/* 109 */     this.btnCliCad.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 111 */             TelaLocCarVisitanteAdm.this.btnCliCadActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 115 */     this.btnCliPes.setIcon(new ImageIcon(getClass().getResource("/VIEW/pesquisar.png")));
/* 116 */     this.btnCliPes.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 118 */             TelaLocCarVisitanteAdm.this.btnCliPesActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 122 */     this.btnCliEdit.setIcon(new ImageIcon(getClass().getResource("/VIEW/editar.png")));
/* 123 */     this.btnCliEdit.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 125 */             TelaLocCarVisitanteAdm.this.btnCliEditActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 129 */     this.btnCliExc.setIcon(new ImageIcon(getClass().getResource("/VIEW/excluir.png")));
/* 130 */     this.btnCliExc.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 132 */             TelaLocCarVisitanteAdm.this.btnCliExcActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 136 */     this.btnRelCli.setIcon(new ImageIcon(getClass().getResource("/VIEW/imprimir.png")));
/* 137 */     this.btnRelCli.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 139 */             TelaLocCarVisitanteAdm.this.btnRelCliActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 143 */     this.jPanel1.setBorder(BorderFactory.createTitledBorder(null, "ALUGUEL DE VEÍCULO ELÉTRICO PARA VISITANTE", 0, 0, new Font("Consolas", 1, 18), new Color(255, 51, 51)));
/*     */     
/* 145 */     this.cbbVeiculo.setModel(new DefaultComboBoxModel<>(new String[] { "GOLF CART 2 LUGARES (09 BURACOS)", "GOLF CART 2 LUGARES (18 BURACOS)", "GOLF CART 2 LUGARES (36 BURACOS)", "GOLF CART 4 LUGARES (09 BURACOS)", "GOLF CART 4 LUGARES (18 BURACOS)", "GOLF CART 4 LUGARES (36 BURACOS)", "TRICICULO (09 BURACOS)", "TRICICULO (18 BURACOS)", "TRICICULO (36 BURACOS)", "MOTO ELÉTRICA (09 BURACOS)", "MOTO ELÉTRICA (18 BURACOS)", "MOTO ELÉTRICA (36 BURACOS)" }));
/* 146 */     this.cbbVeiculo.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 148 */             TelaLocCarVisitanteAdm.this.cbbVeiculoActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 152 */     this.cbbPagamento.setModel(new DefaultComboBoxModel<>(new String[] { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO" }));
/* 153 */     this.cbbPagamento.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 155 */             TelaLocCarVisitanteAdm.this.cbbPagamentoActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*     */     try {
/* 160 */       this.txtData.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##/##/####")));
/* 161 */     } catch (ParseException ex) {
/* 162 */       ex.printStackTrace();
/*     */     } 
/* 164 */     this.txtData.setHorizontalAlignment(0);
/*     */     
/* 166 */     this.jLabel2.setFont(new Font("Consolas", 1, 18));
/* 167 */     this.jLabel2.setText("TIPO DE VEÍCULO");
/*     */     
/*     */     try {
/* 170 */       this.txtValor.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("R$###,##")));
/* 171 */     } catch (ParseException ex) {
/* 172 */       ex.printStackTrace();
/*     */     } 
/* 174 */     this.txtValor.setHorizontalAlignment(2);
/*     */     
/* 176 */     this.jLabel4.setFont(new Font("Consolas", 1, 18));
/* 177 */     this.jLabel4.setText("OBSERVAÇÕES");
/*     */     
/* 179 */     this.jLabel5.setFont(new Font("Consolas", 1, 18));
/* 180 */     this.jLabel5.setText("VALOR");
/*     */     
/* 182 */     this.txtObs.setColumns(20);
/* 183 */     this.txtObs.setRows(5);
/* 184 */     this.jScrollPane1.setViewportView(this.txtObs);
/*     */     
/* 186 */     this.jLabel6.setFont(new Font("Consolas", 1, 18));
/* 187 */     this.jLabel6.setText("DATA");
/*     */     
/* 189 */     this.jLabel7.setFont(new Font("Consolas", 1, 18));
/* 190 */     this.jLabel7.setText("FORMA DE PAGAMENTO");
/*     */     
/* 192 */     GroupLayout jPanel1Layout = new GroupLayout(this.jPanel1);
/* 193 */     this.jPanel1.setLayout(jPanel1Layout);
/* 194 */     jPanel1Layout.setHorizontalGroup(jPanel1Layout
/* 195 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 196 */         .addGroup(jPanel1Layout.createSequentialGroup()
/* 197 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/* 198 */             .addGroup(GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
/* 199 */               .addContainerGap()
/* 200 */               .addComponent(this.jScrollPane1))
/* 201 */             .addGroup(jPanel1Layout.createSequentialGroup()
/* 202 */               .addGap(45, 45, 45)
/* 203 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 204 */                 .addComponent(this.jLabel7)
/* 205 */                 .addComponent(this.cbbPagamento, -2, 247, -2))
/* 206 */               .addGap(18, 18, 18)
/* 207 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 208 */                 .addComponent(this.cbbVeiculo, -2, 247, -2)
/* 209 */                 .addComponent(this.jLabel2, -2, 162, -2)
/* 210 */                 .addComponent(this.jLabel4, -2, 128, -2))
/* 211 */               .addGap(39, 39, 39)
/* 212 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 213 */                 .addGroup(jPanel1Layout.createSequentialGroup()
/* 214 */                   .addGap(55, 55, 55)
/* 215 */                   .addComponent(this.txtData, -2, 89, -2))
/* 216 */                 .addGroup(jPanel1Layout.createSequentialGroup()
/* 217 */                   .addComponent(this.jLabel5, -2, 50, -2)
/* 218 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 219 */                   .addComponent(this.txtValor, -2, 87, -2)))))
/* 220 */           .addContainerGap(24, 32767))
/* 221 */         .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 222 */           .addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
/* 223 */             .addContainerGap(606, 32767)
/* 224 */             .addComponent(this.jLabel6, -2, 50, -2)
/* 225 */             .addGap(105, 105, 105))));
/*     */     
/* 227 */     jPanel1Layout.setVerticalGroup(jPanel1Layout
/* 228 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 229 */         .addGroup(jPanel1Layout.createSequentialGroup()
/* 230 */           .addGap(11, 11, 11)
/* 231 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/* 232 */             .addGroup(jPanel1Layout.createSequentialGroup()
/* 233 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 234 */                 .addComponent(this.txtValor, -2, -1, -2)
/* 235 */                 .addComponent(this.jLabel5)
/* 236 */                 .addComponent(this.jLabel2)
/* 237 */                 .addComponent(this.jLabel7))
/* 238 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 239 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 240 */                 .addComponent(this.cbbPagamento, -2, -1, -2)
/* 241 */                 .addComponent(this.cbbVeiculo, -2, -1, -2))
/* 242 */               .addGap(6, 6, 6))
/* 243 */             .addComponent(this.txtData, -2, -1, -2))
/* 244 */           .addGap(18, 18, 18)
/* 245 */           .addComponent(this.jLabel4)
/* 246 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 247 */           .addComponent(this.jScrollPane1, -2, 115, -2)
/* 248 */           .addContainerGap(21, 32767))
/* 249 */         .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 250 */           .addGroup(jPanel1Layout.createSequentialGroup()
/* 251 */             .addGap(47, 47, 47)
/* 252 */             .addComponent(this.jLabel6)
/* 253 */             .addContainerGap(176, 32767))));
/*     */ 
/*     */     
/* 256 */     this.btnLimpaCampo.setText("Limpar campos");
/* 257 */     this.btnLimpaCampo.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 259 */             TelaLocCarVisitanteAdm.this.btnLimpaCampoActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 263 */     this.jLabel3.setFont(new Font("Consolas", 1, 18));
/* 264 */     this.jLabel3.setText("LANÇAR");
/*     */     
/* 266 */     this.tblClientes.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6" }));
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
/* 277 */     this.jScrollPane2.setViewportView(this.tblClientes);
/*     */     
/* 279 */     this.jLabel8.setFont(new Font("Consolas", 1, 18));
/* 280 */     this.jLabel8.setText("TELEFONE");
/*     */     
/* 282 */     this.jLabel9.setFont(new Font("Consolas", 1, 18));
/* 283 */     this.jLabel9.setText("BUSCAR");
/*     */     
/* 285 */     this.jLabel10.setFont(new Font("Consolas", 1, 18));
/* 286 */     this.jLabel10.setText("EDITAR");
/*     */     
/* 288 */     this.jLabel11.setFont(new Font("Consolas", 1, 18));
/* 289 */     this.jLabel11.setText("EXCLUIR");
/*     */     
/* 291 */     this.jLabel12.setFont(new Font("Consolas", 1, 14));
/* 292 */     this.jLabel12.setText("GERAR RECIBO");
/*     */     
/* 294 */     this.jLabel13.setFont(new Font("Consolas", 1, 18));
/* 295 */     this.jLabel13.setText("NOME");
/*     */     
/*     */     try {
/* 298 */       this.txtCpf.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("###.###.###-##")));
/* 299 */     } catch (ParseException ex) {
/* 300 */       ex.printStackTrace();
/*     */     } 
/* 302 */     this.txtCpf.setHorizontalAlignment(0);
/* 303 */     this.txtCpf.setFont(new Font("Consolas", 0, 14));
/*     */     
/*     */     try {
/* 306 */       this.txtTelefone.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("(##)#####-####")));
/* 307 */     } catch (ParseException ex) {
/* 308 */       ex.printStackTrace();
/*     */     } 
/* 310 */     this.txtTelefone.setHorizontalAlignment(0);
/* 311 */     this.txtTelefone.setFont(new Font("Consolas", 0, 14));
/*     */     
/* 313 */     this.jLabel14.setIcon(new ImageIcon("C:\\Users\\operador\\Documents\\NetBeansProjects\\Starter_BetaV1\\imagens\\golf-cart-fita660x.png"));
/*     */     
/* 315 */     GroupLayout layout = new GroupLayout(getContentPane());
/* 316 */     getContentPane().setLayout(layout);
/* 317 */     layout.setHorizontalGroup(layout
/* 318 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 319 */         .addGroup(layout.createSequentialGroup()
/* 320 */           .addGap(18, 18, 18)
/* 321 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 322 */             .addGroup(layout.createSequentialGroup()
/* 323 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 324 */                 .addGroup(layout.createSequentialGroup()
/* 325 */                   .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 326 */                     .addGroup(layout.createSequentialGroup()
/* 327 */                       .addComponent(this.btnCliCad, -2, 120, -2)
/* 328 */                       .addGap(18, 18, 18)
/* 329 */                       .addComponent(this.btnCliPes, -2, 120, -2)
/* 330 */                       .addGap(18, 18, 18)
/* 331 */                       .addComponent(this.btnCliEdit, -2, 121, -2)
/* 332 */                       .addGap(18, 18, 18)
/* 333 */                       .addComponent(this.btnCliExc, -2, 120, -2))
/* 334 */                     .addGroup(layout.createSequentialGroup()
/* 335 */                       .addGap(31, 31, 31)
/* 336 */                       .addComponent(this.jLabel3)
/* 337 */                       .addGap(80, 80, 80)
/* 338 */                       .addComponent(this.jLabel9)
/* 339 */                       .addGap(71, 71, 71)
/* 340 */                       .addComponent(this.jLabel10, -2, 70, -2)
/* 341 */                       .addGap(59, 59, 59)
/* 342 */                       .addComponent(this.jLabel11)))
/* 343 */                   .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 344 */                     .addGroup(layout.createSequentialGroup()
/* 345 */                       .addGap(18, 18, 18)
/* 346 */                       .addComponent(this.btnRelCli, -2, 123, -2)
/* 347 */                       .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 348 */                       .addComponent(this.btnLimpaCampo, -2, 121, -2))
/* 349 */                     .addGroup(layout.createSequentialGroup()
/* 350 */                       .addGap(30, 30, 30)
/* 351 */                       .addComponent(this.jLabel12))))
/* 352 */                 .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/* 353 */                   .addComponent(this.jPanel1, -2, -1, -2)
/* 354 */                   .addComponent(this.jScrollPane2, -2, 773, -2)
/* 355 */                   .addGroup(GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
/* 356 */                     .addGap(1, 1, 1)
/* 357 */                     .addComponent(this.jLabel13, -2, 42, -2)
/* 358 */                     .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 359 */                     .addComponent(this.txtNome, -2, 276, -2)
/* 360 */                     .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 361 */                     .addComponent(this.jLabel1)
/* 362 */                     .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 363 */                     .addComponent(this.txtCpf, -2, 147, -2)
/* 364 */                     .addGap(7, 7, 7)
/* 365 */                     .addComponent(this.jLabel8)
/* 366 */                     .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 367 */                     .addComponent(this.txtTelefone))))
/* 368 */               .addContainerGap(24, 32767))
/* 369 */             .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
/* 370 */               .addGap(0, 0, 32767)
/* 371 */               .addComponent(this.jLabel14)
/* 372 */               .addGap(95, 95, 95)))));
/*     */     
/* 374 */     layout.setVerticalGroup(layout
/* 375 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 376 */         .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
/* 377 */           .addContainerGap(16, 32767)
/* 378 */           .addComponent(this.jLabel14)
/* 379 */           .addGap(18, 18, 18)
/* 380 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 381 */             .addComponent(this.jLabel13)
/* 382 */             .addComponent(this.txtNome, -2, 30, -2)
/* 383 */             .addComponent(this.jLabel8)
/* 384 */             .addComponent(this.txtTelefone, -2, 31, -2)
/* 385 */             .addComponent(this.jLabel1)
/* 386 */             .addComponent(this.txtCpf, -2, 31, -2))
/* 387 */           .addGap(23, 23, 23)
/* 388 */           .addComponent(this.jPanel1, -2, -1, -2)
/* 389 */           .addGap(25, 25, 25)
/* 390 */           .addComponent(this.jScrollPane2, -2, 110, -2)
/* 391 */           .addGap(26, 26, 26)
/* 392 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 393 */             .addComponent(this.btnRelCli, -1, -1, 32767)
/* 394 */             .addComponent(this.btnCliPes, -1, -1, 32767)
/* 395 */             .addComponent(this.btnCliEdit, -1, -1, 32767)
/* 396 */             .addComponent(this.btnCliExc, -1, -1, 32767)
/* 397 */             .addComponent(this.btnCliCad, -1, -1, 32767)
/* 398 */             .addComponent(this.btnLimpaCampo, -1, -1, 32767))
/* 399 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 400 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 401 */             .addComponent(this.jLabel3)
/* 402 */             .addComponent(this.jLabel9)
/* 403 */             .addComponent(this.jLabel10)
/* 404 */             .addComponent(this.jLabel11)
/* 405 */             .addComponent(this.jLabel12))
/* 406 */           .addGap(18, 18, 18)));
/*     */ 
/*     */     
/* 409 */     pack();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtNomeActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */   
/*     */   private void btnCliExcActionPerformed(ActionEvent evt) {
/* 418 */     remover();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliCadActionPerformed(ActionEvent evt) {
/* 423 */     cadastrar();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliPesActionPerformed(ActionEvent evt) {
/* 428 */     consultar();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliEditActionPerformed(ActionEvent evt) {
/* 433 */     atualizar();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnRelCliActionPerformed(ActionEvent evt) {
/* 438 */     RelCliente();
/*     */   }
/*     */ 
/*     */   
/*     */   private void txtNomeKeyReleased(KeyEvent evt) {
/* 443 */     pesquisar_clientes();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void btnLimpaCampoActionPerformed(ActionEvent evt) {
/* 449 */     LimpaCampo();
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
/*     */   private void cbbVeiculoActionPerformed(ActionEvent evt) {}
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
/*     */   private void cbbPagamentoActionPerformed(ActionEvent evt) {}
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
/* 498 */     String sql = "INSERT INTO loc_visitante(CPF, NOME,TEL,VEICULO,PAGAMENTO,VALOR,DATA,OBSERVACAO) VALUES (?,?,?,?,?,?,?,?)";
/*     */ 
/*     */     
/*     */     try {
/* 502 */       this.pst = this.conexao.prepareStatement(sql);
/* 503 */       this.pst.setString(1, this.txtCpf.getText());
/* 504 */       this.pst.setString(2, this.txtNome.getText());
/* 505 */       this.pst.setString(3, this.txtTelefone.getText());
/* 506 */       this.pst.setString(4, this.cbbVeiculo.getSelectedItem().toString());
/* 507 */       this.pst.setString(5, this.cbbPagamento.getSelectedItem().toString());
/* 508 */       this.pst.setString(6, this.txtValor.getText());
/* 509 */       this.pst.setString(7, this.txtData.getText());
/* 510 */       this.pst.setString(8, this.txtObs.getText());
/* 511 */       System.out.println(this.pst);
/*     */       
/* 513 */       int resultado = this.pst.executeUpdate();
/* 514 */       if (resultado == 1) {
/* 515 */         JOptionPane.showMessageDialog(null, "Cliente cadastrado");
/*     */         
/* 517 */         this.txtCpf.setText("");
/* 518 */         this.txtNome.setText((String)null);
/* 519 */         this.txtTelefone.setText((String)null);
/* 520 */         this.cbbVeiculo.setSelectedItem(null);
/* 521 */         this.cbbPagamento.setSelectedItem(null);
/* 522 */         this.txtValor.setText((String)null);
/* 523 */         this.txtData.setText((String)null);
/* 524 */         this.txtObs.setText((String)null);
/*     */       } else {
/*     */         
/* 527 */         JOptionPane.showMessageDialog(null, "Cliente não cadastrado");
/*     */       } 
/* 529 */     } catch (SQLException e) {
/* 530 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void consultar() {
/* 535 */     String sql = "SELECT * FROM loc_visitante WHERE CPF=?";
/*     */     
/*     */     try {
/* 538 */       this.pst = this.conexao.prepareStatement(sql);
/* 539 */       this.pst.setString(1, this.txtCpf.getText());
/*     */       
/* 541 */       this.rs = this.pst.executeQuery();
/*     */       
/* 543 */       if (this.rs.next()) {
/* 544 */         this.txtNome.setText(this.rs.getString("NOME"));
/* 545 */         this.txtTelefone.setText(this.rs.getString("TEL"));
/* 546 */         this.cbbVeiculo.setSelectedItem(this.rs.getString("VEICULO"));
/* 547 */         this.cbbPagamento.setSelectedItem(this.rs.getString("PAGAMENTO"));
/* 548 */         this.txtValor.setText(this.rs.getString("VALOR"));
/* 549 */         this.txtData.setText(this.rs.getString("DATA"));
/* 550 */         this.txtObs.setText(this.rs.getString("OBSERVACAO"));
/*     */       } else {
/* 552 */         JOptionPane.showMessageDialog(null, "Cliente não encontrado");
/*     */       } 
/* 554 */     } catch (SQLException e) {
/* 555 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void atualizar() {
/* 562 */     String sql = "UPDATE loc_visitante SET NOME=?,TEL=?,VEICULO=?,PAGAMENTO=?,VALOR=?,DATA=?,OBSERVACAO=? WHERE CPF=?";
/*     */ 
/*     */     
/*     */     try {
/* 566 */       this.pst = this.conexao.prepareStatement(sql);
/* 567 */       this.pst.setString(1, this.txtNome.getText());
/* 568 */       this.pst.setString(2, this.txtTelefone.getText());
/* 569 */       this.pst.setString(3, this.cbbVeiculo.getSelectedItem().toString());
/* 570 */       this.pst.setString(4, this.cbbPagamento.getSelectedItem().toString());
/* 571 */       this.pst.setString(5, this.txtValor.getText());
/* 572 */       this.pst.setString(6, this.txtData.getText());
/* 573 */       this.pst.setString(7, this.txtObs.getText());
/* 574 */       this.pst.setString(8, this.txtCpf.getText());
/* 575 */       System.out.println(this.pst);
/* 576 */       int atualizado = this.pst.executeUpdate();
/*     */       
/* 578 */       if (atualizado == 1) {
/* 579 */         JOptionPane.showMessageDialog(null, "Cliente atualizado com sucesso!");
/*     */         
/* 581 */         this.txtNome.setText((String)null);
/* 582 */         this.txtTelefone.setText((String)null);
/* 583 */         this.cbbVeiculo.setSelectedItem(null);
/* 584 */         this.cbbPagamento.setSelectedItem(null);
/* 585 */         this.txtValor.setText((String)null);
/* 586 */         this.txtData.setText((String)null);
/* 587 */         this.txtObs.setText((String)null);
/* 588 */         this.txtCpf.setText((String)null);
/*     */       } else {
/*     */         
/* 591 */         JOptionPane.showMessageDialog(null, "Cliente não encontrado");
/*     */       } 
/* 593 */     } catch (SQLException e) {
/* 594 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void remover() {
/* 601 */     int confirma = JOptionPane.showConfirmDialog(null, "Deseja  remover ?", "ATENÇÃO", 0);
/*     */     
/* 603 */     if (confirma == 0) {
/* 604 */       String sql = "DELETE FROM loc_visitante WHERE CPF=?";
/*     */       
/*     */       try {
/* 607 */         this.pst = this.conexao.prepareStatement(sql);
/* 608 */         this.pst.setString(1, this.txtCpf.getText());
/* 609 */         this.pst.executeUpdate();
/*     */         
/* 611 */         JOptionPane.showMessageDialog(null, "Cliente removido com sucesso!!!!");
/* 612 */         this.txtNome.setText((String)null);
/* 613 */         this.txtTelefone.setText((String)null);
/* 614 */         this.cbbVeiculo.setSelectedItem(null);
/* 615 */         this.cbbPagamento.setSelectedItem(null);
/* 616 */         this.txtValor.setText((String)null);
/* 617 */         this.txtData.setText((String)null);
/* 618 */         this.txtObs.setText((String)null);
/* 619 */         this.txtCpf.setText((String)null);
/*     */       }
/* 621 */       catch (Exception e) {
/* 622 */         JOptionPane.showMessageDialog(null, e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void RelCliente() {
/* 631 */     Document documentoPDF = new Document();
/* 632 */     String NmArquivo = this.txtNome.getText();
/*     */ 
/*     */     
/* 635 */     int N1 = 1 + (int)(Math.random() * 9999.0D);
/*     */     
/* 637 */     Random N2 = new Random();
/* 638 */     int numero = 1 + N2.nextInt(100);
/*     */     
/* 640 */     Date dhata = new Date();
/* 641 */     Date hora = new Date();
/* 642 */     SimpleDateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");
/* 643 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm:ss");
/* 644 */     String dataFormatada = formatar.format(dhata);
/* 645 */     String horaFormatada = formata.format(hora);
/*     */ 
/*     */     
/* 648 */     double Nrecibo = N2.nextExponential();
/* 649 */     Object Veiculo = this.cbbVeiculo.getSelectedItem();
/* 650 */     Object Pagamento = this.cbbPagamento.getSelectedItem();
/* 651 */     String Valor = this.txtValor.getText();
/* 652 */     String Observacao = this.txtObs.getText();
/* 653 */     String Data = this.txtData.getText();
/* 654 */     String Nome = this.txtNome.getText();
/* 655 */     String Cpf = this.txtCpf.getText();
/* 656 */     String Telefone = this.txtTelefone.getText();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 661 */       PdfWriter.getInstance(documentoPDF, new FileOutputStream("C:\\Users\\Headpro\\Desktop\\" + NmArquivo + ".pdf"));
/*     */ 
/*     */       
/* 664 */       documentoPDF.open();
/*     */ 
/*     */       
/* 667 */       documentoPDF.setPageSize(PageSize.A4);
/*     */       
/* 669 */       Image imagem1 = Image.getInstance("C:\\Users\\Headpro\\Documents\\Starter_BetaV1\\imagens\\golf-cart-regra.png");
/* 670 */       Image imagem2 = Image.getInstance("C:\\Users\\Headpro\\Documents\\Starter_BetaV1\\imagens\\golf-cart-fita.png");
/*     */       
/* 672 */       imagem1.scaleToFit(500.0F, 196.0F);
/* 673 */       imagem2.scaleToFit(500.0F, 196.0F);
/*     */ 
/*     */       
/* 676 */       documentoPDF.add((Element)new Paragraph("     " + Nome + " |   | RECIBO Nº : " + Nrecibo + " |   | " + horaFormatada));
/* 677 */       documentoPDF.add((Element)imagem1);
/* 678 */       documentoPDF.add((Element)new Paragraph("       1º Via Visitante | |" + Cpf + "| |" + Valor));
/* 679 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 680 */       documentoPDF.add((Element)new Paragraph("       " + Veiculo + "    Data :" + Data));
/* 681 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 682 */       documentoPDF.add((Element)new Paragraph("       Nome do visitante : " + Nome));
/* 683 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 684 */       documentoPDF.add((Element)new Paragraph("       Forma de Pagamento: " + Pagamento));
/* 685 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 686 */       documentoPDF.add((Element)new Paragraph("       Valor : " + Valor));
/* 687 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 688 */       documentoPDF.add((Element)new Paragraph("............................................................................................................................................"));
/* 689 */       documentoPDF.add((Element)new Paragraph(" "));
/* 690 */       documentoPDF.add((Element)new Paragraph("       Starter House<*>" + dataFormatada + " " + Valor + " " + Nrecibo + "<*>" + horaFormatada));
/* 691 */       documentoPDF.add((Element)imagem2);
/* 692 */       documentoPDF.add((Element)new Paragraph("       RECIBO Nº : " + Nrecibo + "                       2º Via *Starter House*"));
/* 693 */       documentoPDF.add((Element)new Paragraph("       " + Veiculo + "                                    Data : " + Data));
/* 694 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 695 */       documentoPDF.add((Element)new Paragraph("    Locador :" + Nome + "|   |Tel :" + Telefone + "|   |CPF :" + Cpf));
/* 696 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 697 */       documentoPDF.add((Element)new Paragraph("       Valor Recebido: " + Valor + " |   |Pagamento: " + Pagamento));
/* 698 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 699 */       documentoPDF.add((Element)new Paragraph("(!)" + Observacao));
/* 700 */       documentoPDF.add((Element)new Paragraph(""));
/* 701 */       documentoPDF.add((Element)new Paragraph("       Assinatura do responsável   .............................................. " + dataFormatada + "  Horário : " + horaFormatada));
/* 702 */       documentoPDF.add((Element)new Paragraph(""));
/* 703 */       documentoPDF.add((Element)imagem2);
/* 704 */       documentoPDF.add((Element)new Paragraph("       Starter House<*>" + dataFormatada + " |" + Valor + "| " + Nrecibo + "<*>" + horaFormatada));
/*     */     }
/* 706 */     catch (DocumentException de) {
/* 707 */       de.printStackTrace();
/*     */     }
/* 709 */     catch (IOException ioe) {
/* 710 */       ioe.printStackTrace();
/*     */     } finally {
/* 712 */       JOptionPane.showInternalMessageDialog(null, "Recibo salvo como: " + NmArquivo, "ATENÇÃO", 0);
/* 713 */       JOptionPane.showInternalMessageDialog(null, "NÚMERO DO RECIBO: " + Nrecibo, "Favor imprimir e assinar o recibo", 0);
/* 714 */       documentoPDF.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void pesquisar_clientes() {
/* 721 */     String sql = "SELECT Nome,Cpf,Tel,Veiculo,Pagamento,Valor,Data,Observacao FROM loc_visitante WHERE nome like ?";
/*     */     
/*     */     try {
/* 724 */       this.pst = this.conexao.prepareStatement(sql);
/* 725 */       this.pst.setString(1, this.txtNome.getText() + "%");
/* 726 */       this.rs = this.pst.executeQuery();
/* 727 */       this.tblClientes.setModel(DbUtils.resultSetToTableModel(this.rs));
/*     */     }
/* 729 */     catch (SQLException e) {
/* 730 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void buscar_dados_clientes() {
/* 736 */     int buscar = this.tblClientes.getSelectedRow();
/*     */     
/* 738 */     this.txtCpf.setText(this.tblClientes.getModel().getValueAt(buscar, 1).toString());
/* 739 */     this.txtNome.setText(this.tblClientes.getModel().getValueAt(buscar, 2).toString());
/* 740 */     this.txtTelefone.setText(this.tblClientes.getModel().getValueAt(buscar, 3).toString());
/* 741 */     this.cbbVeiculo.setSelectedItem(this.tblClientes.getModel().getValueAt(buscar, 4).toString());
/* 742 */     this.cbbPagamento.setSelectedItem(this.tblClientes.getModel().getValueAt(buscar, 5).toString());
/* 743 */     this.txtValor.setText(this.tblClientes.getModel().getValueAt(buscar, 6).toString());
/* 744 */     this.txtData.setText(this.tblClientes.getModel().getValueAt(buscar, 7).toString());
/* 745 */     this.txtObs.setText(this.tblClientes.getModel().getValueAt(buscar, 8).toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void LimpaCampo() {
/* 752 */     this.txtNome.setText("");
/* 753 */     this.txtTelefone.setText("");
/* 754 */     this.cbbVeiculo.setSelectedItem("");
/* 755 */     this.cbbPagamento.setSelectedItem("");
/* 756 */     this.txtValor.setText("");
/* 757 */     this.txtData.setText("");
/* 758 */     this.txtCpf.setText("");
/* 759 */     this.txtObs.setText("");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\TelaLocCarVisitanteAdm.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */