/*     */ package VIEW;
/*     */ import java.awt.Color;
/*     */ import java.awt.EventQueue;
/*     */ import java.awt.Font;
/*     */ import java.awt.event.WindowAdapter;
/*     */ import java.awt.event.WindowEvent;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import javax.swing.GroupLayout;
/*     */ import javax.swing.JLabel;
/*     */ import javax.swing.JPanel;
/*     */ import javax.swing.LayoutStyle;
/*     */ import javax.swing.UIManager;
/*     */ import javax.swing.UnsupportedLookAndFeelException;
/*     */ 
/*     */ public class FrmSplash extends JFrame {
/*     */   private JLabel jLabel1;
/*     */   
/*     */   public FrmSplash() {
/*  20 */     initComponents();
/*     */   }
/*     */   private JLabel jLabel2; private JLabel jLabel3;
/*     */   private JLabel jLabel4;
/*     */   private JLabel jLabel5;
/*     */   private JLabel jLabel6;
/*     */   private JLabel jLabel7;
/*     */   private JLabel jLabel8;
/*     */   private JPanel jPanel1;
/*     */   private JLabel lblCarrega1;
/*     */   
/*     */   private void initComponents() {
/*  32 */     this.jPanel1 = new JPanel();
/*  33 */     this.jLabel1 = new JLabel();
/*  34 */     this.lblCarrega1 = new JLabel();
/*  35 */     this.jLabel2 = new JLabel();
/*  36 */     this.jLabel3 = new JLabel();
/*  37 */     this.jLabel4 = new JLabel();
/*  38 */     this.jLabel5 = new JLabel();
/*  39 */     this.jLabel6 = new JLabel();
/*  40 */     this.jLabel7 = new JLabel();
/*  41 */     this.jLabel8 = new JLabel();
/*     */     
/*  43 */     setDefaultCloseOperation(2);
/*  44 */     setTitle("TELA DE ABERTURA ");
/*  45 */     setUndecorated(true);
/*  46 */     addWindowListener(new WindowAdapter() {
/*     */           public void windowActivated(WindowEvent evt) {
/*  48 */             FrmSplash.this.formWindowActivated(evt);
/*     */           }
/*     */         });
/*  51 */     getContentPane().setLayout((LayoutManager)new AbsoluteLayout());
/*     */     
/*  53 */     this.jPanel1.setBackground(new Color(255, 255, 255));
/*     */     
/*  55 */     this.jLabel1.setIcon(new ImageIcon(getClass().getResource("/VIEW/swing1.gif")));
/*     */     
/*  57 */     this.lblCarrega1.setFont(new Font("Arial", 0, 48));
/*  58 */     this.lblCarrega1.setForeground(new Color(255, 51, 51));
/*  59 */     this.lblCarrega1.setText("0 %");
/*     */     
/*  61 */     this.jLabel6.setFont(new Font("Consolas", 0, 48));
/*  62 */     this.jLabel6.setText("Versão de Teste ");
/*     */     
/*  64 */     this.jLabel7.setFont(new Font("Consolas", 0, 48));
/*  65 */     this.jLabel7.setText("Starter House");
/*     */     
/*  67 */     this.jLabel8.setFont(new Font("Consolas", 0, 48));
/*  68 */     this.jLabel8.setText("Controle");
/*     */     
/*  70 */     GroupLayout jPanel1Layout = new GroupLayout(this.jPanel1);
/*  71 */     this.jPanel1.setLayout(jPanel1Layout);
/*  72 */     jPanel1Layout.setHorizontalGroup(jPanel1Layout
/*  73 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  74 */         .addGroup(jPanel1Layout.createSequentialGroup()
/*  75 */           .addComponent(this.jLabel4)
/*  76 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*  77 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  78 */             .addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
/*  79 */               .addComponent(this.lblCarrega1)
/*  80 */               .addGap(404, 404, 404))
/*  81 */             .addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
/*  82 */               .addComponent(this.jLabel6)
/*  83 */               .addGap(229, 229, 229)))
/*  84 */           .addComponent(this.jLabel5))
/*  85 */         .addGroup(jPanel1Layout.createSequentialGroup()
/*  86 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/*  87 */             .addComponent(this.jLabel1, -2, 421, -2)
/*  88 */             .addGroup(jPanel1Layout.createSequentialGroup()
/*  89 */               .addComponent(this.jLabel2)
/*  90 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  91 */                 .addGroup(jPanel1Layout.createSequentialGroup()
/*  92 */                   .addGap(292, 292, 292)
/*  93 */                   .addComponent(this.jLabel7, -2, 375, -2))
/*  94 */                 .addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
/*  95 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  96 */                   .addComponent(this.jLabel8)
/*  97 */                   .addGap(101, 101, 101)))))
/*  98 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 253, 32767)
/*  99 */           .addComponent(this.jLabel3)));
/*     */     
/* 101 */     jPanel1Layout.setVerticalGroup(jPanel1Layout
/* 102 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/* 103 */         .addGroup(jPanel1Layout.createSequentialGroup()
/* 104 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/* 105 */             .addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
/* 106 */               .addContainerGap(-1, 32767)
/* 107 */               .addComponent(this.jLabel8, -2, 72, -2)
/* 108 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 109 */               .addComponent(this.jLabel7))
/* 110 */             .addGroup(jPanel1Layout.createSequentialGroup()
/* 111 */               .addContainerGap()
/* 112 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/* 113 */                 .addComponent(this.jLabel2, -2, 189, -2)
/* 114 */                 .addComponent(this.jLabel3, -2, 189, -2))))
/* 115 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/* 116 */           .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 117 */             .addGroup(jPanel1Layout.createSequentialGroup()
/* 118 */               .addComponent(this.jLabel1, -2, 404, -2)
/* 119 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 12, 32767)
/* 120 */               .addComponent(this.lblCarrega1)
/* 121 */               .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/* 122 */               .addComponent(this.jLabel6, -2, 72, -2)
/* 123 */               .addContainerGap(64, 32767))
/* 124 */             .addGroup(GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
/* 125 */               .addGap(0, 0, 32767)
/* 126 */               .addGroup(jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/* 127 */                 .addComponent(this.jLabel5, GroupLayout.Alignment.TRAILING, -2, 189, -2)
/* 128 */                 .addComponent(this.jLabel4, GroupLayout.Alignment.TRAILING, -2, 189, -2))))));
/*     */ 
/*     */     
/* 131 */     getContentPane().add(this.jPanel1, new AbsoluteConstraints(0, 0, 920, 830));
/*     */     
/* 133 */     pack();
/* 134 */     setLocationRelativeTo(null);
/*     */   }
/*     */ 
/*     */   
/*     */   private void formWindowActivated(WindowEvent evt) {
/* 139 */     (new Thread() {
/* 140 */         int i = 0;
/*     */         
/*     */         public void run() {
/* 143 */           while (this.i < 100) {
/* 144 */             this.i++;
/* 145 */             FrmSplash.this.lblCarrega1.setText(String.valueOf(this.i) + "%");
/*     */             
/*     */             try {
/* 148 */               sleep(30L);
/* 149 */             } catch (Exception exception) {}
/*     */           } 
/*     */ 
/*     */           
/* 153 */           FrmSplash.this.dispose();
/* 154 */           (new TelaLogin()).setVisible(true);
/*     */         }
/* 157 */       }).start();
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
/*     */   public static void main(String[] args) {
/*     */     try {
/* 172 */       for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
/* 173 */         if ("Nimbus".equals(info.getName())) {
/* 174 */           UIManager.setLookAndFeel(info.getClassName());
/*     */           break;
/*     */         } 
/*     */       } 
/* 178 */     } catch (ClassNotFoundException ex) {
/* 179 */       Logger.getLogger(FrmSplash.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 180 */     } catch (InstantiationException ex) {
/* 181 */       Logger.getLogger(FrmSplash.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 182 */     } catch (IllegalAccessException ex) {
/* 183 */       Logger.getLogger(FrmSplash.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 184 */     } catch (UnsupportedLookAndFeelException ex) {
/* 185 */       Logger.getLogger(FrmSplash.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 190 */     EventQueue.invokeLater(new Runnable() {
/*     */           public void run() {
/* 192 */             (new FrmSplash()).setVisible(true);
/*     */           }
/*     */         });
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\FrmSplash.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */