/*     */ package VIEW;
/*     */ 
/*     */ import DAL.ModuloConexao;
/*     */ import java.awt.Color;
/*     */ import java.awt.Font;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.KeyAdapter;
/*     */ import java.awt.event.KeyEvent;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.text.ParseException;
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JFormattedTextField;
/*     */ import javax.swing.JInternalFrame;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JMenuBar;
/*     */ import javax.swing.JOptionPane;
/*     */ import javax.swing.JPasswordField;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.LayoutStyle;
/*     */ import javax.swing.text.DefaultFormatterFactory;
/*     */ import javax.swing.text.MaskFormatter;
/*     */ 
/*     */ 
/*     */ public class TelaControleUsuariosAdm
/*     */   extends JInternalFrame
/*     */ {
/*  32 */   Connection conexao = null;
/*  33 */   PreparedStatement pst = null; private JButton btnCliCad; private JButton btnCliEdit;
/*  34 */   ResultSet rs = null; private JButton btnCliExc;
/*     */   
/*     */   public TelaControleUsuariosAdm() {
/*  37 */     initComponents();
/*  38 */     this.conexao = ModuloConexao.conector();
/*     */   }
/*     */   private JButton btnCliPes; private JLabel jLabel1;
/*     */   private JLabel jLabel13;
/*     */   private JLabel jLabel2;
/*     */   private JLabel jLabel8;
/*     */   private JMenuBar jMenuBar1;
/*     */   private JFormattedTextField txtCpf;
/*     */   private JTextField txtNome;
/*     */   private JPasswordField txtSenha;
/*     */   
/*     */   private void initComponents() {
/*  50 */     this.jLabel1 = new JLabel();
/*  51 */     this.txtNome = new JTextField();
/*  52 */     this.btnCliCad = new JButton();
/*  53 */     this.btnCliPes = new JButton();
/*  54 */     this.btnCliEdit = new JButton();
/*  55 */     this.btnCliExc = new JButton();
/*  56 */     this.jLabel8 = new JLabel();
/*  57 */     this.txtSenha = new JPasswordField();
/*  58 */     this.txtCpf = new JFormattedTextField();
/*  59 */     this.jLabel13 = new JLabel();
/*  60 */     this.jLabel2 = new JLabel();
/*  61 */     this.jMenuBar1 = new JMenuBar();
/*     */     
/*  63 */     setClosable(true);
/*  64 */     setTitle("CONTROLE DE ACESSO ADMNISTRATIVO");
/*     */     
/*  66 */     this.jLabel1.setFont(new Font("Consolas", 1, 18));
/*  67 */     this.jLabel1.setText("CPF");
/*     */     
/*  69 */     this.txtNome.setFont(new Font("Consolas", 0, 14));
/*  70 */     this.txtNome.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  72 */             TelaControleUsuariosAdm.this.txtNomeActionPerformed(evt);
/*     */           }
/*     */         });
/*  75 */     this.txtNome.addKeyListener(new KeyAdapter() {
/*     */           public void keyReleased(KeyEvent evt) {
/*  77 */             TelaControleUsuariosAdm.this.txtNomeKeyReleased(evt);
/*     */           }
/*     */         });
/*     */     
/*  81 */     this.btnCliCad.setFont(new Font("Segoe UI", 1, 14));
/*  82 */     this.btnCliCad.setText("CADASTRAR");
/*  83 */     this.btnCliCad.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  85 */             TelaControleUsuariosAdm.this.btnCliCadActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  89 */     this.btnCliPes.setFont(new Font("Segoe UI", 1, 14));
/*  90 */     this.btnCliPes.setText("BUSCAR");
/*  91 */     this.btnCliPes.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  93 */             TelaControleUsuariosAdm.this.btnCliPesActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  97 */     this.btnCliEdit.setFont(new Font("Segoe UI", 1, 14));
/*  98 */     this.btnCliEdit.setText("EDITAR");
/*  99 */     this.btnCliEdit.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 101 */             TelaControleUsuariosAdm.this.btnCliEditActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 105 */     this.btnCliExc.setFont(new Font("Segoe UI", 1, 14));
/* 106 */     this.btnCliExc.setForeground(new Color(204, 0, 51));
/* 107 */     this.btnCliExc.setText("EXCLUIR");
/* 108 */     this.btnCliExc.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 110 */             TelaControleUsuariosAdm.this.btnCliExcActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 114 */     this.jLabel8.setFont(new Font("Consolas", 1, 18));
/* 115 */     this.jLabel8.setText("NOME");
/*     */     
/* 117 */     this.txtSenha.setFont(new Font("Segoe UI", 1, 12));
/*     */     
/*     */     try {
/* 120 */       this.txtCpf.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("###.###.###-##")));
/* 121 */     } catch (ParseException ex) {
/* 122 */       ex.printStackTrace();
/*     */     } 
/* 124 */     this.txtCpf.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 126 */             TelaControleUsuariosAdm.this.txtCpfActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 130 */     this.jLabel13.setFont(new Font("Consolas", 1, 18));
/* 131 */     this.jLabel13.setText("SENHA");
/*     */     
/* 133 */     this.jLabel2.setFont(new Font("Consolas", 1, 18));
/* 134 */     this.jLabel2.setForeground(new Color(255, 51, 51));
/* 135 */     this.jLabel2.setText("CONTROLE DE ACESSOS COM PRIVILÉGIOS ADMNISTRATIVOS");
/* 136 */     setJMenuBar(this.jMenuBar1);
/*     */     
/* 138 */     GroupLayout layout = new GroupLayout(getContentPane());
/* 139 */     getContentPane().setLayout(layout);
/* 140 */     layout.setHorizontalGroup(layout
/* 141 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 142 */         .addGroup(layout.createSequentialGroup()
/* 143 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 144 */             .addGroup(layout.createSequentialGroup()
/* 145 */               .addContainerGap()
/* 146 */               .addComponent(this.jLabel8, -2, 42, -2)
/* 147 */               .addGap(31, 31, 31)
/* 148 */               .addComponent(this.jLabel2))
/* 149 */             .addGroup(layout.createSequentialGroup()
/* 150 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 151 */                 .addGroup(layout.createSequentialGroup()
/* 152 */                   .addContainerGap()
/* 153 */                   .addComponent(this.jLabel1)
/* 154 */                   .addGap(18, 18, 32767))
/* 155 */                 .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
/* 156 */                   .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/* 157 */                     .addGroup(layout.createSequentialGroup()
/* 158 */                       .addGap(0, 0, 32767)
/* 159 */                       .addComponent(this.txtCpf, -2, 276, -2))
/* 160 */                     .addGroup(GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
/* 161 */                       .addGap(85, 85, 85)
/* 162 */                       .addComponent(this.txtNome, -2, 276, -2)
/* 163 */                       .addGap(0, 0, 32767))
/* 164 */                     .addGroup(GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
/* 165 */                       .addContainerGap()
/* 166 */                       .addComponent(this.jLabel13, -2, 55, -2)
/* 167 */                       .addGap(18, 18, 18)
/* 168 */                       .addComponent(this.txtSenha)))
/* 169 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)))
/* 170 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/* 171 */                 .addComponent(this.btnCliCad, -1, -1, 32767)
/* 172 */                 .addComponent(this.btnCliEdit, -2, 158, -2))
/* 173 */               .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 174 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 175 */                 .addComponent(this.btnCliExc, -1, -1, 32767)
/* 176 */                 .addComponent(this.btnCliPes, -2, 157, -2))))
/* 177 */           .addContainerGap(-1, 32767)));
/*     */     
/* 179 */     layout.setVerticalGroup(layout
/* 180 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 181 */         .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
/* 182 */           .addGap(7, 7, 7)
/* 183 */           .addComponent(this.jLabel2, -2, 52, -2)
/* 184 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 185 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 186 */             .addGroup(layout.createSequentialGroup()
/* 187 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 188 */                 .addComponent(this.txtNome, -2, 32, -2)
/* 189 */                 .addComponent(this.jLabel8))
/* 190 */               .addGap(27, 27, 27)
/* 191 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 192 */                 .addComponent(this.txtCpf, -2, 33, -2)
/* 193 */                 .addComponent(this.jLabel1))
/* 194 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/* 195 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 196 */                 .addComponent(this.txtSenha, -2, 35, -2)
/* 197 */                 .addComponent(this.jLabel13)))
/* 198 */             .addGroup(layout.createSequentialGroup()
/* 199 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 200 */                 .addComponent(this.btnCliPes, -2, 71, -2)
/* 201 */                 .addComponent(this.btnCliCad, -2, 71, -2))
/* 202 */               .addGap(18, 18, 18)
/* 203 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 204 */                 .addComponent(this.btnCliExc, -1, -1, 32767)
/* 205 */                 .addComponent(this.btnCliEdit, -2, 71, -2))))
/* 206 */           .addContainerGap(33, 32767)));
/*     */ 
/*     */     
/* 209 */     pack();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtNomeActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */   
/*     */   private void btnCliExcActionPerformed(ActionEvent evt) {
/* 218 */     remover();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliCadActionPerformed(ActionEvent evt) {
/* 223 */     cadastrar();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliPesActionPerformed(ActionEvent evt) {
/* 228 */     consultar();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliEditActionPerformed(ActionEvent evt) {
/* 233 */     atualizar();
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
/*     */   private void txtNomeKeyReleased(KeyEvent evt) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtCpfActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void cadastrar() {
/* 264 */     String sql = "INSERT INTO admnistrativo(CPF,NOME,SENHA) VALUES (?,?,?)";
/*     */ 
/*     */     
/*     */     try {
/* 268 */       this.pst = this.conexao.prepareStatement(sql);
/* 269 */       this.pst.setString(1, this.txtCpf.getText());
/* 270 */       this.pst.setString(2, this.txtNome.getText());
/* 271 */       this.pst.setString(3, this.txtSenha.getText());
/*     */ 
/*     */       
/* 274 */       System.out.println(this.pst);
/*     */       
/* 276 */       int resultado = this.pst.executeUpdate();
/* 277 */       if (resultado == 1) {
/* 278 */         JOptionPane.showMessageDialog(null, "Cadastrado!");
/*     */         
/* 280 */         this.txtCpf.setText("");
/* 281 */         this.txtNome.setText((String)null);
/* 282 */         this.txtSenha.setText((String)null);
/*     */       }
/*     */       else {
/*     */         
/* 286 */         JOptionPane.showMessageDialog(null, "Não cadastrado");
/*     */       } 
/* 288 */     } catch (SQLException e) {
/* 289 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void consultar() {
/* 294 */     String sql = "SELECT * FROM admnistrativo WHERE NOME=?";
/*     */     
/*     */     try {
/* 297 */       this.pst = this.conexao.prepareStatement(sql);
/* 298 */       this.pst.setString(1, this.txtNome.getText());
/*     */       
/* 300 */       this.rs = this.pst.executeQuery();
/*     */       
/* 302 */       if (this.rs.next()) {
/* 303 */         this.txtNome.setText(this.rs.getString("NOME"));
/* 304 */         this.txtCpf.setText(this.rs.getString("CPF"));
/* 305 */         this.txtSenha.setText(this.rs.getString("SENHA"));
/*     */       } else {
/* 307 */         JOptionPane.showMessageDialog(null, "Não encontrado");
/*     */       } 
/* 309 */     } catch (SQLException e) {
/* 310 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void atualizar() {
/* 317 */     String sql = "UPDATE admnistrativo SET NOME=?,CPF=?,SENHA=?";
/*     */     
/*     */     try {
/* 320 */       this.pst = this.conexao.prepareStatement(sql);
/* 321 */       this.pst.setString(1, this.txtNome.getText());
/* 322 */       this.pst.setString(2, this.txtCpf.getText());
/* 323 */       this.pst.setString(3, this.txtSenha.getText());
/* 324 */       System.out.println(this.pst);
/* 325 */       int atualizado = this.pst.executeUpdate();
/*     */       
/* 327 */       if (atualizado == 1) {
/* 328 */         JOptionPane.showMessageDialog(null, "Atualizado com sucesso!");
/*     */         
/* 330 */         this.txtNome.setText((String)null);
/* 331 */         this.txtCpf.setText((String)null);
/* 332 */         this.txtSenha.setText((String)null);
/*     */       } else {
/*     */         
/* 335 */         JOptionPane.showMessageDialog(null, "Não encontrado");
/*     */       } 
/* 337 */     } catch (SQLException e) {
/* 338 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void remover() {
/* 345 */     int confirma = JOptionPane.showConfirmDialog(null, "Deseja  remover ?", "ATENÇÃO", 0);
/*     */     
/* 347 */     if (confirma == 0) {
/* 348 */       String sql = "DELETE FROM admnistrativo WHERE NOME=?";
/*     */       
/*     */       try {
/* 351 */         this.pst = this.conexao.prepareStatement(sql);
/* 352 */         this.pst.setString(1, this.txtNome.getText());
/* 353 */         this.pst.executeUpdate();
/*     */         
/* 355 */         JOptionPane.showMessageDialog(null, "Removido com sucesso!");
/* 356 */         this.txtNome.setText((String)null);
/* 357 */         this.txtCpf.setText((String)null);
/* 358 */         this.txtSenha.setText((String)null);
/*     */       }
/* 360 */       catch (Exception e) {
/* 361 */         JOptionPane.showMessageDialog(null, e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\TelaControleUsuariosAdm.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */