/*     */ package VIEW;
/*     */ import java.awt.Color;
/*     */ import java.awt.Font;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.awt.event.WindowEvent;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import javax.swing.BorderFactory;
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.ImageIcon;
/*     */ import javax.swing.LayoutStyle;
/*     */ import javax.swing.UIManager;
/*     */ 
/*     */ public class TelaLogin extends JFrame {
/*  16 */   Connection conexao = null;
/*  17 */   PreparedStatement pst = null;
/*  18 */   ResultSet rs = null;
/*     */   
/*     */   private JButton btnLogin;
/*     */   
/*     */   private JLabel lblStatus;
/*     */   
/*     */   private JPasswordField txtSenha;
/*     */   
/*     */   private JTextField txtUsuario;
/*     */   
/*     */   public TelaLogin() {
/*  29 */     initComponents();
/*  30 */     this.conexao = ModuloConexao.conector();
/*  31 */     System.out.println(this.conexao);
/*     */     
/*  33 */     if (this.conexao != null) {
/*     */       
/*  35 */       this.lblStatus.setIcon(new ImageIcon(getClass().getResource("/VIEW/dbok.png")));
/*     */     } else {
/*     */       
/*  38 */       this.lblStatus.setIcon(new ImageIcon(getClass().getResource("/VIEW/dberro.png")));
/*     */     } 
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
/*     */   private void initComponents() {
/*  53 */     this.txtUsuario = new JTextField();
/*  54 */     this.txtSenha = new JPasswordField();
/*  55 */     this.btnLogin = new JButton();
/*  56 */     this.lblStatus = new JLabel();
/*     */     
/*  58 */     setDefaultCloseOperation(3);
/*  59 */     setTitle("LOGIN STARTER");
/*  60 */     setResizable(false);
/*  61 */     addWindowListener(new WindowAdapter() {
/*     */           public void windowOpened(WindowEvent evt) {
/*  63 */             TelaLogin.this.formWindowOpened(evt);
/*     */           }
/*     */         });
/*     */     
/*  67 */     this.txtUsuario.setFont(new Font("Consolas", 1, 12));
/*  68 */     this.txtUsuario.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(0, 0, 0)), "Usuário"));
/*  69 */     this.txtUsuario.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  71 */             TelaLogin.this.txtUsuarioActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  75 */     this.txtSenha.setFont(new Font("Consolas", 1, 12));
/*  76 */     this.txtSenha.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(0, 0, 0)), "Senha"));
/*  77 */     this.txtSenha.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  79 */             TelaLogin.this.txtSenhaActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  83 */     this.btnLogin.setFont(new Font("Consolas", 1, 18));
/*  84 */     this.btnLogin.setIcon(new ImageIcon(getClass().getResource("/VIEW/log-in.png")));
/*  85 */     this.btnLogin.setText("Login");
/*  86 */     this.btnLogin.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  88 */             TelaLogin.this.btnLoginActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  92 */     this.lblStatus.setIcon(new ImageIcon(getClass().getResource("/VIEW/dberro.png")));
/*     */     
/*  94 */     GroupLayout layout = new GroupLayout(getContentPane());
/*  95 */     getContentPane().setLayout(layout);
/*  96 */     layout.setHorizontalGroup(layout
/*  97 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  98 */         .addGroup(layout.createSequentialGroup()
/*  99 */           .addContainerGap(-1, 32767)
/* 100 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 101 */             .addComponent(this.txtUsuario, -1, 345, 32767)
/* 102 */             .addComponent(this.txtSenha))
/* 103 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 104 */           .addComponent(this.btnLogin)
/* 105 */           .addGap(22, 22, 22))
/* 106 */         .addComponent(this.lblStatus, -1, 507, 32767));
/*     */     
/* 108 */     layout.setVerticalGroup(layout
/* 109 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 110 */         .addGroup(layout.createSequentialGroup()
/* 111 */           .addComponent(this.lblStatus, -2, 70, -2)
/* 112 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 113 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 114 */             .addGroup(layout.createSequentialGroup()
/* 115 */               .addComponent(this.txtUsuario, -2, -1, -2)
/* 116 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 117 */               .addComponent(this.txtSenha, -2, -1, -2)
/* 118 */               .addGap(0, 0, 32767))
/* 119 */             .addComponent(this.btnLogin, -1, -1, 32767))
/* 120 */           .addContainerGap()));
/*     */ 
/*     */     
/* 123 */     pack();
/* 124 */     setLocationRelativeTo(null);
/*     */   }
/*     */   
/*     */   private void txtSenhaActionPerformed(ActionEvent evt) {
/* 128 */     logar();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void txtUsuarioActionPerformed(ActionEvent evt) {}
/*     */ 
/*     */   
/*     */   private void btnLoginActionPerformed(ActionEvent evt) {
/* 137 */     logar();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void formWindowOpened(WindowEvent evt) {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void main(String[] args) {
/*     */     try {
/* 154 */       for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
/* 155 */         if ("Nimbus".equals(info.getName())) {
/* 156 */           UIManager.setLookAndFeel(info.getClassName());
/*     */           break;
/*     */         } 
/*     */       } 
/* 160 */     } catch (ClassNotFoundException ex) {
/* 161 */       Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 162 */     } catch (InstantiationException ex) {
/* 163 */       Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 164 */     } catch (IllegalAccessException ex) {
/* 165 */       Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 166 */     } catch (UnsupportedLookAndFeelException ex) {
/* 167 */       Logger.getLogger(TelaLogin.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 173 */     EventQueue.invokeLater(new Runnable() {
/*     */           public void run() {
/* 175 */             (new TelaLogin()).setVisible(true);
/*     */           }
/*     */         });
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
/*     */   private void logar() {
/* 190 */     String sql = "SELECT * FROM usuarios_starter where LOGIN_USUARIO=? AND SENHA=?";
/*     */ 
/*     */     
/*     */     try {
/* 194 */       this.pst = this.conexao.prepareStatement(sql);
/* 195 */       this.pst.setString(1, this.txtUsuario.getText());
/* 196 */       this.pst.setString(2, this.txtSenha.getText());
/*     */       
/* 198 */       this.rs = this.pst.executeQuery();
/*     */       
/* 200 */       if (this.rs.next()) {
/*     */ 
/*     */         
/* 203 */         Principal principal = new Principal();
/* 204 */         principal.setVisible(true);
/*     */       }
/*     */       else {
/*     */         
/* 208 */         JOptionPane.showMessageDialog(null, "USUÁRIO OU SENHA INVÁLIDA!");
/*     */       } 
/* 210 */     } catch (Exception e) {
/* 211 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\TelaLogin.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */