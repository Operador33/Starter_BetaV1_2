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
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.ImageIcon;
/*     */ import javax.swing.JButton;
/*     */ import javax.swing.JInternalFrame;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JOptionPane;
/*     */ import javax.swing.JPasswordField;
/*     */ import javax.swing.JTextField;
/*     */ import javax.swing.LayoutStyle;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TelaControleUsuarios
/*     */   extends JInternalFrame
/*     */ {
/*  32 */   Connection conexao = null;
/*  33 */   PreparedStatement pst = null;
/*  34 */   ResultSet rs = null; private JButton btnCliCad; private JButton btnCliEdit; private JButton btnCliExc;
/*     */   
/*     */   public TelaControleUsuarios() {
/*  37 */     initComponents();
/*  38 */     this.conexao = ModuloConexao.conector();
/*     */   }
/*     */   private JButton btnCliPes; private JLabel jLabel1; private JLabel jLabel10;
/*     */   private JLabel jLabel11;
/*     */   private JLabel jLabel2;
/*     */   private JLabel jLabel3;
/*     */   private JLabel jLabel8;
/*     */   private JLabel jLabel9;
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
/*  56 */     this.jLabel3 = new JLabel();
/*  57 */     this.jLabel8 = new JLabel();
/*  58 */     this.jLabel9 = new JLabel();
/*  59 */     this.jLabel10 = new JLabel();
/*  60 */     this.jLabel11 = new JLabel();
/*  61 */     this.txtSenha = new JPasswordField();
/*  62 */     this.jLabel2 = new JLabel();
/*     */     
/*  64 */     setClosable(true);
/*  65 */     setTitle("CONTROLE DE ACESSOS - USUÁRIOS");
/*     */     
/*  67 */     this.jLabel1.setFont(new Font("Consolas", 1, 18));
/*  68 */     this.jLabel1.setText("SENHA");
/*     */     
/*  70 */     this.txtNome.setFont(new Font("Consolas", 0, 14));
/*  71 */     this.txtNome.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  73 */             TelaControleUsuarios.this.txtNomeActionPerformed(evt);
/*     */           }
/*     */         });
/*  76 */     this.txtNome.addKeyListener(new KeyAdapter() {
/*     */           public void keyReleased(KeyEvent evt) {
/*  78 */             TelaControleUsuarios.this.txtNomeKeyReleased(evt);
/*     */           }
/*     */         });
/*     */     
/*  82 */     this.btnCliCad.setIcon(new ImageIcon(getClass().getResource("/VIEW/cadastrar.png")));
/*  83 */     this.btnCliCad.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  85 */             TelaControleUsuarios.this.btnCliCadActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  89 */     this.btnCliPes.setIcon(new ImageIcon(getClass().getResource("/VIEW/pesquisar.png")));
/*  90 */     this.btnCliPes.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  92 */             TelaControleUsuarios.this.btnCliPesActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  96 */     this.btnCliEdit.setIcon(new ImageIcon(getClass().getResource("/VIEW/editar.png")));
/*  97 */     this.btnCliEdit.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  99 */             TelaControleUsuarios.this.btnCliEditActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 103 */     this.btnCliExc.setIcon(new ImageIcon(getClass().getResource("/VIEW/excluir.png")));
/* 104 */     this.btnCliExc.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/* 106 */             TelaControleUsuarios.this.btnCliExcActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/* 110 */     this.jLabel3.setFont(new Font("Consolas", 1, 18));
/* 111 */     this.jLabel3.setText("CADASTRAR");
/*     */     
/* 113 */     this.jLabel8.setFont(new Font("Consolas", 1, 18));
/* 114 */     this.jLabel8.setText("NOME");
/*     */     
/* 116 */     this.jLabel9.setFont(new Font("Consolas", 1, 18));
/* 117 */     this.jLabel9.setText("BUSCAR");
/*     */     
/* 119 */     this.jLabel10.setFont(new Font("Consolas", 1, 18));
/* 120 */     this.jLabel10.setText("EDITAR");
/*     */     
/* 122 */     this.jLabel11.setFont(new Font("Consolas", 1, 18));
/* 123 */     this.jLabel11.setText("EXCLUIR");
/*     */     
/* 125 */     this.jLabel2.setFont(new Font("Consolas", 1, 18));
/* 126 */     this.jLabel2.setForeground(new Color(255, 51, 51));
/* 127 */     this.jLabel2.setText("CONTROLE DE ACESSOS DE USUÁRIOS DA STARTER HOUSE ");
/*     */     
/* 129 */     GroupLayout layout = new GroupLayout(getContentPane());
/* 130 */     getContentPane().setLayout(layout);
/* 131 */     layout.setHorizontalGroup(layout
/* 132 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 133 */         .addGroup(layout.createSequentialGroup()
/* 134 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 135 */             .addGroup(layout.createSequentialGroup()
/* 136 */               .addGap(20, 20, 20)
/* 137 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 138 */                 .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
/* 139 */                   .addComponent(this.jLabel1)
/* 140 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 141 */                   .addComponent(this.txtSenha, -2, 379, -2))
/* 142 */                 .addGroup(layout.createSequentialGroup()
/* 143 */                   .addComponent(this.jLabel8, -2, 55, -2)
/* 144 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 145 */                   .addComponent(this.txtNome, -2, 381, -2))))
/* 146 */             .addGroup(layout.createSequentialGroup()
/* 147 */               .addContainerGap()
/* 148 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/* 149 */                 .addComponent(this.jLabel2)
/* 150 */                 .addGroup(layout.createSequentialGroup()
/* 151 */                   .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 152 */                     .addGroup(layout.createSequentialGroup()
/* 153 */                       .addComponent(this.btnCliCad, -2, 120, -2)
/* 154 */                       .addGap(18, 18, 18)
/* 155 */                       .addComponent(this.btnCliPes, -2, 120, -2))
/* 156 */                     .addGroup(layout.createSequentialGroup()
/* 157 */                       .addGap(10, 10, 10)
/* 158 */                       .addComponent(this.jLabel3)
/* 159 */                       .addGap(56, 56, 56)
/* 160 */                       .addComponent(this.jLabel9)))
/* 161 */                   .addGap(18, 18, 18)
/* 162 */                   .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 163 */                     .addGroup(layout.createSequentialGroup()
/* 164 */                       .addComponent(this.btnCliEdit, -2, 121, -2)
/* 165 */                       .addGap(18, 18, 18)
/* 166 */                       .addComponent(this.btnCliExc, -2, 120, -2))
/* 167 */                     .addGroup(layout.createSequentialGroup()
/* 168 */                       .addGap(26, 26, 26)
/* 169 */                       .addComponent(this.jLabel10, -2, 70, -2)
/* 170 */                       .addGap(62, 62, 62)
/* 171 */                       .addComponent(this.jLabel11)))))))
/* 172 */           .addContainerGap(14, 32767)));
/*     */     
/* 174 */     layout.setVerticalGroup(layout
/* 175 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 176 */         .addGroup(layout.createSequentialGroup()
/* 177 */           .addGap(25, 25, 25)
/* 178 */           .addComponent(this.jLabel2, -2, 33, -2)
/* 179 */           .addGap(29, 29, 29)
/* 180 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 181 */             .addComponent(this.jLabel8)
/* 182 */             .addComponent(this.txtNome, -1, 37, 32767))
/* 183 */           .addGap(31, 31, 31)
/* 184 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 185 */             .addComponent(this.jLabel1)
/* 186 */             .addComponent(this.txtSenha, -2, 37, -2))
/* 187 */           .addGap(29, 29, 29)
/* 188 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 189 */             .addGroup(layout.createSequentialGroup()
/* 190 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 191 */                 .addComponent(this.btnCliPes, -1, -1, 32767)
/* 192 */                 .addComponent(this.btnCliCad))
/* 193 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 194 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 195 */                 .addComponent(this.jLabel3)
/* 196 */                 .addComponent(this.jLabel9)))
/* 197 */             .addGroup(layout.createSequentialGroup()
/* 198 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 199 */                 .addComponent(this.btnCliEdit, -1, -1, 32767)
/* 200 */                 .addComponent(this.btnCliExc))
/* 201 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 202 */               .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/* 203 */                 .addComponent(this.jLabel10)
/* 204 */                 .addComponent(this.jLabel11))))
/* 205 */           .addGap(18, 18, 18)));
/*     */ 
/*     */     
/* 208 */     pack();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtNomeActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */   
/*     */   private void btnCliExcActionPerformed(ActionEvent evt) {
/* 217 */     remover();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliCadActionPerformed(ActionEvent evt) {
/* 222 */     cadastrar();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliPesActionPerformed(ActionEvent evt) {
/* 227 */     consultar();
/*     */   }
/*     */ 
/*     */   
/*     */   private void btnCliEditActionPerformed(ActionEvent evt) {
/* 232 */     atualizar();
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
/*     */ 
/*     */   
/*     */   private void cadastrar() {
/* 259 */     String sql = "INSERT INTO usuarios(LOGIN_USUARIO,SENHA) VALUES (?,?)";
/*     */ 
/*     */     
/*     */     try {
/* 263 */       this.pst = this.conexao.prepareStatement(sql);
/* 264 */       this.pst.setString(1, this.txtNome.getText());
/* 265 */       this.pst.setString(2, this.txtSenha.getText());
/*     */ 
/*     */       
/* 268 */       System.out.println(this.pst);
/*     */       
/* 270 */       int resultado = this.pst.executeUpdate();
/* 271 */       if (resultado == 1) {
/* 272 */         JOptionPane.showMessageDialog(null, "Cadastrado");
/*     */         
/* 274 */         this.txtSenha.setText("");
/* 275 */         this.txtNome.setText((String)null);
/*     */       }
/*     */       else {
/*     */         
/* 279 */         JOptionPane.showMessageDialog(null, "Não cadastrado");
/*     */       } 
/* 281 */     } catch (SQLException e) {
/* 282 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void consultar() {
/* 287 */     String sql = "SELECT * FROM usuarios WHERE LOGIN_USUARIO=?";
/*     */     
/*     */     try {
/* 290 */       this.pst = this.conexao.prepareStatement(sql);
/* 291 */       this.pst.setString(1, this.txtNome.getText());
/*     */       
/* 293 */       this.rs = this.pst.executeQuery();
/*     */       
/* 295 */       if (this.rs.next()) {
/* 296 */         this.txtNome.setText(this.rs.getString("LOGIN_USUARIO"));
/* 297 */         this.txtSenha.setText(this.rs.getString("SENHA"));
/*     */       } else {
/* 299 */         JOptionPane.showMessageDialog(null, "Não encontrado");
/*     */       } 
/* 301 */     } catch (SQLException e) {
/* 302 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void atualizar() {
/* 309 */     String sql = "UPDATE usuarios SET SENHA=?, LOGIN_USUARIO=?  ";
/*     */     
/*     */     try {
/* 312 */       this.pst = this.conexao.prepareStatement(sql);
/* 313 */       this.pst.setString(1, this.txtSenha.getText());
/* 314 */       this.pst.setString(2, this.txtNome.getText());
/*     */ 
/*     */       
/* 317 */       System.out.println(this.pst);
/* 318 */       int atualizado = this.pst.executeUpdate();
/*     */       
/* 320 */       if (atualizado == 1) {
/* 321 */         JOptionPane.showMessageDialog(null, "Atualizado com sucesso!");
/*     */         
/* 323 */         this.txtSenha.setText(null);
/* 324 */         this.txtNome.setText((String)null);
/*     */       }
/*     */       else {
/*     */         
/* 328 */         JOptionPane.showMessageDialog(null, "Não encontrado");
/*     */       } 
/* 330 */     } catch (SQLException e) {
/* 331 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void remover() {
/* 338 */     int confirma = JOptionPane.showConfirmDialog(null, "Deseja  remover ?", "ATENÇÃO", 0);
/*     */     
/* 340 */     if (confirma == 0) {
/* 341 */       String sql = "DELETE FROM usuarios WHERE LOGIN_USUARIO=?";
/*     */       
/*     */       try {
/* 344 */         this.pst = this.conexao.prepareStatement(sql);
/* 345 */         this.pst.setString(1, this.txtNome.getText());
/* 346 */         this.pst.executeUpdate();
/*     */         
/* 348 */         JOptionPane.showMessageDialog(null, "Removido com sucesso!");
/* 349 */         this.txtNome.setText((String)null);
/* 350 */         this.txtSenha.setText(null);
/*     */       }
/* 352 */       catch (Exception e) {
/* 353 */         JOptionPane.showMessageDialog(null, e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\TelaControleUsuarios.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */