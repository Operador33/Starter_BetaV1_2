/*     */ package VIEW;
/*     */ import com.itextpdf.text.Document;
/*     */ import com.itextpdf.text.DocumentException;
/*     */ import com.itextpdf.text.Element;
/*     */ import com.itextpdf.text.Image;
/*     */ import com.itextpdf.text.Paragraph;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.KeyAdapter;
/*     */ import java.awt.event.KeyEvent;
/*     */ import java.io.IOException;
/*     */ import java.sql.SQLException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.ImageIcon;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JFormattedTextField;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JOptionPane;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JTable;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.LayoutStyle;
/*     */ 
/*     */ public class TelaOcorrencia extends JInternalFrame {
/*  27 */   Connection conexao = null;
/*  28 */   PreparedStatement pst = null;
/*  29 */   ResultSet rs = null; private JButton btnConsultar; private JButton btnEditar; private JButton btnExcluir; private JButton btnLimpar; private JButton btnRegistrar; private JButton btnRegistrar1; private JFormattedTextField jFormattedTextField3; private JLabel jLabel1;
/*     */   
/*     */   public TelaOcorrencia() {
/*  32 */     initComponents();
/*  33 */     this.conexao = ModuloConexao.conector();
/*     */   }
/*     */   private JLabel jLabel2; private JLabel jLabel3;
/*     */   private JLabel jLabel4;
/*     */   private JScrollPane jScrollPane1;
/*     */   private JScrollPane jScrollPane3;
/*     */   private JTable tblOcorrencia;
/*     */   private JFormattedTextField txtData;
/*     */   private JTextField txtDescricao;
/*     */   private JTextPane txtOcorrencia;
/*     */   
/*     */   private void initComponents() {
/*  45 */     this.jFormattedTextField3 = new JFormattedTextField();
/*  46 */     this.jLabel2 = new JLabel();
/*  47 */     this.jLabel3 = new JLabel();
/*  48 */     this.jLabel4 = new JLabel();
/*  49 */     this.btnExcluir = new JButton();
/*  50 */     this.btnConsultar = new JButton();
/*  51 */     this.btnRegistrar = new JButton();
/*  52 */     this.btnEditar = new JButton();
/*  53 */     this.jScrollPane1 = new JScrollPane();
/*  54 */     this.txtOcorrencia = new JTextPane();
/*  55 */     this.txtDescricao = new JTextField();
/*  56 */     this.txtData = new JFormattedTextField();
/*  57 */     this.btnRegistrar1 = new JButton();
/*  58 */     this.btnLimpar = new JButton();
/*  59 */     this.jScrollPane3 = new JScrollPane();
/*  60 */     this.tblOcorrencia = new JTable();
/*  61 */     this.jLabel1 = new JLabel();
/*     */     
/*  63 */     this.jFormattedTextField3.setText("jFormattedTextField3");
/*     */     
/*  65 */     setClosable(true);
/*  66 */     setTitle("Registros de ocorrências");
/*     */     
/*  68 */     this.jLabel2.setText("DATA");
/*     */     
/*  70 */     this.jLabel3.setText("OCORRÊNCIA");
/*     */     
/*  72 */     this.jLabel4.setText("DESCRIÇÃO");
/*     */     
/*  74 */     this.btnExcluir.setIcon(new ImageIcon(getClass().getResource("/VIEW/excluir-btn-ico50x50.png")));
/*  75 */     this.btnExcluir.setText("Excluir");
/*  76 */     this.btnExcluir.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  78 */             TelaOcorrencia.this.btnExcluirActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  82 */     this.btnConsultar.setIcon(new ImageIcon(getClass().getResource("/VIEW/pesquisar50x50.png")));
/*  83 */     this.btnConsultar.setText("Consultar");
/*  84 */     this.btnConsultar.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  86 */             TelaOcorrencia.this.btnConsultarActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  90 */     this.btnRegistrar.setIcon(new ImageIcon(getClass().getResource("/VIEW/ocorrencia50x50.png")));
/*  91 */     this.btnRegistrar.setText("Registrar");
/*  92 */     this.btnRegistrar.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  94 */             TelaOcorrencia.this.btnRegistrarActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  98 */     this.btnEditar.setIcon(new ImageIcon(getClass().getResource("/VIEW/editar50x50.png")));
/*  99 */     this.btnEditar.setText("Editar");
/* 100 */     this.btnEditar.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 102 */             TelaOcorrencia.this.btnEditarActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 106 */     this.jScrollPane1.setViewportView(this.txtOcorrencia);
/*     */     
/* 108 */     this.txtDescricao.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 110 */             TelaOcorrencia.this.txtDescricaoActionPerformed(evt);
/*     */           }
/*     */         });
/* 113 */     this.txtDescricao.addKeyListener(new KeyAdapter() {
/*     */           public void keyReleased(KeyEvent evt) {
/* 115 */             TelaOcorrencia.this.txtDescricaoKeyReleased(evt);
/*     */           }
/*     */         });
/*     */     
/*     */     try {
/* 120 */       this.txtData.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##/##/####")));
/* 121 */     } catch (ParseException ex) {
/* 122 */       ex.printStackTrace();
/*     */     } 
/* 124 */     this.txtData.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 126 */             TelaOcorrencia.this.txtDataActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 130 */     this.btnRegistrar1.setIcon(new ImageIcon(getClass().getResource("/VIEW/ficheiro-pdf50x50.png")));
/* 131 */     this.btnRegistrar1.setText("Gerar PDF");
/* 132 */     this.btnRegistrar1.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 134 */             TelaOcorrencia.this.btnRegistrar1ActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 138 */     this.btnLimpar.setIcon(new ImageIcon(getClass().getResource("/VIEW/broom50x50.png")));
/* 139 */     this.btnLimpar.setText("Limpar");
/* 140 */     this.btnLimpar.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 142 */             TelaOcorrencia.this.btnLimparActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 146 */     this.tblOcorrencia.setModel(new DefaultTableModel(new Object[][] { { null, null, null }, , { null, null, null }, , { null, null, null }, , { null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3" }));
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
/* 157 */     this.jScrollPane3.setViewportView(this.tblOcorrencia);
/*     */     
/* 159 */     this.jLabel1.setIcon(new ImageIcon(getClass().getResource("/VIEW/ocorrencia2.png")));
/*     */     
/* 161 */     GroupLayout layout = new GroupLayout(getContentPane());
/* 162 */     getContentPane().setLayout(layout);
/* 163 */     layout.setHorizontalGroup(layout
/* 164 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 165 */         .addGroup(layout.createSequentialGroup()
/* 166 */           .addContainerGap()
/* 167 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 168 */             .addGroup(layout.createSequentialGroup()
/* 169 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/* 170 */                 .addGroup(layout.createSequentialGroup()
/* 171 */                   .addGap(111, 111, 111)
/* 172 */                   .addComponent(this.btnRegistrar)
/* 173 */                   .addGap(21, 21, 21)
/* 174 */                   .addComponent(this.btnConsultar, -2, 140, -2)
/* 175 */                   .addGap(18, 18, 18)
/* 176 */                   .addComponent(this.btnExcluir, -1, 130, 32767))
/* 177 */                 .addGroup(layout.createSequentialGroup()
/* 178 */                   .addGap(0, 0, 32767)
/* 179 */                   .addComponent(this.btnEditar, -2, 133, -2)
/* 180 */                   .addGap(18, 18, 18)
/* 181 */                   .addComponent(this.btnRegistrar1, -2, 142, -2)
/* 182 */                   .addGap(18, 18, 18)
/* 183 */                   .addComponent(this.btnLimpar, -2, 133, -2)))
/* 184 */               .addGap(110, 110, 110))
/* 185 */             .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 186 */               .addGroup(layout.createSequentialGroup()
/* 187 */                 .addGap(283, 283, 283)
/* 188 */                 .addComponent(this.jLabel3))
/* 189 */               .addGroup(layout.createSequentialGroup()
/* 190 */                 .addGap(25, 25, 25)
/* 191 */                 .addComponent(this.jLabel4)
/* 192 */                 .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 193 */                 .addComponent(this.txtDescricao, -2, 396, -2)
/* 194 */                 .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 195 */                 .addComponent(this.jLabel2)
/* 196 */                 .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 197 */                 .addComponent(this.txtData, -2, 94, -2))
/* 198 */               .addGroup(layout.createSequentialGroup()
/* 199 */                 .addGap(67, 67, 67)
/* 200 */                 .addComponent(this.jLabel1))
/* 201 */               .addComponent(this.jScrollPane1)
/* 202 */               .addComponent(this.jScrollPane3, -2, 659, -2)))
/* 203 */           .addContainerGap(17, 32767)));
/*     */     
/* 205 */     layout.setVerticalGroup(layout
/* 206 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 207 */         .addGroup(layout.createSequentialGroup()
/* 208 */           .addContainerGap()
/* 209 */           .addComponent(this.jLabel1)
/* 210 */           .addGap(29, 29, 29)
/* 211 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 212 */             .addComponent(this.jLabel4)
/* 213 */             .addComponent(this.txtDescricao, -2, -1, -2)
/* 214 */             .addComponent(this.jLabel2)
/* 215 */             .addComponent(this.txtData, -2, -1, -2))
/* 216 */           .addGap(18, 18, 18)
/* 217 */           .addComponent(this.jLabel3)
/* 218 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 219 */           .addComponent(this.jScrollPane1, -2, 140, -2)
/* 220 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 221 */           .addComponent(this.jScrollPane3, -2, 114, -2)
/* 222 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 223 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 224 */             .addComponent(this.btnExcluir, GroupLayout.Alignment.TRAILING, -1, -1, 32767)
/* 225 */             .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 226 */               .addComponent(this.btnRegistrar, -2, 72, -2)
/* 227 */               .addComponent(this.btnConsultar, -2, 72, -2)))
/* 228 */           .addGap(24, 24, 24)
/* 229 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 230 */             .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 231 */               .addComponent(this.btnRegistrar1, -2, 72, -2)
/* 232 */               .addComponent(this.btnEditar, -2, 72, -2))
/* 233 */             .addComponent(this.btnLimpar, -1, -1, 32767))
/* 234 */           .addGap(25, 25, 25)));
/*     */ 
/*     */     
/* 237 */     pack();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnRegistrarActionPerformed(ActionEvent evt) {
/* 242 */     registraOcorrencia();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnConsultarActionPerformed(ActionEvent evt) {
/* 247 */     consultaOcorrencia();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnEditarActionPerformed(ActionEvent evt) {
/* 252 */     editaOcorrencia();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnExcluirActionPerformed(ActionEvent evt) {
/* 257 */     ExcluiOcorrencia();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnRegistrar1ActionPerformed(ActionEvent evt) {
/* 262 */     gerarPdf();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtDescricaoActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */ 
/*     */   
/*     */   private void btnLimparActionPerformed(ActionEvent evt) {
/* 272 */     limpar();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtDataActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtDescricaoKeyReleased(KeyEvent evt) {
/* 282 */     pesquisaOcorrencia();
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
/*     */   private void registraOcorrencia() {
/* 309 */     String sql = "INSERT INTO ocorrencias (DATA,DESCRICAO,OCORRENCIA) VALUES (?,?,?)";
/*     */ 
/*     */     
/*     */     try {
/* 313 */       this.pst = this.conexao.prepareStatement(sql);
/* 314 */       this.pst.setString(1, this.txtData.getText());
/* 315 */       this.pst.setString(2, this.txtDescricao.getText());
/* 316 */       this.pst.setString(3, this.txtOcorrencia.getText());
/*     */       
/* 318 */       System.out.println(this.pst);
/*     */       
/* 320 */       int resultado = this.pst.executeUpdate();
/* 321 */       if (resultado == 1) {
/* 322 */         JOptionPane.showMessageDialog(null, "Ocorrencia registrada com êxito!");
/*     */         
/* 324 */         this.txtData.setText("");
/* 325 */         this.txtDescricao.setText((String)null);
/* 326 */         this.txtOcorrencia.setText(null);
/*     */       } else {
/*     */         
/* 329 */         JOptionPane.showMessageDialog(null, "Ocorrência não registrada!");
/*     */       } 
/* 331 */     } catch (SQLException e) {
/* 332 */       JOptionPane.showMessageDialog(null, "Erro detectado:  ->" + e + "<- Verifique os dados inseridos");
/* 333 */       JOptionPane.showMessageDialog(null, "Certifique-se de que os dados inseridos correpondem corretamente aos campos preenchidos");
/*     */     } finally {
/*     */       
/* 336 */       System.out.println("Verifique os dados digitados");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void consultaOcorrencia() {
/* 344 */     String sql = "SELECT * FROM ocorrencias WHERE DATA =?";
/*     */     
/*     */     try {
/* 347 */       this.pst = this.conexao.prepareStatement(sql);
/* 348 */       this.pst.setString(1, this.txtData.getText());
/*     */       
/* 350 */       this.rs = this.pst.executeQuery();
/*     */       
/* 352 */       if (this.rs.next()) {
/* 353 */         this.txtData.setText(this.rs.getString("DATA"));
/* 354 */         this.txtDescricao.setText(this.rs.getString("DESCRICAO"));
/* 355 */         this.txtOcorrencia.setText(this.rs.getString("OCORRENCIA"));
/*     */       } else {
/*     */         
/* 358 */         JOptionPane.showMessageDialog(null, "Não encontrado");
/*     */       } 
/* 360 */     } catch (SQLException e) {
/* 361 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void editaOcorrencia() {
/* 369 */     String sql = "UPDATE ocorrencias SET DATA=?,DESCRICAO=?,OCORRENCIA=? WHERE DATA=?";
/*     */     
/*     */     try {
/* 372 */       this.pst = this.conexao.prepareStatement(sql);
/*     */       
/* 374 */       this.pst.setString(1, this.txtData.getText());
/* 375 */       this.pst.setString(2, this.txtDescricao.getText());
/* 376 */       this.pst.setString(3, this.txtOcorrencia.getText());
/*     */ 
/*     */       
/* 379 */       System.out.println(this.pst);
/* 380 */       int atualizado = this.pst.executeUpdate();
/*     */       
/* 382 */       if (atualizado == 1) {
/* 383 */         JOptionPane.showMessageDialog(null, "Atualizado com sucesso!");
/*     */         
/* 385 */         this.txtData.setText((String)null);
/* 386 */         this.txtDescricao.setText((String)null);
/* 387 */         this.txtOcorrencia.setText(null);
/*     */       } else {
/*     */         
/* 390 */         JOptionPane.showMessageDialog(null, "Não foi possivel editar.");
/*     */       } 
/* 392 */     } catch (SQLException e) {
/* 393 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void ExcluiOcorrencia() {
/* 401 */     int confirma = JOptionPane.showConfirmDialog(null, "Deseja  remover ?", "ATENÇÃO", 0);
/*     */     
/* 403 */     if (confirma == 0) {
/* 404 */       String sql = "DELETE FROM ocorrencias WHERE DATA=?";
/*     */       
/*     */       try {
/* 407 */         this.pst = this.conexao.prepareStatement(sql);
/* 408 */         this.pst.setString(1, this.txtData.getText());
/* 409 */         this.pst.executeUpdate();
/*     */         
/* 411 */         JOptionPane.showMessageDialog(null, "Excluído com sucesso!!!!");
/* 412 */         this.txtData.setText((String)null);
/* 413 */         this.txtDescricao.setText((String)null);
/* 414 */         this.txtOcorrencia.setText(null);
/*     */       }
/* 416 */       catch (Exception e) {
/* 417 */         JOptionPane.showMessageDialog(null, e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void gerarPdf() {
/* 429 */     Document documentoPDF = new Document();
/* 430 */     String NmArquivo = this.txtDescricao.getText();
/*     */ 
/*     */ 
/*     */     
/* 434 */     Date dhata = new Date();
/* 435 */     Date hora = new Date();
/* 436 */     SimpleDateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");
/* 437 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm:ss");
/* 438 */     String dataFormatada = formatar.format(dhata);
/* 439 */     String horaFormatada = formata.format(hora);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 444 */     String Descricao = this.txtDescricao.getText();
/* 445 */     String Ocorrencia = this.txtOcorrencia.getText();
/* 446 */     String Data = this.txtData.getText();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 452 */       PdfWriter.getInstance(documentoPDF, new FileOutputStream("C:\\Users\\Headpro\\Desktop\\" + NmArquivo + ".pdf"));
/*     */ 
/*     */       
/* 455 */       documentoPDF.open();
/*     */ 
/*     */       
/* 458 */       documentoPDF.setPageSize(PageSize.A4);
/*     */       
/* 460 */       Image ocorrencia1 = Image.getInstance("C:\\Users\\Headpro\\Documents\\Starter_BetaV1\\imagens\\ocorrencia1.png");
/*     */ 
/*     */       
/* 463 */       ocorrencia1.scaleToFit(500.0F, 196.0F);
/*     */ 
/*     */ 
/*     */       
/* 467 */       documentoPDF.add((Element)new Paragraph("     " + dataFormatada + " |      | " + horaFormatada));
/* 468 */       documentoPDF.add((Element)ocorrencia1);
/* 469 */       documentoPDF.add((Element)new Paragraph(Descricao));
/* 470 */       documentoPDF.add((Element)new Paragraph("_________________________________________________________________________"));
/* 471 */       documentoPDF.add((Element)new Paragraph(Ocorrencia));
/* 472 */       documentoPDF.add((Element)new Paragraph("=========================================================================="));
/* 473 */       documentoPDF.add((Element)new Paragraph("      Ass : ..............................................  " + dataFormatada + "   Horário : " + horaFormatada));
/* 474 */       documentoPDF.add((Element)new Paragraph(""));
/* 475 */       documentoPDF.add((Element)ocorrencia1);
/* 476 */       documentoPDF.add((Element)new Paragraph("       Starter House<*>" + dataFormatada + " <*>" + horaFormatada));
/*     */ 
/*     */       
/* 479 */       this.txtData.setText((String)null);
/* 480 */       this.txtDescricao.setText((String)null);
/* 481 */       this.txtOcorrencia.setText(null);
/*     */ 
/*     */     
/*     */     }
/* 485 */     catch (DocumentException de) {
/* 486 */       de.printStackTrace();
/*     */     }
/* 488 */     catch (IOException ioe) {
/* 489 */       ioe.printStackTrace();
/*     */     } finally {
/* 491 */       JOptionPane.showInternalMessageDialog(null, "Salvo como: " + NmArquivo, "ATENÇÃO", 0);
/*     */       
/* 493 */       documentoPDF.close();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void pesquisaOcorrencia() {
/* 501 */     String sql = "SELECT Descricao,Data,Ocorrencia FROM ocorrencias WHERE Descricao like ?";
/*     */     
/*     */     try {
/* 504 */       this.pst = this.conexao.prepareStatement(sql);
/* 505 */       this.pst.setString(1, this.txtDescricao.getText() + "%");
/* 506 */       this.rs = this.pst.executeQuery();
/* 507 */       this.tblOcorrencia.setModel(DbUtils.resultSetToTableModel(this.rs));
/*     */     }
/* 509 */     catch (SQLException e) {
/* 510 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void buscar_dados() {
/* 516 */     int buscar = this.tblOcorrencia.getSelectedRow();
/*     */     
/* 518 */     this.txtData.setText(this.tblOcorrencia.getModel().getValueAt(buscar, 1).toString());
/* 519 */     this.txtDescricao.setText(this.tblOcorrencia.getModel().getValueAt(buscar, 2).toString());
/* 520 */     this.txtOcorrencia.setText(this.tblOcorrencia.getModel().getValueAt(buscar, 3).toString());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void limpar() {
/* 528 */     this.txtData.setText("");
/* 529 */     this.txtDescricao.setText("");
/* 530 */     this.txtOcorrencia.setText("");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\TelaOcorrencia.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */