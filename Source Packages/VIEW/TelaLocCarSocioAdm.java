/*     */ package VIEW;
/*     */ import com.itextpdf.text.Document;
/*     */ import com.itextpdf.text.DocumentException;
/*     */ import com.itextpdf.text.Element;
/*     */ import com.itextpdf.text.Image;
/*     */ import com.itextpdf.text.Paragraph;
/*     */ import java.awt.Font;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.KeyEvent;
/*     */ import java.io.IOException;
/*     */ import java.sql.SQLException;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.Random;
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.ImageIcon;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JComboBox;
/*     */ import javax.swing.JFormattedTextField;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JOptionPane;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JTable;
/*     */ import javax.swing.JTextArea;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.LayoutStyle;
/*     */ import javax.swing.text.MaskFormatter;
/*     */ 
/*     */ public class TelaLocCarSocioAdm extends JInternalFrame {
/*  32 */   Connection conexao = null;
/*  33 */   PreparedStatement pst = null;
/*  34 */   ResultSet rs = null; private JButton btnCliCad; private JButton btnCliEdit; private JButton btnCliExc; private JButton btnCliPes; private JButton btnLimpaCampo; private JButton btnRelCli; private JComboBox<String> cbbPagamento; private JComboBox<String> cbbVeiculo; private JLabel jLabel1; private JLabel jLabel10; private JLabel jLabel11; private JLabel jLabel12; private JLabel jLabel13; private JLabel jLabel2; private JLabel jLabel3;
/*     */   
/*     */   public TelaLocCarSocioAdm() {
/*  37 */     initComponents();
/*  38 */     this.conexao = ModuloConexao.conector();
/*     */   }
/*     */   private JLabel jLabel4; private JLabel jLabel5; private JLabel jLabel6; private JLabel jLabel7; private JLabel jLabel8; private JLabel jLabel9; private JPanel jPanel1; private JScrollPane jScrollPane1;
/*     */   private JScrollPane jScrollPane2;
/*     */   private JTable tblClientes;
/*     */   private JFormattedTextField txtData;
/*     */   private JTextField txtNome;
/*     */   private JTextField txtNtitulo;
/*     */   private JTextArea txtObs;
/*     */   private JFormattedTextField txtValor;
/*     */   
/*     */   private void initComponents() {
/*  50 */     this.jLabel1 = new JLabel();
/*  51 */     this.txtNtitulo = new JTextField();
/*  52 */     this.txtNome = new JTextField();
/*  53 */     this.btnCliCad = new JButton();
/*  54 */     this.btnCliPes = new JButton();
/*  55 */     this.btnCliEdit = new JButton();
/*  56 */     this.btnCliExc = new JButton();
/*  57 */     this.btnRelCli = new JButton();
/*  58 */     this.jPanel1 = new JPanel();
/*  59 */     this.cbbVeiculo = new JComboBox<>();
/*  60 */     this.cbbPagamento = new JComboBox<>();
/*  61 */     this.txtData = new JFormattedTextField();
/*  62 */     this.jLabel2 = new JLabel();
/*  63 */     this.txtValor = new JFormattedTextField();
/*  64 */     this.jLabel4 = new JLabel();
/*  65 */     this.jLabel5 = new JLabel();
/*  66 */     this.jScrollPane1 = new JScrollPane();
/*  67 */     this.txtObs = new JTextArea();
/*  68 */     this.jLabel6 = new JLabel();
/*  69 */     this.jLabel7 = new JLabel();
/*  70 */     this.btnLimpaCampo = new JButton();
/*  71 */     this.jLabel3 = new JLabel();
/*  72 */     this.jScrollPane2 = new JScrollPane();
/*  73 */     this.tblClientes = new JTable();
/*  74 */     this.jLabel8 = new JLabel();
/*  75 */     this.jLabel9 = new JLabel();
/*  76 */     this.jLabel10 = new JLabel();
/*  77 */     this.jLabel11 = new JLabel();
/*  78 */     this.jLabel12 = new JLabel();
/*  79 */     this.jLabel13 = new JLabel();
/*     */     
/*  81 */     setClosable(true);
/*  82 */     setTitle("ALUGUEL DE GOLF CART PARA ASSOCIADO");
/*     */     
/*  84 */     this.jLabel1.setFont(new Font("Consolas", 1, 18));
/*  85 */     this.jLabel1.setText("TITULO");
/*     */     
/*  87 */     this.txtNtitulo.setFont(new Font("Consolas", 0, 14));
/*     */     
/*  89 */     this.txtNome.setFont(new Font("Consolas", 0, 14));
/*  90 */     this.txtNome.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  92 */             TelaLocCarSocioAdm.this.txtNomeActionPerformed(evt);
/*     */           }
/*     */         });
/*  95 */     this.txtNome.addKeyListener(new KeyAdapter() {
/*     */           public void keyReleased(KeyEvent evt) {
/*  97 */             TelaLocCarSocioAdm.this.txtNomeKeyReleased(evt);
/*     */           }
/*     */         });
/*     */     
/* 101 */     this.btnCliCad.setIcon(new ImageIcon(getClass().getResource("/VIEW/cadastrar.png")));
/* 102 */     this.btnCliCad.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 104 */             TelaLocCarSocioAdm.this.btnCliCadActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 108 */     this.btnCliPes.setIcon(new ImageIcon(getClass().getResource("/VIEW/pesquisar.png")));
/* 109 */     this.btnCliPes.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 111 */             TelaLocCarSocioAdm.this.btnCliPesActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 115 */     this.btnCliEdit.setIcon(new ImageIcon(getClass().getResource("/VIEW/editar.png")));
/* 116 */     this.btnCliEdit.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 118 */             TelaLocCarSocioAdm.this.btnCliEditActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 122 */     this.btnCliExc.setIcon(new ImageIcon(getClass().getResource("/VIEW/excluir.png")));
/* 123 */     this.btnCliExc.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 125 */             TelaLocCarSocioAdm.this.btnCliExcActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 129 */     this.btnRelCli.setIcon(new ImageIcon(getClass().getResource("/VIEW/imprimir.png")));
/* 130 */     this.btnRelCli.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 132 */             TelaLocCarSocioAdm.this.btnRelCliActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 136 */     this.jPanel1.setBorder(BorderFactory.createTitledBorder(null, "ALUGUEL DE VEÍCULO ELÉTRICO PARA SÓCIO", 0, 0, new Font("Consolas", 1, 18), new Color(0, 153, 51)));
/*     */     
/* 138 */     this.cbbVeiculo.setModel(new DefaultComboBoxModel<>(new String[] { "GOLF CART 2 LUGARES (09 BURACOS)", "GOLF CART 2 LUGARES (18 BURACOS)", "GOLF CART 2 LUGARES (36 BURACOS)", "GOLF CART 4 LUGARES (09 BURACOS)", "GOLF CART 4 LUGARES (18 BURACOS)", "GOLF CART 4 LUGARES (36 BURACOS)", "TRICICULO (09 BURACOS)", "TRICICULO (18 BURACOS)", "TRICICULO (36 BURACOS)", "MOTO ELÉTRICA (09 BURACOS)", "MOTO ELÉTRICA (18 BURACOS)", "MOTO ELÉTRICA (36 BURACOS)" }));
/* 139 */     this.cbbVeiculo.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 141 */             TelaLocCarSocioAdm.this.cbbVeiculoActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 145 */     this.cbbPagamento.setModel(new DefaultComboBoxModel<>(new String[] { "LAÇAR NA MENSALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO" }));
/* 146 */     this.cbbPagamento.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 148 */             TelaLocCarSocioAdm.this.cbbPagamentoActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*     */     try {
/* 153 */       this.txtData.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##/##/####")));
/* 154 */     } catch (ParseException ex) {
/* 155 */       ex.printStackTrace();
/*     */     } 
/* 157 */     this.txtData.setHorizontalAlignment(0);
/*     */     
/* 159 */     this.jLabel2.setFont(new Font("Consolas", 1, 18));
/* 160 */     this.jLabel2.setText("TIPO DE VEÍCULO");
/*     */     
/*     */     try {
/* 163 */       this.txtValor.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("R$###,##")));
/* 164 */     } catch (ParseException ex) {
/* 165 */       ex.printStackTrace();
/*     */     } 
/* 167 */     this.txtValor.setHorizontalAlignment(2);
/*     */     
/* 169 */     this.jLabel4.setFont(new Font("Consolas", 1, 18));
/* 170 */     this.jLabel4.setText("OBSERVAÇÕES");
/*     */     
/* 172 */     this.jLabel5.setFont(new Font("Consolas", 1, 18));
/* 173 */     this.jLabel5.setText("VALOR");
/*     */     
/* 175 */     this.txtObs.setColumns(20);
/* 176 */     this.txtObs.setRows(5);
/* 177 */     this.jScrollPane1.setViewportView(this.txtObs);
/*     */     
/* 179 */     this.jLabel6.setFont(new Font("Consolas", 1, 18));
/* 180 */     this.jLabel6.setText("DATA");
/*     */     
/* 182 */     this.jLabel7.setFont(new Font("Consolas", 1, 18));
/* 183 */     this.jLabel7.setText("FORMA DE PAGAMENTO");
/*     */     
/* 185 */     GroupLayout jPanel1Layout = new GroupLayout(this.jPanel1);
/* 186 */     this.jPanel1.setLayout(jPanel1Layout);
/* 187 */     jPanel1Layout.setHorizontalGroup(jPanel1Layout
/* 188 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 189 */         .addGroup(jPanel1Layout.createSequentialGroup()
/* 190 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/* 191 */             .addGroup(GroupLayout.Alignment.LEADING, jPanel1Layout.createSequentialGroup()
/* 192 */               .addContainerGap()
/* 193 */               .addComponent(this.jScrollPane1))
/* 194 */             .addGroup(jPanel1Layout.createSequentialGroup()
/* 195 */               .addGap(45, 45, 45)
/* 196 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 197 */                 .addComponent(this.jLabel7)
/* 198 */                 .addComponent(this.cbbPagamento, -2, 247, -2))
/* 199 */               .addGap(18, 18, 18)
/* 200 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 201 */                 .addComponent(this.jLabel4, -2, 128, -2)
/* 202 */                 .addComponent(this.cbbVeiculo, -2, 247, -2)
/* 203 */                 .addComponent(this.jLabel2, -2, 162, -2))
/* 204 */               .addGap(39, 39, 39)
/* 205 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 206 */                 .addGroup(jPanel1Layout.createSequentialGroup()
/* 207 */                   .addGap(55, 55, 55)
/* 208 */                   .addComponent(this.txtData, -2, 89, -2))
/* 209 */                 .addGroup(jPanel1Layout.createSequentialGroup()
/* 210 */                   .addComponent(this.jLabel5, -2, 50, -2)
/* 211 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 212 */                   .addComponent(this.txtValor, -2, 87, -2)))))
/* 213 */           .addContainerGap(24, 32767))
/* 214 */         .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 215 */           .addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
/* 216 */             .addContainerGap(606, 32767)
/* 217 */             .addComponent(this.jLabel6, -2, 50, -2)
/* 218 */             .addGap(105, 105, 105))));
/*     */     
/* 220 */     jPanel1Layout.setVerticalGroup(jPanel1Layout
/* 221 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 222 */         .addGroup(jPanel1Layout.createSequentialGroup()
/* 223 */           .addGap(11, 11, 11)
/* 224 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/* 225 */             .addGroup(jPanel1Layout.createSequentialGroup()
/* 226 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 227 */                 .addComponent(this.txtValor, -2, -1, -2)
/* 228 */                 .addComponent(this.jLabel5)
/* 229 */                 .addComponent(this.jLabel2)
/* 230 */                 .addComponent(this.jLabel7))
/* 231 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 232 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 233 */                 .addComponent(this.cbbPagamento, -2, -1, -2)
/* 234 */                 .addComponent(this.cbbVeiculo, -2, -1, -2))
/* 235 */               .addGap(6, 6, 6))
/* 236 */             .addComponent(this.txtData, -2, -1, -2))
/* 237 */           .addGap(18, 18, 18)
/* 238 */           .addComponent(this.jLabel4)
/* 239 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 240 */           .addComponent(this.jScrollPane1, -2, 98, -2)
/* 241 */           .addContainerGap(30, 32767))
/* 242 */         .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 243 */           .addGroup(jPanel1Layout.createSequentialGroup()
/* 244 */             .addGap(47, 47, 47)
/* 245 */             .addComponent(this.jLabel6)
/* 246 */             .addContainerGap(176, 32767))));
/*     */ 
/*     */     
/* 249 */     this.btnLimpaCampo.setText("Limpar campos");
/* 250 */     this.btnLimpaCampo.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 252 */             TelaLocCarSocioAdm.this.btnLimpaCampoActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 256 */     this.jLabel3.setFont(new Font("Consolas", 1, 18));
/* 257 */     this.jLabel3.setText("LANÇAR");
/*     */     
/* 259 */     this.tblClientes.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6" }));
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
/* 270 */     this.jScrollPane2.setViewportView(this.tblClientes);
/*     */     
/* 272 */     this.jLabel8.setFont(new Font("Consolas", 1, 18));
/* 273 */     this.jLabel8.setText("NOME");
/*     */     
/* 275 */     this.jLabel9.setFont(new Font("Consolas", 1, 18));
/* 276 */     this.jLabel9.setText("BUSCAR");
/*     */     
/* 278 */     this.jLabel10.setFont(new Font("Consolas", 1, 18));
/* 279 */     this.jLabel10.setText("EDITAR");
/*     */     
/* 281 */     this.jLabel11.setFont(new Font("Consolas", 1, 18));
/* 282 */     this.jLabel11.setText("EXCLUIR");
/*     */     
/* 284 */     this.jLabel12.setFont(new Font("Consolas", 1, 14));
/* 285 */     this.jLabel12.setText("GERAR RECIBO");
/*     */     
/* 287 */     this.jLabel13.setIcon(new ImageIcon("C:\\Users\\operador\\Documents\\NetBeansProjects\\Starter_BetaV1\\imagens\\golf-cart-fita660x.png"));
/*     */     
/* 289 */     GroupLayout layout = new GroupLayout(getContentPane());
/* 290 */     getContentPane().setLayout(layout);
/* 291 */     layout.setHorizontalGroup(layout
/* 292 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 293 */         .addGroup(layout.createSequentialGroup()
/* 294 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 295 */             .addGroup(layout.createSequentialGroup()
/* 296 */               .addGap(18, 18, 18)
/* 297 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 298 */                 .addGroup(layout.createSequentialGroup()
/* 299 */                   .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 300 */                     .addGroup(layout.createSequentialGroup()
/* 301 */                       .addComponent(this.btnCliCad, -2, 120, -2)
/* 302 */                       .addGap(18, 18, 18)
/* 303 */                       .addComponent(this.btnCliPes, -2, 120, -2)
/* 304 */                       .addGap(18, 18, 18)
/* 305 */                       .addComponent(this.btnCliEdit, -2, 121, -2)
/* 306 */                       .addGap(18, 18, 18)
/* 307 */                       .addComponent(this.btnCliExc, -2, 120, -2))
/* 308 */                     .addGroup(layout.createSequentialGroup()
/* 309 */                       .addGap(31, 31, 31)
/* 310 */                       .addComponent(this.jLabel3)
/* 311 */                       .addGap(80, 80, 80)
/* 312 */                       .addComponent(this.jLabel9)
/* 313 */                       .addGap(74, 74, 74)
/* 314 */                       .addComponent(this.jLabel10, -2, 70, -2)
/* 315 */                       .addGap(62, 62, 62)
/* 316 */                       .addComponent(this.jLabel11)))
/* 317 */                   .addGap(18, 18, 18)
/* 318 */                   .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 319 */                     .addGroup(layout.createSequentialGroup()
/* 320 */                       .addGap(10, 10, 10)
/* 321 */                       .addComponent(this.jLabel12, -2, 104, -2))
/* 322 */                     .addComponent(this.btnRelCli, -2, 123, -2))
/* 323 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 324 */                   .addComponent(this.btnLimpaCampo, -2, 121, -2))
/* 325 */                 .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/* 326 */                   .addComponent(this.jPanel1, GroupLayout.Alignment.LEADING, -1, -1, 32767)
/* 327 */                   .addComponent(this.jScrollPane2, GroupLayout.Alignment.LEADING, -1, 776, 32767))))
/* 328 */             .addGroup(layout.createSequentialGroup()
/* 329 */               .addGap(82, 82, 82)
/* 330 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/* 331 */                 .addGroup(layout.createSequentialGroup()
/* 332 */                   .addComponent(this.jLabel1)
/* 333 */                   .addGap(18, 18, 18)
/* 334 */                   .addComponent(this.txtNtitulo, -2, 91, -2)
/* 335 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/* 336 */                   .addComponent(this.jLabel8, -2, 55, -2)
/* 337 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 338 */                   .addComponent(this.txtNome, -2, 276, -2))
/* 339 */                 .addComponent(this.jLabel13))))
/* 340 */           .addContainerGap(18, 32767)));
/*     */     
/* 342 */     layout.setVerticalGroup(layout
/* 343 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 344 */         .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
/* 345 */           .addContainerGap()
/* 346 */           .addComponent(this.jLabel13, -1, -1, 32767)
/* 347 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 348 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 349 */             .addComponent(this.jLabel1)
/* 350 */             .addComponent(this.txtNtitulo, -2, 31, -2)
/* 351 */             .addComponent(this.txtNome, -2, 30, -2)
/* 352 */             .addComponent(this.jLabel8))
/* 353 */           .addGap(18, 18, 32767)
/* 354 */           .addComponent(this.jPanel1, -2, -1, -2)
/* 355 */           .addGap(25, 25, 25)
/* 356 */           .addComponent(this.jScrollPane2, -2, 110, -2)
/* 357 */           .addGap(35, 35, 35)
/* 358 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 359 */             .addComponent(this.btnRelCli, -1, -1, 32767)
/* 360 */             .addComponent(this.btnCliPes, -1, -1, 32767)
/* 361 */             .addComponent(this.btnCliEdit, -1, -1, 32767)
/* 362 */             .addComponent(this.btnCliExc, -1, -1, 32767)
/* 363 */             .addComponent(this.btnCliCad, -1, -1, 32767)
/* 364 */             .addComponent(this.btnLimpaCampo, -1, -1, 32767))
/* 365 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 366 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 367 */             .addComponent(this.jLabel3)
/* 368 */             .addComponent(this.jLabel9)
/* 369 */             .addComponent(this.jLabel10)
/* 370 */             .addComponent(this.jLabel11)
/* 371 */             .addComponent(this.jLabel12))
/* 372 */           .addGap(21, 21, 21)));
/*     */ 
/*     */     
/* 375 */     pack();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtNomeActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */   
/*     */   private void btnCliExcActionPerformed(ActionEvent evt) {
/* 384 */     remover();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliCadActionPerformed(ActionEvent evt) {
/* 389 */     cadastrar();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliPesActionPerformed(ActionEvent evt) {
/* 394 */     consultar();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliEditActionPerformed(ActionEvent evt) {
/* 399 */     atualizar();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnRelCliActionPerformed(ActionEvent evt) {
/* 404 */     RelCliente();
/*     */   }
/*     */ 
/*     */   
/*     */   private void txtNomeKeyReleased(KeyEvent evt) {
/* 409 */     pesquisar_clientes();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void btnLimpaCampoActionPerformed(ActionEvent evt) {
/* 415 */     LimpaCampo();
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
/* 462 */     String sql = "INSERT INTO loc_associado(TITULO, NOME,VEICULO,PAGAMENTO,VALOR,DATA,OBSERVACAO) VALUES (?,?,?,?,?,?,?)";
/*     */ 
/*     */     
/*     */     try {
/* 466 */       this.pst = this.conexao.prepareStatement(sql);
/* 467 */       this.pst.setString(1, this.txtNtitulo.getText());
/* 468 */       this.pst.setString(2, this.txtNome.getText());
/* 469 */       this.pst.setString(3, this.cbbVeiculo.getSelectedItem().toString());
/* 470 */       this.pst.setString(4, this.cbbPagamento.getSelectedItem().toString());
/* 471 */       this.pst.setString(5, this.txtValor.getText());
/* 472 */       this.pst.setString(6, this.txtData.getText());
/* 473 */       this.pst.setString(7, this.txtObs.getText());
/* 474 */       System.out.println(this.pst);
/*     */       
/* 476 */       String NmArquivo = this.txtNome.getText();
/*     */       
/* 478 */       int resultado = this.pst.executeUpdate();
/* 479 */       if (resultado == 1) {
/* 480 */         JOptionPane.showMessageDialog(null, "ALUGUEL DE GOLF CART REGISTRADO :" + NmArquivo);
/*     */         
/* 482 */         this.txtNtitulo.setText("");
/* 483 */         this.txtNome.setText((String)null);
/* 484 */         this.cbbVeiculo.setSelectedItem(null);
/* 485 */         this.cbbPagamento.setSelectedItem(null);
/* 486 */         this.txtValor.setText((String)null);
/* 487 */         this.txtData.setText((String)null);
/* 488 */         this.txtObs.setText((String)null);
/*     */       } else {
/*     */         
/* 491 */         JOptionPane.showMessageDialog(null, "ALUGUEL DE GOLF CART NÃO PODE SER REGISTRADO");
/*     */       } 
/* 493 */     } catch (SQLException e) {
/* 494 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void consultar() {
/* 499 */     String sql = "SELECT * FROM loc_associado WHERE TITULO=?";
/*     */     
/*     */     try {
/* 502 */       this.pst = this.conexao.prepareStatement(sql);
/* 503 */       this.pst.setString(1, this.txtNtitulo.getText());
/*     */       
/* 505 */       this.rs = this.pst.executeQuery();
/*     */       
/* 507 */       if (this.rs.next()) {
/* 508 */         this.txtNome.setText(this.rs.getString("NOME"));
/* 509 */         this.cbbVeiculo.setSelectedItem(this.rs.getString("VEICULO"));
/* 510 */         this.cbbPagamento.setSelectedItem(this.rs.getString("PAGAMENTO"));
/* 511 */         this.txtValor.setText(this.rs.getString("VALOR"));
/* 512 */         this.txtData.setText(this.rs.getString("DATA"));
/* 513 */         this.txtObs.setText(this.rs.getString("OBSERVACAO"));
/*     */       } else {
/* 515 */         JOptionPane.showMessageDialog(null, "Não encontrado");
/*     */       } 
/* 517 */     } catch (SQLException e) {
/* 518 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void atualizar() {
/* 525 */     String sql = "UPDATE loc_associado SET NOME=?,VEICULO=?,PAGAMENTO=?,VALOR=?,DATA=?,OBSERVACAO=? WHERE TITULO=?";
/*     */ 
/*     */     
/*     */     try {
/* 529 */       this.pst = this.conexao.prepareStatement(sql);
/* 530 */       this.pst.setString(1, this.txtNome.getText());
/* 531 */       this.pst.setString(2, this.cbbVeiculo.getSelectedItem().toString());
/* 532 */       this.pst.setString(3, this.cbbPagamento.getSelectedItem().toString());
/* 533 */       this.pst.setString(4, this.txtValor.getText());
/* 534 */       this.pst.setString(5, this.txtData.getText());
/* 535 */       this.pst.setString(6, this.txtObs.getText());
/* 536 */       this.pst.setString(7, this.txtNtitulo.getText());
/* 537 */       System.out.println(this.pst);
/* 538 */       int atualizado = this.pst.executeUpdate();
/*     */       
/* 540 */       if (atualizado == 1) {
/* 541 */         JOptionPane.showMessageDialog(null, "Atualizado com sucesso!");
/*     */         
/* 543 */         this.txtNome.setText((String)null);
/* 544 */         this.cbbVeiculo.setSelectedItem(null);
/* 545 */         this.cbbPagamento.setSelectedItem(null);
/* 546 */         this.txtValor.setText((String)null);
/* 547 */         this.txtData.setText((String)null);
/* 548 */         this.txtObs.setText((String)null);
/* 549 */         this.txtNtitulo.setText((String)null);
/*     */       } else {
/*     */         
/* 552 */         JOptionPane.showMessageDialog(null, "Não encontrado");
/*     */       } 
/* 554 */     } catch (SQLException e) {
/* 555 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void remover() {
/* 562 */     int confirma = JOptionPane.showConfirmDialog(null, "Deseja  remover ?", "ATENÇÃO", 0);
/*     */     
/* 564 */     if (confirma == 0) {
/* 565 */       String sql = "DELETE FROM loc_associado WHERE TITULO=?";
/*     */       
/*     */       try {
/* 568 */         this.pst = this.conexao.prepareStatement(sql);
/* 569 */         this.pst.setString(1, this.txtNtitulo.getText());
/* 570 */         this.pst.executeUpdate();
/*     */         
/* 572 */         JOptionPane.showMessageDialog(null, "Removido com sucesso!!!!");
/* 573 */         this.txtNome.setText((String)null);
/* 574 */         this.cbbVeiculo.setSelectedItem(null);
/* 575 */         this.cbbPagamento.setSelectedItem(null);
/* 576 */         this.txtValor.setText((String)null);
/* 577 */         this.txtData.setText((String)null);
/* 578 */         this.txtObs.setText((String)null);
/* 579 */         this.txtNtitulo.setText((String)null);
/*     */       }
/* 581 */       catch (Exception e) {
/* 582 */         JOptionPane.showMessageDialog(null, e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void RelCliente() {
/* 591 */     Document documentoPDF = new Document();
/* 592 */     String NmArquivo = this.txtNome.getText();
/*     */ 
/*     */     
/* 595 */     int N1 = 1 + (int)(Math.random() * 9999.0D);
/*     */     
/* 597 */     Random N2 = new Random();
/* 598 */     int numero = 1 + N2.nextInt(100);
/*     */     
/* 600 */     Date dhata = new Date();
/* 601 */     Date hora = new Date();
/* 602 */     SimpleDateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");
/* 603 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm:ss");
/* 604 */     String dataFormatada = formatar.format(dhata);
/* 605 */     String horaFormatada = formata.format(hora);
/*     */ 
/*     */     
/* 608 */     double Nrecibo = N2.nextExponential();
/* 609 */     Object Veiculo = this.cbbVeiculo.getSelectedItem();
/* 610 */     Object Pagamento = this.cbbPagamento.getSelectedItem();
/* 611 */     String Valor = this.txtValor.getText();
/* 612 */     String Observacao = this.txtObs.getText();
/* 613 */     String Data = this.txtData.getText();
/* 614 */     String Nome = this.txtNome.getText();
/* 615 */     String Titulo = this.txtNtitulo.getText();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 620 */       PdfWriter.getInstance(documentoPDF, new FileOutputStream("C:\\Users\\Headpro\\Desktop\\GREEN_FEE" + NmArquivo + "," + Nrecibo + ".pdf"));
/*     */ 
/*     */       
/* 623 */       documentoPDF.open();
/*     */ 
/*     */       
/* 626 */       documentoPDF.setPageSize(PageSize.A4);
/*     */       
/* 628 */       Image imagem1 = Image.getInstance("C:\\Users\\Headpro\\Documents\\Starter_BetaV1\\imagens\\golf-cart-regra.png");
/* 629 */       Image imagem2 = Image.getInstance("C:\\Users\\Headpro\\Documents\\Starter_BetaV1\\imagens\\golf-cart-fita.png");
/*     */       
/* 631 */       imagem1.scaleToFit(500.0F, 196.0F);
/* 632 */       imagem2.scaleToFit(500.0F, 196.0F);
/*     */ 
/*     */       
/* 635 */       documentoPDF.add((Element)new Paragraph("     " + Nome + " |   | RECIBO Nº : " + Nrecibo + " |   | " + horaFormatada));
/* 636 */       documentoPDF.add((Element)imagem1);
/* 637 */       documentoPDF.add((Element)new Paragraph("       1º Via Sócio | |" + Titulo + "| |" + Valor));
/* 638 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 639 */       documentoPDF.add((Element)new Paragraph("       " + Veiculo + "    Data :" + Data));
/* 640 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 641 */       documentoPDF.add((Element)new Paragraph("       Nome do sócio : " + Nome));
/* 642 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 643 */       documentoPDF.add((Element)new Paragraph("       Forma de Pagamento: " + Pagamento));
/* 644 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 645 */       documentoPDF.add((Element)new Paragraph("       Valor : " + Valor));
/* 646 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 647 */       documentoPDF.add((Element)new Paragraph("(Starter)Ass:................................................................................................................................."));
/* 648 */       documentoPDF.add((Element)new Paragraph(" "));
/* 649 */       documentoPDF.add((Element)new Paragraph("       Starter House<*>" + dataFormatada + " " + Valor + " " + Nrecibo + "<*>" + horaFormatada));
/* 650 */       documentoPDF.add((Element)imagem2);
/* 651 */       documentoPDF.add((Element)new Paragraph("       RECIBO Nº : " + Nrecibo + "                          2º Via  Starter House "));
/* 652 */       documentoPDF.add((Element)new Paragraph("       " + Veiculo + "                                    Data : " + Data));
/* 653 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 654 */       documentoPDF.add((Element)new Paragraph("     Sócio :" + Nome + "                           NºTITULO :" + Titulo));
/* 655 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 656 */       documentoPDF.add((Element)new Paragraph("     Valor : " + Valor + "                           Pagamento: " + Pagamento));
/* 657 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 658 */       documentoPDF.add((Element)new Paragraph("(" + Observacao + ")"));
/* 659 */       documentoPDF.add((Element)new Paragraph(""));
/* 660 */       documentoPDF.add((Element)new Paragraph("       (Sócio)Ass : ............................................  Horário : " + horaFormatada));
/* 661 */       documentoPDF.add((Element)new Paragraph(""));
/* 662 */       documentoPDF.add((Element)imagem2);
/* 663 */       documentoPDF.add((Element)new Paragraph("       Starter House<*>" + dataFormatada + " |" + Valor + "| " + Nrecibo + "<*>" + horaFormatada));
/*     */     }
/* 665 */     catch (DocumentException de) {
/* 666 */       de.printStackTrace();
/*     */     }
/* 668 */     catch (IOException ioe) {
/* 669 */       ioe.printStackTrace();
/*     */     } finally {
/* 671 */       JOptionPane.showInternalMessageDialog(null, "Recibo salvo como: " + NmArquivo, "ATENÇÃO - SOLICITAR ASSINATURA DO SÓCIO NO RECIBO", 0);
/* 672 */       JOptionPane.showInternalMessageDialog(null, "NÚMERO DO RECIBO: " + Nrecibo, "FAVOR IMPRIMIR E ASSINAR", 0);
/* 673 */       documentoPDF.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void pesquisar_clientes() {
/* 679 */     String sql = "SELECT Nome,Titulo,Veiculo,Pagamento,Valor,Data,Observacao FROM loc_associado WHERE nome like ?";
/*     */     
/*     */     try {
/* 682 */       this.pst = this.conexao.prepareStatement(sql);
/* 683 */       this.pst.setString(1, this.txtNome.getText() + "%");
/* 684 */       this.rs = this.pst.executeQuery();
/* 685 */       this.tblClientes.setModel(DbUtils.resultSetToTableModel(this.rs));
/*     */     }
/* 687 */     catch (SQLException e) {
/* 688 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void buscar_dados_clientes() {
/* 694 */     int buscar = this.tblClientes.getSelectedRow();
/*     */     
/* 696 */     this.txtNtitulo.setText(this.tblClientes.getModel().getValueAt(buscar, 1).toString());
/* 697 */     this.txtNome.setText(this.tblClientes.getModel().getValueAt(buscar, 2).toString());
/* 698 */     this.cbbVeiculo.setSelectedItem(this.tblClientes.getModel().getValueAt(buscar, 3).toString());
/* 699 */     this.cbbPagamento.setSelectedItem(this.tblClientes.getModel().getValueAt(buscar, 4).toString());
/* 700 */     this.txtValor.setText(this.tblClientes.getModel().getValueAt(buscar, 5).toString());
/* 701 */     this.txtData.setText(this.tblClientes.getModel().getValueAt(buscar, 6).toString());
/* 702 */     this.txtObs.setText(this.tblClientes.getModel().getValueAt(buscar, 7).toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void LimpaCampo() {
/* 709 */     this.txtNome.setText("");
/* 710 */     this.cbbVeiculo.setSelectedItem("");
/* 711 */     this.cbbPagamento.setSelectedItem("");
/* 712 */     this.txtValor.setText("");
/* 713 */     this.txtData.setText("");
/* 714 */     this.txtNtitulo.setText("");
/* 715 */     this.txtObs.setText("");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\TelaLocCarSocioAdm.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */