/*     */ package VIEW;
/*     */ 
/*     */ import DAL.ModuloConexao;
/*     */ import java.awt.Color;
/*     */ import java.awt.Font;
/*     */ import java.awt.event.ActionEvent;
/*     */ import java.awt.event.ActionListener;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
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
/*     */ public class TelaLogAdm
/*     */   extends JInternalFrame
/*     */ {
/*  25 */   Connection conexao = null;
/*  26 */   PreparedStatement pst = null;
/*  27 */   ResultSet rs = null;
/*     */   
/*     */   public TelaLogAdm() {
/*  30 */     initComponents();
/*  31 */     this.conexao = ModuloConexao.conector();
/*     */   }
/*     */ 
/*     */   
/*     */   private JButton btnEntrar;
/*     */   private JLabel jLabel1;
/*     */   private JLabel jLabel4;
/*     */   private JLabel jLabel5;
/*     */   private JTextField txtNome;
/*     */   private JPasswordField txtSenha;
/*     */   
/*     */   private void initComponents() {
/*  43 */     this.jLabel4 = new JLabel();
/*  44 */     this.jLabel5 = new JLabel();
/*  45 */     this.txtNome = new JTextField();
/*  46 */     this.btnEntrar = new JButton();
/*  47 */     this.jLabel1 = new JLabel();
/*  48 */     this.txtSenha = new JPasswordField();
/*     */     
/*  50 */     setClosable(true);
/*  51 */     setTitle("ADMNISTRATIVO");
/*     */     
/*  53 */     this.jLabel4.setFont(new Font("Consolas", 1, 18));
/*  54 */     this.jLabel4.setText("Nome");
/*     */     
/*  56 */     this.jLabel5.setFont(new Font("Consolas", 1, 18));
/*  57 */     this.jLabel5.setText("Senha");
/*     */     
/*  59 */     this.btnEntrar.setFont(new Font("Segoe UI", 1, 12));
/*  60 */     this.btnEntrar.setIcon(new ImageIcon(getClass().getResource("/VIEW/login70x70.png")));
/*  61 */     this.btnEntrar.addActionListener(new ActionListener() {
/*     */           public void actionPerformed(ActionEvent evt) {
/*  63 */             TelaLogAdm.this.btnEntrarActionPerformed(evt);
/*     */           }
/*     */         });
/*     */     
/*  67 */     this.jLabel1.setFont(new Font("Consolas", 1, 18));
/*  68 */     this.jLabel1.setForeground(new Color(255, 51, 51));
/*  69 */     this.jLabel1.setIcon(new ImageIcon(getClass().getResource("/VIEW/password300x300.png")));
/*     */     
/*  71 */     this.txtSenha.setFont(new Font("Segoe UI", 1, 12));
/*     */     
/*  73 */     GroupLayout layout = new GroupLayout(getContentPane());
/*  74 */     getContentPane().setLayout(layout);
/*  75 */     layout.setHorizontalGroup(layout
/*  76 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  77 */         .addGroup(layout.createSequentialGroup()
/*  78 */           .addGap(144, 144, 144)
/*  79 */           .addComponent(this.jLabel4)
/*  80 */           .addContainerGap(-1, 32767))
/*  81 */         .addGroup(layout.createSequentialGroup()
/*  82 */           .addContainerGap(-1, 32767)
/*  83 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/*  84 */             .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  85 */               .addComponent(this.jLabel1)
/*  86 */               .addGroup(layout.createSequentialGroup()
/*  87 */                 .addGap(126, 126, 126)
/*  88 */                 .addComponent(this.jLabel5)))
/*  89 */             .addComponent(this.txtSenha, GroupLayout.Alignment.LEADING)
/*  90 */             .addComponent(this.txtNome, GroupLayout.Alignment.LEADING))
/*  91 */           .addContainerGap(-1, 32767))
/*  92 */         .addGroup(layout.createSequentialGroup()
/*  93 */           .addContainerGap()
/*  94 */           .addComponent(this.btnEntrar, -1, -1, 32767)
/*  95 */           .addContainerGap()));
/*     */     
/*  97 */     layout.setVerticalGroup(layout
/*  98 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  99 */         .addGroup(layout.createSequentialGroup()
/* 100 */           .addGap(8, 8, 8)
/* 101 */           .addComponent(this.jLabel1)
/* 102 */           .addGap(18, 18, 18)
/* 103 */           .addComponent(this.jLabel4)
/* 104 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 105 */           .addComponent(this.txtNome, -2, -1, -2)
/* 106 */           .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 107 */           .addComponent(this.jLabel5)
/* 108 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 109 */           .addComponent(this.txtSenha, -2, -1, -2)
/* 110 */           .addGap(18, 18, 18)
/* 111 */           .addComponent(this.btnEntrar)
/* 112 */           .addContainerGap(29, 32767)));
/*     */ 
/*     */     
/* 115 */     pack();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private void btnEntrarActionPerformed(ActionEvent evt) {
/* 121 */     logar();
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
/*     */   private void logar() {
/* 137 */     String sql = "SELECT * FROM usuarios_starter where LOGIN_USUARIO=? AND SENHA=?";
/*     */ 
/*     */     
/*     */     try {
/* 141 */       this.pst = this.conexao.prepareStatement(sql);
/* 142 */       this.pst.setString(1, this.txtNome.getText());
/* 143 */       this.pst.setString(2, this.txtSenha.getText());
/*     */       
/* 145 */       this.rs = this.pst.executeQuery();
/*     */       
/* 147 */       if (this.rs.next()) {
/*     */ 
/*     */         
/* 150 */         Principal Principal = new Principal();
/* 151 */         Principal.setVisible(true);
/*     */       }
/*     */       else {
/*     */         
/* 155 */         JOptionPane.showMessageDialog(null, "USUÁRIO OU SENHA INVÁLIDA!");
/*     */       } 
/* 157 */     } catch (Exception e) {
/* 158 */       JOptionPane.showMessageDialog(null, e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\TelaLogAdm.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */