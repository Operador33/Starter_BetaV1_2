/*     */ package VIEW;
/*     */ 
/*     */ import DAL.ModuloConexao;
/*     */ import java.awt.Color;
/*     */ import java.awt.Font;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.InputMethodEvent;
/*     */ import java.awt.event.InputMethodListener;
/*     */ import java.awt.event.KeyAdapter;
/*     */ import java.awt.event.KeyEvent;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import javax.swing.BorderFactory;
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.ImageIcon;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JInternalFrame;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JOptionPane;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.JScrollPane;
/*     */ import javax.swing.JTabbedPane;
/*     */ import javax.swing.JTable;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.LayoutStyle;
/*     */ import javax.swing.table.DefaultTableModel;
/*     */ import net.proteanit.sql.DbUtils;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TelaConsultaConviteGreenFee
/*     */   extends JInternalFrame
/*     */ {
/*  43 */   Connection conexao = null;
/*  44 */   PreparedStatement pst = null;
/*  45 */   ResultSet rs = null; private JButton jButton4; private JButton jButton5; private JButton jButton8;
/*     */   
/*     */   public TelaConsultaConviteGreenFee() {
/*  48 */     initComponents();
/*  49 */     this.conexao = ModuloConexao.conector();
/*     */   }
/*     */   private JLabel jLabel1; private JLabel jLabel2; private JPanel jPanel5;
/*     */   private JScrollPane jScrollPane2;
/*     */   private JScrollPane jScrollPane3;
/*     */   private JTabbedPane jTabbedPane1;
/*     */   private JTextField jTextField1;
/*     */   private JTextField jTextField2;
/*     */   private JTable tblConsultaGreenfee;
/*     */   private JTable tblConsultaGreenfee1;
/*     */   
/*     */   private void initComponents() {
/*  61 */     this.jTabbedPane1 = new JTabbedPane();
/*  62 */     this.jPanel5 = new JPanel();
/*  63 */     this.jButton4 = new JButton();
/*  64 */     this.jButton5 = new JButton();
/*  65 */     this.jScrollPane2 = new JScrollPane();
/*  66 */     this.tblConsultaGreenfee = new JTable();
/*  67 */     this.jTextField1 = new JTextField();
/*  68 */     this.jTextField2 = new JTextField();
/*  69 */     this.jButton8 = new JButton();
/*  70 */     this.jScrollPane3 = new JScrollPane();
/*  71 */     this.tblConsultaGreenfee1 = new JTable();
/*  72 */     this.jLabel2 = new JLabel();
/*  73 */     this.jLabel1 = new JLabel();
/*     */     
/*  75 */     setClosable(true);
/*  76 */     setIconifiable(true);
/*  77 */     setTitle("CONTROLE DE GREEN FEE - CLUBE DE GOLFE DE BRASÍLIA ");
/*  78 */     addInputMethodListener(new InputMethodListener() {
/*     */           public void caretPositionChanged(InputMethodEvent evt) {
/*  80 */             TelaConsultaConviteGreenFee.this.formCaretPositionChanged(evt);
/*     */           }
/*     */ 
/*     */           
/*     */           public void inputMethodTextChanged(InputMethodEvent evt) {}
/*     */         });
/*  86 */     this.jTabbedPane1.setBorder(BorderFactory.createBevelBorder(0, null, Color.lightGray, null, null));
/*     */     
/*  88 */     this.jButton4.setText("BUSCAR");
/*  89 */     this.jButton4.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  91 */             TelaConsultaConviteGreenFee.this.jButton4ActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  95 */     this.jButton5.setText("LIMPAR");
/*  96 */     this.jButton5.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  98 */             TelaConsultaConviteGreenFee.this.jButton5ActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 102 */     this.tblConsultaGreenfee.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6" }));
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
/* 115 */     this.jScrollPane2.setViewportView(this.tblConsultaGreenfee);
/*     */     
/* 117 */     this.jTextField1.setBorder(BorderFactory.createTitledBorder(null, "NOME", 2, 0));
/* 118 */     this.jTextField1.addKeyListener(new KeyAdapter() {
/*     */           public void keyReleased(KeyEvent evt) {
/* 120 */             TelaConsultaConviteGreenFee.this.jTextField1KeyReleased(evt);
/*     */           }
/*     */         });
/*     */     
/* 124 */     this.jTextField2.setBorder(BorderFactory.createTitledBorder(null, "CPF", 2, 0));
/* 125 */     this.jTextField2.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 127 */             TelaConsultaConviteGreenFee.this.jTextField2ActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 131 */     this.jButton8.setFont(new Font("Segoe UI", 1, 10));
/* 132 */     this.jButton8.setForeground(new Color(204, 0, 51));
/* 133 */     this.jButton8.setText("RESETAR CONVITES");
/* 134 */     this.jButton8.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 136 */             TelaConsultaConviteGreenFee.this.jButton8ActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 140 */     this.tblConsultaGreenfee1.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null }, , { null, null, null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4", "Title 5", "Title 6" }));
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
/* 153 */     this.jScrollPane3.setViewportView(this.tblConsultaGreenfee1);
/*     */     
/* 155 */     GroupLayout jPanel5Layout = new GroupLayout(this.jPanel5);
/* 156 */     this.jPanel5.setLayout(jPanel5Layout);
/* 157 */     jPanel5Layout.setHorizontalGroup(jPanel5Layout
/* 158 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 159 */         .addGroup(jPanel5Layout.createSequentialGroup()
/* 160 */           .addGroup(jPanel5Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 161 */             .addGroup(jPanel5Layout.createSequentialGroup()
/* 162 */               .addGap(1, 1, 1)
/* 163 */               .addComponent(this.jTextField1, -2, 206, -2)
/* 164 */               .addGap(6, 6, 6)
/* 165 */               .addComponent(this.jTextField2)
/* 166 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 167 */               .addComponent(this.jButton8)
/* 168 */               .addGap(1, 1, 1))
/* 169 */             .addGroup(GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
/* 170 */               .addContainerGap(-1, 32767)
/* 171 */               .addComponent(this.jButton4, -2, 124, -2)
/* 172 */               .addGap(18, 18, 18)
/* 173 */               .addComponent(this.jButton5, -2, 95, -2))
/* 174 */             .addComponent(this.jScrollPane2, -1, 478, 32767)
/* 175 */             .addComponent(this.jScrollPane3))
/* 176 */           .addContainerGap()));
/*     */     
/* 178 */     jPanel5Layout.setVerticalGroup(jPanel5Layout
/* 179 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 180 */         .addGroup(jPanel5Layout.createSequentialGroup()
/* 181 */           .addContainerGap()
/* 182 */           .addGroup(jPanel5Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 183 */             .addGroup(jPanel5Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 184 */               .addComponent(this.jTextField1, -2, -1, -2)
/* 185 */               .addComponent(this.jTextField2, -2, -1, -2))
/* 186 */             .addComponent(this.jButton8, -2, 38, -2))
/* 187 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 188 */           .addComponent(this.jScrollPane2, -2, 140, -2)
/* 189 */           .addGap(18, 18, 18)
/* 190 */           .addComponent(this.jScrollPane3, -2, 140, -2)
/* 191 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 192 */           .addGroup(jPanel5Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 193 */             .addComponent(this.jButton5, -1, 45, 32767)
/* 194 */             .addComponent(this.jButton4, -1, -1, 32767))
/* 195 */           .addContainerGap()));
/*     */ 
/*     */     
/* 198 */     this.jTabbedPane1.addTab("CONSULTA DE CONVITES DE GREEN FEE", this.jPanel5);
/*     */     
/* 200 */     this.jLabel2.setHorizontalAlignment(0);
/* 201 */     this.jLabel2.setIcon(new ImageIcon(getClass().getResource("/VIEW/tarjaGreenFeeConvite.png")));
/*     */     
/* 203 */     this.jLabel1.setFont(new Font("Arial", 1, 12));
/* 204 */     this.jLabel1.setForeground(new Color(204, 51, 0));
/* 205 */     this.jLabel1.setHorizontalAlignment(0);
/* 206 */     this.jLabel1.setBorder(BorderFactory.createBevelBorder(0, null, Color.lightGray, null, null));
/*     */     
/* 208 */     GroupLayout layout = new GroupLayout(getContentPane());
/* 209 */     getContentPane().setLayout(layout);
/* 210 */     layout.setHorizontalGroup(layout
/* 211 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 212 */         .addGroup(layout.createSequentialGroup()
/* 213 */           .addContainerGap()
/* 214 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 215 */             .addGroup(layout.createSequentialGroup()
/* 216 */               .addComponent(this.jLabel2)
/* 217 */               .addGap(0, 0, 32767))
/* 218 */             .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
/* 219 */               .addGap(0, 0, 32767)
/* 220 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 221 */                 .addComponent(this.jLabel1, GroupLayout.Alignment.TRAILING, -2, 499, -2)
/* 222 */                 .addComponent(this.jTabbedPane1, GroupLayout.Alignment.TRAILING, -2, 499, -2))))
/* 223 */           .addContainerGap()));
/*     */     
/* 225 */     layout.setVerticalGroup(layout
/* 226 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 227 */         .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
/* 228 */           .addComponent(this.jLabel2, -2, 82, -2)
/* 229 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 230 */           .addComponent(this.jLabel1, -2, 42, -2)
/* 231 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 232 */           .addComponent(this.jTabbedPane1)));
/*     */ 
/*     */     
/* 235 */     pack();
/*     */   }
/*     */ 
/*     */   
/*     */   private void formCaretPositionChanged(InputMethodEvent evt) {}
/*     */ 
/*     */   
/*     */   private void jButton4ActionPerformed(ActionEvent evt) {
/*     */     try {
/* 244 */       consultar();
/* 245 */     } catch (SQLException ex) {
/* 246 */       Logger.getLogger(TelaConsultaConviteGreenFee.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void jButton5ActionPerformed(ActionEvent evt) {
/* 251 */     limparCampos();
/*     */   }
/*     */   
/*     */   private void jTextField1KeyReleased(KeyEvent evt) {
/* 255 */     buscarPorNome();
/*     */   }
/*     */   
/*     */   private void jTextField2ActionPerformed(ActionEvent evt) {
/* 259 */     buscarPorCpf();
/*     */   }
/*     */   
/*     */   private void jButton8ActionPerformed(ActionEvent evt) {
/* 263 */     resetarContagem();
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
/*     */   private void consultar() throws SQLException {
/* 284 */     String sql = "SELECT COUNT(N_DOC) AS total_convites FROM green_fee_visitante_convidado WHERE N_DOC=?";
/*     */     
/* 286 */     this.pst = this.conexao.prepareStatement(sql);
/* 287 */     this.pst.setString(1, this.jTextField2.getText());
/* 288 */     this.rs = this.pst.executeQuery();
/* 289 */     if (this.rs.next()) {
/* 290 */       String total = this.rs.getString("total_convites");
/* 291 */       String totalConvites = "Foram encontrados " + total + " convites utilizados no Nº de documento informado";
/*     */       
/* 293 */       this.jLabel1.setText(totalConvites);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void buscarPorNome() {
/* 300 */     String sql = "SELECT CONVIDADO,N_DOC,DATA FROM  green_fee_visitante_convidado WHERE CONVIDADO like ?";
/*     */     
/*     */     try {
/* 303 */       this.pst = this.conexao.prepareStatement(sql);
/* 304 */       this.pst.setString(1, this.jTextField1.getText() + "%");
/* 305 */       this.rs = this.pst.executeQuery();
/* 306 */       this.tblConsultaGreenfee.setModel(DbUtils.resultSetToTableModel(this.rs));
/*     */       
/* 308 */       if (this.rs.next());
/*     */ 
/*     */     
/*     */     }
/* 312 */     catch (SQLException e) {
/* 313 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void buscarPorCpf() {
/* 319 */     String sql = "SELECT CONVIDADO,DOCUMENTO,N_DOC,DATA FROM  green_fee_visitante_convidado WHERE N_DOC like ?";
/*     */     
/*     */     try {
/* 322 */       this.pst = this.conexao.prepareStatement(sql);
/* 323 */       this.pst.setString(1, this.jTextField2.getText() + "%");
/* 324 */       this.rs = this.pst.executeQuery();
/* 325 */       this.tblConsultaGreenfee.setModel(DbUtils.resultSetToTableModel(this.rs));
/*     */       
/* 327 */       consultar();
/* 328 */       buscaGrenfeee();
/* 329 */       if (this.rs.next());
/*     */ 
/*     */     
/*     */     }
/* 333 */     catch (SQLException e) {
/* 334 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void limparCampos() {
/* 341 */     String sql = "SELECT CONVIDADO,DOCUMENTO,N_DOC,DATA FROM  green_fee_visitante_convidado WHERE N_DOC like ?";
/*     */     
/*     */     try {
/* 344 */       this.pst = this.conexao.prepareStatement(sql);
/* 345 */       this.pst.setString(1, " %");
/* 346 */       this.rs = this.pst.executeQuery();
/* 347 */       this.tblConsultaGreenfee.setModel(DbUtils.resultSetToTableModel(this.rs));
/* 348 */       this.tblConsultaGreenfee1.setModel(DbUtils.resultSetToTableModel(this.rs));
/*     */       
/* 350 */       this.jTextField1.setText("");
/* 351 */       this.jTextField2.setText("");
/* 352 */       this.jLabel1.setText("");
/*     */       
/* 354 */       if (this.rs.next());
/*     */ 
/*     */     
/*     */     }
/* 358 */     catch (SQLException e) {
/* 359 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void buscaGrenfeee() {
/* 365 */     String sql = "SELECT GREEN_FEE,DATA,HORA,N_DOC FROM  green_fee_visitante_convidado WHERE N_DOC like ?";
/*     */     
/*     */     try {
/* 368 */       this.pst = this.conexao.prepareStatement(sql);
/* 369 */       this.pst.setString(1, this.jTextField2.getText() + "%");
/* 370 */       this.rs = this.pst.executeQuery();
/* 371 */       this.tblConsultaGreenfee1.setModel(DbUtils.resultSetToTableModel(this.rs));
/*     */       
/* 373 */       this.tblConsultaGreenfee1.getColumnModel().getColumn(0).setPreferredWidth(200);
/* 374 */       this.tblConsultaGreenfee1.getColumnModel().getColumn(1).setPreferredWidth(6);
/* 375 */       this.tblConsultaGreenfee1.getColumnModel().getColumn(2).setPreferredWidth(5);
/* 376 */       this.tblConsultaGreenfee1.getColumnModel().getColumn(3).setPreferredWidth(4);
/*     */       
/* 378 */       if (this.rs.next());
/*     */ 
/*     */     
/*     */     }
/* 382 */     catch (SQLException e) {
/* 383 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void resetarContagem() {
/* 390 */     Date dhata = new Date();
/* 391 */     SimpleDateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");
/* 392 */     String dataFormatada = formatar.format(dhata);
/*     */     
/* 394 */     Date hora = new Date();
/* 395 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 396 */     String horaFormatada = formata.format(hora);
/*     */     
/* 398 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº DE DOCUMENTO\n", "RESETAR", 3);
/* 399 */     String Resp = JOptionPane.showInputDialog(null, "INFORME O NOME DO RESPONSÁVEL POR REINICIAR A CONTAGEM\n", "RESETAR", 3);
/*     */     
/* 401 */     String sql = "UPDATE green_fee_visitante_convidado SET DOCUMENTO=?,N_DOC=? WHERE N_DOC=?";
/*     */ 
/*     */     
/*     */     try {
/* 405 */       this.pst = this.conexao.prepareStatement(sql);
/* 406 */       this.pst.setString(1, "Resetado em-\n" + dataFormatada + "\n" + horaFormatada + "\n " + Resp);
/* 407 */       this.pst.setString(2, "Resetado em-\n" + dataFormatada + "\n" + horaFormatada + "\n " + Resp);
/* 408 */       this.pst.setString(3, Cpf);
/*     */       
/* 410 */       System.out.println(this.pst);
/* 411 */       int atualizado = this.pst.executeUpdate();
/*     */       
/* 413 */       if (atualizado == 1) {
/* 414 */         JOptionPane.showMessageDialog(null, "A CONTAGEM PARA " + Cpf + " FOI REINICIADA", "CONTAGEM DE CONVITE", -1);
/*     */       }
/*     */       else {
/*     */         
/* 418 */         JOptionPane.showMessageDialog(null, "A CONTAGEM NÃO FOI REINICIADA\n VERIFIQUE O NÚMERO INFORMADO", "CONTAGEM DE CONVITE", -1);
/*     */       }
/*     */     
/* 421 */     } catch (SQLException e) {
/* 422 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\TelaConsultaConviteGreenFee.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */