/*       */ package VIEW;
/*       */ import com.itextpdf.text.BaseColor;
/*       */ import com.itextpdf.text.Document;
/*       */ import com.itextpdf.text.DocumentException;
/*       */ import com.itextpdf.text.Element;
/*       */ import com.itextpdf.text.Font;
/*       */ import com.itextpdf.text.Image;
/*       */ import com.itextpdf.text.PageSize;
/*       */ import com.itextpdf.text.Paragraph;
/*       */ import com.itextpdf.text.Phrase;
/*       */ import com.itextpdf.text.pdf.PdfPCell;
/*       */ import com.itextpdf.text.pdf.PdfPTable;
/*       */ import com.itextpdf.text.pdf.PdfWriter;
/*       */ import java.awt.Color;
/*       */ import java.awt.Desktop;
/*       */ import java.awt.Font;
/*       */ import java.awt.event.ActionEvent;
/*       */ import java.awt.event.ActionListener;
/*       */ import java.awt.event.ComponentAdapter;
/*       */ import java.awt.event.ComponentEvent;
/*       */ import java.awt.event.KeyAdapter;
/*       */ import java.awt.event.KeyEvent;
/*       */ import java.awt.event.MouseAdapter;
/*       */ import java.awt.event.MouseEvent;
/*       */ import java.awt.event.MouseMotionAdapter;
/*       */ import java.awt.event.WindowEvent;
/*       */ import java.beans.PropertyChangeEvent;
/*       */ import java.beans.PropertyChangeListener;
/*       */ import java.io.File;
/*       */ import java.io.FileOutputStream;
/*       */ import java.io.IOException;
/*       */ import java.sql.SQLException;
/*       */ import java.text.ParseException;
/*       */ import java.text.SimpleDateFormat;
/*       */ import java.util.Date;
/*       */ import java.util.Random;
/*       */ import java.util.logging.Level;
/*       */ import java.util.logging.Logger;
/*       */ import javax.swing.BorderFactory;
/*       */ import javax.swing.DefaultComboBoxModel;
/*       */ import javax.swing.GroupLayout;
/*       */ import javax.swing.ImageIcon;
/*       */ import javax.swing.JButton;
/*       */ import javax.swing.JComboBox;
/*       */ import javax.swing.JFormattedTextField;
/*       */ import javax.swing.JLabel;
/*       */ import javax.swing.JLayeredPane;
/*       */ import javax.swing.JOptionPane;
/*       */ import javax.swing.JPanel;
/*       */ import javax.swing.JScrollPane;
/*       */ import javax.swing.JTabbedPane;
/*       */ import javax.swing.JTable;
/*       */ import javax.swing.JTextField;
/*       */ import javax.swing.LayoutStyle;
/*       */ import javax.swing.UIManager;
/*       */ import javax.swing.table.DefaultTableModel;
/*       */ import net.proteanit.sql.DbUtils;
/*       */ 
/*       */ public class Principal extends JFrame {
/*    60 */   Formatador formatador = new Formatador();
/*    61 */   PosicaoFormulario form = new PosicaoFormulario();
/*    62 */   Connection conexao = null;
/*    63 */   PreparedStatement pst = null;
/*    64 */   ResultSet rs = null; private JDesktopPane JdpPrincipal; private JComboBox<String> cbbRefConfig; private JComboBox<String> cbbRefValor; private JButton jButton1; private JButton jButton10; private JButton jButton11; private JButton jButton12; private JButton jButton13; private JButton jButton14; private JButton jButton15; private JButton jButton16; private JButton jButton17; private JButton jButton18; private JButton jButton19; private JButton jButton20; private JButton jButton21; private JButton jButton22; private JButton jButton23; private JButton jButton24; private JButton jButton25; private JButton jButton26; private JButton jButton27; private JButton jButton28; private JButton jButton29; private JButton jButton3; private JButton jButton30; private JButton jButton31; private JButton jButton32; private JButton jButton33; private JButton jButton34; private JButton jButton35; private JButton jButton36; private JButton jButton37; private JButton jButton38; private JButton jButton39; private JButton jButton4; private JButton jButton42; private JButton jButton5; private JButton jButton6; private JButton jButton7; private JButton jButton8; private JButton jButton9; private JComboBox<String> jComboBox1; private JComboBox<String> jComboBox2; private JFormattedTextField jFormattedTextField1; private JFormattedTextField jFormattedTextField2; private JLabel jLabel1; private JLabel jLabel10; private JLabel jLabel11; private JLabel jLabel12; private JLabel jLabel13; private JLabel jLabel14; private JLabel jLabel15; private JLabel jLabel16; private JLabel jLabel17; private JLabel jLabel18; private JLabel jLabel19; private JLabel jLabel2; private JLabel jLabel20; private JLabel jLabel21; private JLabel jLabel22; private JLabel jLabel23; private JLabel jLabel24; private JLabel jLabel25; private JLabel jLabel26; private JLabel jLabel27; private JLabel jLabel28; private JLabel jLabel29; private JLabel jLabel3; private JLabel jLabel30; private JLabel jLabel31; private JLabel jLabel4; private JLabel jLabel5; private JLabel jLabel6; private JLabel jLabel7; private JLabel jLabel8; private JLabel jLabel9; private JLayeredPane jLayeredPane1; private JLayeredPane jLayeredPane10; private JLayeredPane jLayeredPane2; private JLayeredPane jLayeredPane3; private JLayeredPane jLayeredPane4; private JLayeredPane jLayeredPane5; private JLayeredPane jLayeredPane6; private JLayeredPane jLayeredPane7; private JLayeredPane jLayeredPane8; private JLayeredPane jLayeredPane9;
/*       */   
/*       */   public Principal() {
/*    67 */     FlatLightLaf.setup();
/*    68 */     initComponents();
/*    69 */     this.conexao = ModuloConexao.conector();
/*    70 */     initComplementos();
/*       */   }
/*       */   private JMenuBar jMenuBar1; private JPanel jPanel1; private JPanel jPanel10; private JPanel jPanel13; private JPanel jPanel14; private JPanel jPanel15; private JPanel jPanel16; private JPanel jPanel17; private JPanel jPanel18; private JPanel jPanel19; private JPanel jPanel2; private JPanel jPanel20; private JPanel jPanel21; private JPanel jPanel22; private JPanel jPanel24; private JPanel jPanel25; private JPanel jPanel3; private JPanel jPanel4; private JPanel jPanel5; private JPanel jPanel6; private JPanel jPanel7; private JPanel jPanel8; private JPanel jPanel9; private JScrollPane jScrollPane1; private JScrollPane jScrollPane2; private JScrollPane jScrollPane3; private JScrollPane jScrollPane4; private JScrollPane jScrollPane5; private JScrollPane jScrollPane6; private JTabbedPane jTabbedPane1; private JTabbedPane jTabbedPane2; private JTabbedPane jTabbedPane3; private JTabbedPane jTabbedPane4; private JTabbedPane jTabbedPane5; private JTabbedPane jTabbedPane6; private JTable jTable1; private JTable jTable2; private JTextField jTextField1; private JTextField jTextField2; private JLabel lblCamImg; private JLabel lblGf18bfds; private JLabel lblGf18bfdsConvidado; private JLabel lblGf18bs; private JLabel lblGf18bsConvidado; private JLabel lblGf9bfds; private JLabel lblGf9bfdsConvidado; private JLabel lblGf9bs; private JLabel lblGf9bsConvidado; private JLabel lblGolfCarts; private JLabel lblGolfcart18b; private JLabel lblGolfcart4L18b; private JLabel lblGolfcart4L9b; private JLabel lblGolfcart9b; private JLabel lblGreenFee; private JLabel lblOcocrrencias; private JLabel lblReciboTriciclos; private JLabel lblRefValores; private JLabel lblScooter18b; private JLabel lblScooter9b; private JLabel lblTriciclo18b; private JLabel lblTriciclo9b; private JTable tblConvidado; private JTabbedPane tblGolfCart; private JTable tblGolfCarts; private JTable tblGreenFee; private JTable tblScooter; private JTextField txtCamDocGolfCart; private JTextField txtCamImgDoc; private JTextField txtCamReciboScooterTriciclo; private JTextField txtGffds18B; private JTextField txtGffds9B; private JTextField txtGffdsConvidado18B; private JTextField txtGffdsConvidado9B; private JTextField txtGfsConvidado18B; private JTextField txtGfsConvidado9B; private JTextField txtGfts18B; private JTextField txtGfts9B; private JTextField txtGolfCart2L18B; private JTextField txtGolfCart2L9B; private JTextField txtGolfCart4L18B; private JTextField txtGolfCart4L9B; private JTextField txtGreenFeeDoc; private JTextField txtOcorrencias; private JTextField txtScooter18B; private JTextField txtScooter9B; private JTextField txtTriciclo18B; private JTextField txtTriciclo9B;
/*       */   
/*       */   public void initComplementos() {
/*    75 */     setLocationRelativeTo((Component)null);
/*       */     try {
/*    77 */       UIManager.setLookAndFeel((LookAndFeel)new FlatLightLaf());
/*    78 */     } catch (Exception ex) {
/*    79 */       System.err.println("Failed to initialize LaF");
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void initComponents() {
/*    93 */     this.JdpPrincipal = new JDesktopPane();
/*    94 */     this.jLabel1 = new JLabel();
/*    95 */     this.jTabbedPane1 = new JTabbedPane();
/*    96 */     this.jPanel1 = new JPanel();
/*    97 */     this.jTabbedPane3 = new JTabbedPane();
/*    98 */     this.jPanel7 = new JPanel();
/*    99 */     this.jLayeredPane5 = new JLayeredPane();
/*   100 */     this.jLabel10 = new JLabel();
/*   101 */     this.jButton17 = new JButton();
/*   102 */     this.jButton19 = new JButton();
/*   103 */     this.jLayeredPane6 = new JLayeredPane();
/*   104 */     this.jButton18 = new JButton();
/*   105 */     this.jLabel6 = new JLabel();
/*   106 */     this.jButton20 = new JButton();
/*   107 */     this.jPanel8 = new JPanel();
/*   108 */     this.jLayeredPane1 = new JLayeredPane();
/*   109 */     this.jLabel3 = new JLabel();
/*   110 */     this.jButton7 = new JButton();
/*   111 */     this.jButton10 = new JButton();
/*   112 */     this.jLayeredPane2 = new JLayeredPane();
/*   113 */     this.jLabel7 = new JLabel();
/*   114 */     this.jButton11 = new JButton();
/*   115 */     this.jButton12 = new JButton();
/*   116 */     this.jTabbedPane5 = new JTabbedPane();
/*   117 */     this.jPanel9 = new JPanel();
/*   118 */     this.jLayeredPane8 = new JLayeredPane();
/*   119 */     this.jButton23 = new JButton();
/*   120 */     this.jLabel12 = new JLabel();
/*   121 */     this.jButton24 = new JButton();
/*   122 */     this.jLayeredPane7 = new JLayeredPane();
/*   123 */     this.jLabel11 = new JLabel();
/*   124 */     this.jButton21 = new JButton();
/*   125 */     this.jButton22 = new JButton();
/*   126 */     this.jPanel10 = new JPanel();
/*   127 */     this.jLayeredPane3 = new JLayeredPane();
/*   128 */     this.jLabel8 = new JLabel();
/*   129 */     this.jButton13 = new JButton();
/*   130 */     this.jButton14 = new JButton();
/*   131 */     this.jLayeredPane4 = new JLayeredPane();
/*   132 */     this.jLabel9 = new JLabel();
/*   133 */     this.jButton15 = new JButton();
/*   134 */     this.jButton16 = new JButton();
/*   135 */     this.jPanel4 = new JPanel();
/*   136 */     this.jTabbedPane2 = new JTabbedPane();
/*   137 */     this.jPanel6 = new JPanel();
/*   138 */     this.jButton6 = new JButton();
/*   139 */     this.jLabel4 = new JLabel();
/*   140 */     this.jButton8 = new JButton();
/*   141 */     this.jButton9 = new JButton();
/*   142 */     this.jLabel5 = new JLabel();
/*   143 */     this.jButton5 = new JButton();
/*   144 */     this.jLabel20 = new JLabel();
/*   145 */     this.jLabel2 = new JLabel();
/*   146 */     this.jPanel15 = new JPanel();
/*   147 */     this.jButton29 = new JButton();
/*   148 */     this.jLabel15 = new JLabel();
/*   149 */     this.jButton30 = new JButton();
/*   150 */     this.jButton31 = new JButton();
/*   151 */     this.jLabel16 = new JLabel();
/*   152 */     this.jButton32 = new JButton();
/*   153 */     this.jLabel17 = new JLabel();
/*   154 */     this.jButton39 = new JButton();
/*   155 */     this.jLabel18 = new JLabel();
/*   156 */     this.jPanel13 = new JPanel();
/*   157 */     this.jButton25 = new JButton();
/*   158 */     this.jLabel13 = new JLabel();
/*   159 */     this.jButton26 = new JButton();
/*   160 */     this.jButton27 = new JButton();
/*   161 */     this.jLabel14 = new JLabel();
/*   162 */     this.jButton28 = new JButton();
/*   163 */     this.jLabel19 = new JLabel();
/*   164 */     this.jLabel27 = new JLabel();
/*   165 */     this.jPanel14 = new JPanel();
/*   166 */     this.jTabbedPane6 = new JTabbedPane();
/*   167 */     this.jPanel25 = new JPanel();
/*   168 */     this.jScrollPane5 = new JScrollPane();
/*   169 */     this.jTable1 = new JTable();
/*   170 */     this.jComboBox1 = new JComboBox<>();
/*   171 */     this.jTextField1 = new JTextField();
/*   172 */     this.jFormattedTextField1 = new JFormattedTextField();
/*   173 */     this.jLabel25 = new JLabel();
/*   174 */     this.jLabel26 = new JLabel();
/*   175 */     this.jPanel24 = new JPanel();
/*   176 */     this.jScrollPane6 = new JScrollPane();
/*   177 */     this.jTable2 = new JTable();
/*   178 */     this.jButton42 = new JButton();
/*   179 */     this.jComboBox2 = new JComboBox<>();
/*   180 */     this.jTextField2 = new JTextField();
/*   181 */     this.jFormattedTextField2 = new JFormattedTextField();
/*   182 */     this.jPanel2 = new JPanel();
/*   183 */     this.jButton1 = new JButton();
/*   184 */     this.jLabel28 = new JLabel();
/*   185 */     this.jPanel3 = new JPanel();
/*   186 */     this.jLabel30 = new JLabel();
/*   187 */     this.jPanel5 = new JPanel();
/*   188 */     this.jLabel31 = new JLabel();
/*   189 */     this.jPanel16 = new JPanel();
/*   190 */     this.jTabbedPane4 = new JTabbedPane();
/*   191 */     this.jPanel18 = new JPanel();
/*   192 */     this.jLabel29 = new JLabel();
/*   193 */     this.txtGffds9B = new JTextField();
/*   194 */     this.txtGfts18B = new JTextField();
/*   195 */     this.txtGffds18B = new JTextField();
/*   196 */     this.txtTriciclo18B = new JTextField();
/*   197 */     this.txtGolfCart2L18B = new JTextField();
/*   198 */     this.txtGolfCart4L9B = new JTextField();
/*   199 */     this.txtGffdsConvidado9B = new JTextField();
/*   200 */     this.txtGfsConvidado18B = new JTextField();
/*   201 */     this.txtTriciclo9B = new JTextField();
/*   202 */     this.txtGfsConvidado9B = new JTextField();
/*   203 */     this.txtScooter9B = new JTextField();
/*   204 */     this.txtGolfCart2L9B = new JTextField();
/*   205 */     this.txtGffdsConvidado18B = new JTextField();
/*   206 */     this.txtGolfCart4L18B = new JTextField();
/*   207 */     this.txtGfts9B = new JTextField();
/*   208 */     this.txtScooter18B = new JTextField();
/*   209 */     this.cbbRefValor = new JComboBox<>();
/*   210 */     this.jButton35 = new JButton();
/*   211 */     this.jButton36 = new JButton();
/*   212 */     this.jButton37 = new JButton();
/*   213 */     this.jButton38 = new JButton();
/*   214 */     this.tblGolfCart = new JTabbedPane();
/*   215 */     this.jLayeredPane9 = new JLayeredPane();
/*   216 */     this.lblGolfcart4L9b = new JLabel();
/*   217 */     this.lblGolfcart18b = new JLabel();
/*   218 */     this.lblGolfcart4L18b = new JLabel();
/*   219 */     this.lblTriciclo9b = new JLabel();
/*   220 */     this.lblScooter9b = new JLabel();
/*   221 */     this.lblRefValores = new JLabel();
/*   222 */     this.lblGf9bfds = new JLabel();
/*   223 */     this.lblGf18bs = new JLabel();
/*   224 */     this.lblGf18bfds = new JLabel();
/*   225 */     this.lblGf9bs = new JLabel();
/*   226 */     this.lblGf9bsConvidado = new JLabel();
/*   227 */     this.lblScooter18b = new JLabel();
/*   228 */     this.lblGolfcart9b = new JLabel();
/*   229 */     this.lblGf9bfdsConvidado = new JLabel();
/*   230 */     this.lblGf18bsConvidado = new JLabel();
/*   231 */     this.lblGf18bfdsConvidado = new JLabel();
/*   232 */     this.lblTriciclo18b = new JLabel();
/*   233 */     this.jPanel19 = new JPanel();
/*   234 */     this.jScrollPane1 = new JScrollPane();
/*   235 */     this.tblGreenFee = new JTable();
/*   236 */     this.jPanel20 = new JPanel();
/*   237 */     this.jScrollPane2 = new JScrollPane();
/*   238 */     this.tblConvidado = new JTable();
/*   239 */     this.jPanel21 = new JPanel();
/*   240 */     this.jScrollPane3 = new JScrollPane();
/*   241 */     this.tblScooter = new JTable();
/*   242 */     this.jPanel22 = new JPanel();
/*   243 */     this.jScrollPane4 = new JScrollPane();
/*   244 */     this.tblGolfCarts = new JTable();
/*   245 */     this.jPanel17 = new JPanel();
/*   246 */     this.jLabel23 = new JLabel();
/*   247 */     this.txtCamImgDoc = new JTextField();
/*   248 */     this.txtCamReciboScooterTriciclo = new JTextField();
/*   249 */     this.txtCamDocGolfCart = new JTextField();
/*   250 */     this.txtGreenFeeDoc = new JTextField();
/*   251 */     this.txtOcorrencias = new JTextField();
/*   252 */     this.jButton3 = new JButton();
/*   253 */     this.jButton4 = new JButton();
/*   254 */     this.jButton33 = new JButton();
/*   255 */     this.jButton34 = new JButton();
/*   256 */     this.cbbRefConfig = new JComboBox<>();
/*   257 */     this.jLayeredPane10 = new JLayeredPane();
/*   258 */     this.lblCamImg = new JLabel();
/*   259 */     this.lblReciboTriciclos = new JLabel();
/*   260 */     this.lblGolfCarts = new JLabel();
/*   261 */     this.lblGreenFee = new JLabel();
/*   262 */     this.lblOcocrrencias = new JLabel();
/*   263 */     this.jLabel21 = new JLabel();
/*   264 */     this.jLabel22 = new JLabel();
/*   265 */     this.jLabel24 = new JLabel();
/*   266 */     this.jMenuBar1 = new JMenuBar();
/*       */     
/*   268 */     setDefaultCloseOperation(3);
/*   269 */     setTitle("STARTER HOUSE CLUBE DE GOLFE DE BRASÍLIA ");
/*   270 */     setLocation(new Point(0, 0));
/*   271 */     addComponentListener(new ComponentAdapter() {
/*       */           public void componentShown(ComponentEvent evt) {
/*   273 */             Principal.this.formComponentShown(evt);
/*       */           }
/*       */         });
/*   276 */     addWindowListener(new WindowAdapter() {
/*       */           public void windowOpened(WindowEvent evt) {
/*   278 */             Principal.this.formWindowOpened(evt);
/*       */           }
/*       */         });
/*       */     
/*   282 */     this.JdpPrincipal.setBackground(new Color(163, 189, 163));
/*   283 */     this.JdpPrincipal.addMouseMotionListener(new MouseMotionAdapter() {
/*       */           public void mouseMoved(MouseEvent evt) {
/*   285 */             Principal.this.JdpPrincipalMouseMoved(evt);
/*       */           }
/*       */         });
/*   288 */     this.JdpPrincipal.addComponentListener(new ComponentAdapter() {
/*       */           public void componentShown(ComponentEvent evt) {
/*   290 */             Principal.this.JdpPrincipalComponentShown(evt);
/*       */           }
/*       */         });
/*   293 */     this.JdpPrincipal.addPropertyChangeListener(new PropertyChangeListener() {
/*       */           public void propertyChange(PropertyChangeEvent evt) {
/*   295 */             Principal.this.JdpPrincipalPropertyChange(evt);
/*       */           }
/*       */         });
/*       */     
/*   299 */     this.jTabbedPane1.setForeground(new Color(0, 153, 51));
/*   300 */     this.jTabbedPane1.setTabLayoutPolicy(1);
/*   301 */     this.jTabbedPane1.setTabPlacement(4);
/*   302 */     this.jTabbedPane1.setFont(new Font("Segoe UI", 1, 12));
/*   303 */     this.jTabbedPane1.addComponentListener(new ComponentAdapter() {
/*       */           public void componentShown(ComponentEvent evt) {
/*   305 */             Principal.this.jTabbedPane1ComponentShown(evt);
/*       */           }
/*       */         });
/*       */     
/*   309 */     this.jTabbedPane3.setForeground(new Color(0, 153, 153));
/*   310 */     this.jTabbedPane3.setTabPlacement(4);
/*   311 */     this.jTabbedPane3.setFont(new Font("Segoe UI", 1, 12));
/*       */     
/*   313 */     this.jLayeredPane5.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART'S 4 LUGARES - ALUGUEL - VISITANTE", 0, 0, new Font("Segoe UI", 1, 12), new Color(0, 204, 102)));
/*       */     
/*   315 */     this.jLabel10.setHorizontalAlignment(0);
/*   316 */     this.jLabel10.setIcon(new ImageIcon(getClass().getResource("/VIEW/golfCarts4lInfo670x215.jpg")));
/*       */     
/*   318 */     this.jButton17.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters9Buracos.jpg")));
/*   319 */     this.jButton17.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   321 */             Principal.this.jButton17ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   325 */     this.jButton19.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters18Buracos.jpg")));
/*   326 */     this.jButton19.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   328 */             Principal.this.jButton19ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   332 */     this.jLayeredPane5.setLayer(this.jLabel10, JLayeredPane.DEFAULT_LAYER.intValue());
/*   333 */     this.jLayeredPane5.setLayer(this.jButton17, JLayeredPane.DEFAULT_LAYER.intValue());
/*   334 */     this.jLayeredPane5.setLayer(this.jButton19, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*   336 */     GroupLayout jLayeredPane5Layout = new GroupLayout(this.jLayeredPane5);
/*   337 */     this.jLayeredPane5.setLayout(jLayeredPane5Layout);
/*   338 */     jLayeredPane5Layout.setHorizontalGroup(jLayeredPane5Layout
/*   339 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   340 */         .addGroup(jLayeredPane5Layout.createSequentialGroup()
/*   341 */           .addContainerGap()
/*   342 */           .addComponent(this.jButton17, -2, 306, -2)
/*   343 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   344 */           .addComponent(this.jButton19, -2, 310, -2)
/*   345 */           .addContainerGap())
/*   346 */         .addComponent(this.jLabel10, -1, 722, 32767));
/*       */     
/*   348 */     jLayeredPane5Layout.setVerticalGroup(jLayeredPane5Layout
/*   349 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   350 */         .addGroup(jLayeredPane5Layout.createSequentialGroup()
/*   351 */           .addComponent(this.jLabel10, -2, 207, -2)
/*   352 */           .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*   353 */           .addGroup(jLayeredPane5Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*   354 */             .addComponent(this.jButton19, -1, -1, 32767)
/*   355 */             .addComponent(this.jButton17, -2, 97, -2))
/*   356 */           .addGap(0, 29, 32767)));
/*       */ 
/*       */     
/*   359 */     this.jLayeredPane6.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART'S 2 LUGARES - ALUGUEL - VISITANTE", 0, 0, new Font("Segoe UI", 1, 12), new Color(0, 153, 204)));
/*       */     
/*   361 */     this.jButton18.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters9Buracos.jpg")));
/*   362 */     this.jButton18.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   364 */             Principal.this.jButton18ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   368 */     this.jLabel6.setHorizontalAlignment(0);
/*   369 */     this.jLabel6.setIcon(new ImageIcon(getClass().getResource("/VIEW/golfCartsInfo670x248.jpg")));
/*       */     
/*   371 */     this.jButton20.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters18Buracos.jpg")));
/*   372 */     this.jButton20.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   374 */             Principal.this.jButton20ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   378 */     this.jLayeredPane6.setLayer(this.jButton18, JLayeredPane.DEFAULT_LAYER.intValue());
/*   379 */     this.jLayeredPane6.setLayer(this.jLabel6, JLayeredPane.DEFAULT_LAYER.intValue());
/*   380 */     this.jLayeredPane6.setLayer(this.jButton20, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*   382 */     GroupLayout jLayeredPane6Layout = new GroupLayout(this.jLayeredPane6);
/*   383 */     this.jLayeredPane6.setLayout(jLayeredPane6Layout);
/*   384 */     jLayeredPane6Layout.setHorizontalGroup(jLayeredPane6Layout
/*   385 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   386 */         .addGroup(jLayeredPane6Layout.createSequentialGroup()
/*   387 */           .addContainerGap()
/*   388 */           .addComponent(this.jButton18, -2, 306, -2)
/*   389 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   390 */           .addComponent(this.jButton20, -2, 310, -2)
/*   391 */           .addContainerGap())
/*   392 */         .addComponent(this.jLabel6, -1, 722, 32767));
/*       */     
/*   394 */     jLayeredPane6Layout.setVerticalGroup(jLayeredPane6Layout
/*   395 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   396 */         .addGroup(jLayeredPane6Layout.createSequentialGroup()
/*   397 */           .addComponent(this.jLabel6, -1, -1, 32767)
/*   398 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   399 */           .addGroup(jLayeredPane6Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   400 */             .addComponent(this.jButton20, GroupLayout.Alignment.TRAILING, -2, 96, -2)
/*   401 */             .addComponent(this.jButton18, GroupLayout.Alignment.TRAILING, -2, 96, -2))
/*   402 */           .addContainerGap()));
/*       */ 
/*       */     
/*   405 */     GroupLayout jPanel7Layout = new GroupLayout(this.jPanel7);
/*   406 */     this.jPanel7.setLayout(jPanel7Layout);
/*   407 */     jPanel7Layout.setHorizontalGroup(jPanel7Layout
/*   408 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   409 */         .addGroup(jPanel7Layout.createSequentialGroup()
/*   410 */           .addGroup(jPanel7Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   411 */             .addComponent(this.jLayeredPane6, GroupLayout.Alignment.TRAILING)
/*   412 */             .addComponent(this.jLayeredPane5, GroupLayout.Alignment.TRAILING))
/*   413 */           .addContainerGap()));
/*       */     
/*   415 */     jPanel7Layout.setVerticalGroup(jPanel7Layout
/*   416 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   417 */         .addGroup(GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
/*   418 */           .addContainerGap()
/*   419 */           .addComponent(this.jLayeredPane6, -2, -1, -2)
/*   420 */           .addGap(18, 18, 18)
/*   421 */           .addComponent(this.jLayeredPane5, -2, -1, -2)
/*   422 */           .addContainerGap(81, 32767)));
/*       */ 
/*       */     
/*   425 */     this.jTabbedPane3.addTab("GOLF CARTS - CARRINHOS", this.jPanel7);
/*       */     
/*   427 */     this.jLayeredPane1.setBorder(BorderFactory.createTitledBorder(null, "SCOOTER - ALUGUEL - VISITANTES", 0, 0, new Font("Segoe UI", 1, 14), new Color(204, 0, 51)));
/*       */     
/*   429 */     this.jLabel3.setHorizontalAlignment(0);
/*   430 */     this.jLabel3.setIcon(new ImageIcon(getClass().getResource("/VIEW/infoScooters.jpg")));
/*       */     
/*   432 */     this.jButton7.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters9Buracos.jpg")));
/*   433 */     this.jButton7.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   435 */             Principal.this.jButton7ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   439 */     this.jButton10.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters18Buracos.jpg")));
/*   440 */     this.jButton10.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   442 */             Principal.this.jButton10ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   446 */     this.jLayeredPane1.setLayer(this.jLabel3, JLayeredPane.DEFAULT_LAYER.intValue());
/*   447 */     this.jLayeredPane1.setLayer(this.jButton7, JLayeredPane.DEFAULT_LAYER.intValue());
/*   448 */     this.jLayeredPane1.setLayer(this.jButton10, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*   450 */     GroupLayout jLayeredPane1Layout = new GroupLayout(this.jLayeredPane1);
/*   451 */     this.jLayeredPane1.setLayout(jLayeredPane1Layout);
/*   452 */     jLayeredPane1Layout.setHorizontalGroup(jLayeredPane1Layout
/*   453 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   454 */         .addGroup(jLayeredPane1Layout.createSequentialGroup()
/*   455 */           .addGroup(jLayeredPane1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   456 */             .addGroup(jLayeredPane1Layout.createSequentialGroup()
/*   457 */               .addComponent(this.jButton7, -2, 306, -2)
/*   458 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   459 */               .addComponent(this.jButton10, -2, 310, -2))
/*   460 */             .addComponent(this.jLabel3, -2, 0, 32767))
/*   461 */           .addContainerGap()));
/*       */     
/*   463 */     jLayeredPane1Layout.setVerticalGroup(jLayeredPane1Layout
/*   464 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   465 */         .addGroup(jLayeredPane1Layout.createSequentialGroup()
/*   466 */           .addComponent(this.jLabel3)
/*   467 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   468 */           .addGroup(jLayeredPane1Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*   469 */             .addComponent(this.jButton7, -1, -1, 32767)
/*   470 */             .addComponent(this.jButton10, -1, -1, 32767))
/*   471 */           .addContainerGap()));
/*       */ 
/*       */     
/*   474 */     this.jLayeredPane2.setBorder(BorderFactory.createTitledBorder(null, "TRICICLOS- ALUGUEL - VISITANTES", 0, 0, new Font("Segoe UI", 1, 14), new Color(0, 153, 153)));
/*       */     
/*   476 */     this.jLabel7.setHorizontalAlignment(0);
/*   477 */     this.jLabel7.setIcon(new ImageIcon(getClass().getResource("/VIEW/infoTriciclos.jpg")));
/*   478 */     this.jLabel7.setVerticalAlignment(1);
/*       */     
/*   480 */     this.jButton11.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters9Buracos.jpg")));
/*   481 */     this.jButton11.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   483 */             Principal.this.jButton11ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   487 */     this.jButton12.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters18Buracos.jpg")));
/*   488 */     this.jButton12.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   490 */             Principal.this.jButton12ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   494 */     this.jLayeredPane2.setLayer(this.jLabel7, JLayeredPane.DEFAULT_LAYER.intValue());
/*   495 */     this.jLayeredPane2.setLayer(this.jButton11, JLayeredPane.DEFAULT_LAYER.intValue());
/*   496 */     this.jLayeredPane2.setLayer(this.jButton12, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*   498 */     GroupLayout jLayeredPane2Layout = new GroupLayout(this.jLayeredPane2);
/*   499 */     this.jLayeredPane2.setLayout(jLayeredPane2Layout);
/*   500 */     jLayeredPane2Layout.setHorizontalGroup(jLayeredPane2Layout
/*   501 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   502 */         .addGroup(jLayeredPane2Layout.createSequentialGroup()
/*   503 */           .addGroup(jLayeredPane2Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   504 */             .addComponent(this.jLabel7, -1, 710, 32767)
/*   505 */             .addGroup(jLayeredPane2Layout.createSequentialGroup()
/*   506 */               .addComponent(this.jButton11, -2, 306, -2)
/*   507 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   508 */               .addComponent(this.jButton12, -2, 310, -2)))
/*   509 */           .addContainerGap()));
/*       */     
/*   511 */     jLayeredPane2Layout.setVerticalGroup(jLayeredPane2Layout
/*   512 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   513 */         .addGroup(jLayeredPane2Layout.createSequentialGroup()
/*   514 */           .addComponent(this.jLabel7)
/*   515 */           .addGap(18, 18, 32767)
/*   516 */           .addGroup(jLayeredPane2Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*   517 */             .addComponent(this.jButton12, -1, -1, 32767)
/*   518 */             .addComponent(this.jButton11, -2, 0, 32767))
/*   519 */           .addGap(52, 52, 52)));
/*       */ 
/*       */     
/*   522 */     GroupLayout jPanel8Layout = new GroupLayout(this.jPanel8);
/*   523 */     this.jPanel8.setLayout(jPanel8Layout);
/*   524 */     jPanel8Layout.setHorizontalGroup(jPanel8Layout
/*   525 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   526 */         .addGroup(jPanel8Layout.createSequentialGroup()
/*   527 */           .addGroup(jPanel8Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   528 */             .addComponent(this.jLayeredPane1)
/*   529 */             .addComponent(this.jLayeredPane2, GroupLayout.Alignment.TRAILING))
/*   530 */           .addContainerGap()));
/*       */     
/*   532 */     jPanel8Layout.setVerticalGroup(jPanel8Layout
/*   533 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   534 */         .addGroup(jPanel8Layout.createSequentialGroup()
/*   535 */           .addComponent(this.jLayeredPane1, -2, 377, -2)
/*   536 */           .addGap(28, 28, 28)
/*   537 */           .addComponent(this.jLayeredPane2, -2, 380, -2)
/*   538 */           .addContainerGap(85, 32767)));
/*       */ 
/*       */     
/*   541 */     this.jTabbedPane3.addTab("SCOOTER- TRICICLOS", this.jPanel8);
/*       */     
/*   543 */     this.jTabbedPane5.setForeground(new Color(204, 0, 0));
/*   544 */     this.jTabbedPane5.setTabLayoutPolicy(1);
/*   545 */     this.jTabbedPane5.setFont(new Font("Arial", 0, 12));
/*       */     
/*   547 */     this.jLayeredPane8.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART'S 2 LUGARES - ALUGUEL PARA ASSOCIADOS", 0, 0, new Font("Segoe UI", 1, 12), new Color(0, 153, 204)));
/*       */     
/*   549 */     this.jButton23.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters9Buracos.jpg")));
/*   550 */     this.jButton23.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   552 */             Principal.this.jButton23ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   556 */     this.jLabel12.setHorizontalAlignment(0);
/*   557 */     this.jLabel12.setIcon(new ImageIcon(getClass().getResource("/VIEW/golfCartsInfo670x248.jpg")));
/*       */     
/*   559 */     this.jButton24.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters18Buracos.jpg")));
/*   560 */     this.jButton24.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   562 */             Principal.this.jButton24ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   566 */     this.jLayeredPane8.setLayer(this.jButton23, JLayeredPane.DEFAULT_LAYER.intValue());
/*   567 */     this.jLayeredPane8.setLayer(this.jLabel12, JLayeredPane.DEFAULT_LAYER.intValue());
/*   568 */     this.jLayeredPane8.setLayer(this.jButton24, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*   570 */     GroupLayout jLayeredPane8Layout = new GroupLayout(this.jLayeredPane8);
/*   571 */     this.jLayeredPane8.setLayout(jLayeredPane8Layout);
/*   572 */     jLayeredPane8Layout.setHorizontalGroup(jLayeredPane8Layout
/*   573 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   574 */         .addGroup(jLayeredPane8Layout.createSequentialGroup()
/*   575 */           .addComponent(this.jButton23, -2, 306, -2)
/*   576 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   577 */           .addComponent(this.jButton24, -2, 310, -2))
/*   578 */         .addComponent(this.jLabel12, -1, 729, 32767));
/*       */     
/*   580 */     jLayeredPane8Layout.setVerticalGroup(jLayeredPane8Layout
/*   581 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   582 */         .addGroup(jLayeredPane8Layout.createSequentialGroup()
/*   583 */           .addComponent(this.jLabel12, -1, -1, 32767)
/*   584 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   585 */           .addGroup(jLayeredPane8Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   586 */             .addComponent(this.jButton24, GroupLayout.Alignment.TRAILING, -2, 96, -2)
/*   587 */             .addComponent(this.jButton23, GroupLayout.Alignment.TRAILING, -2, 96, -2))
/*   588 */           .addContainerGap()));
/*       */ 
/*       */     
/*   591 */     this.jLayeredPane7.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART'S 4 LUGARES - ALUGUEL PARA ASSOCIADOS", 0, 0, new Font("Segoe UI", 1, 12), new Color(0, 204, 102)));
/*       */     
/*   593 */     this.jLabel11.setHorizontalAlignment(0);
/*   594 */     this.jLabel11.setIcon(new ImageIcon(getClass().getResource("/VIEW/golfCarts4lInfo670x215.jpg")));
/*       */     
/*   596 */     this.jButton21.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters9Buracos.jpg")));
/*   597 */     this.jButton21.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   599 */             Principal.this.jButton21ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   603 */     this.jButton22.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters18Buracos.jpg")));
/*   604 */     this.jButton22.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   606 */             Principal.this.jButton22ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   610 */     this.jLayeredPane7.setLayer(this.jLabel11, JLayeredPane.DEFAULT_LAYER.intValue());
/*   611 */     this.jLayeredPane7.setLayer(this.jButton21, JLayeredPane.DEFAULT_LAYER.intValue());
/*   612 */     this.jLayeredPane7.setLayer(this.jButton22, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*   614 */     GroupLayout jLayeredPane7Layout = new GroupLayout(this.jLayeredPane7);
/*   615 */     this.jLayeredPane7.setLayout(jLayeredPane7Layout);
/*   616 */     jLayeredPane7Layout.setHorizontalGroup(jLayeredPane7Layout
/*   617 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   618 */         .addComponent(this.jLabel11, -1, 729, 32767)
/*   619 */         .addGroup(jLayeredPane7Layout.createSequentialGroup()
/*   620 */           .addComponent(this.jButton21, -2, 306, -2)
/*   621 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   622 */           .addComponent(this.jButton22, -2, 310, -2)));
/*       */     
/*   624 */     jLayeredPane7Layout.setVerticalGroup(jLayeredPane7Layout
/*   625 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   626 */         .addGroup(jLayeredPane7Layout.createSequentialGroup()
/*   627 */           .addComponent(this.jLabel11, -2, 207, -2)
/*   628 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 26, 32767)
/*   629 */           .addGroup(jLayeredPane7Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   630 */             .addComponent(this.jButton21, GroupLayout.Alignment.TRAILING, -2, 97, -2)
/*   631 */             .addComponent(this.jButton22, GroupLayout.Alignment.TRAILING))));
/*       */ 
/*       */     
/*   634 */     GroupLayout jPanel9Layout = new GroupLayout(this.jPanel9);
/*   635 */     this.jPanel9.setLayout(jPanel9Layout);
/*   636 */     jPanel9Layout.setHorizontalGroup(jPanel9Layout
/*   637 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   638 */         .addComponent(this.jLayeredPane8)
/*   639 */         .addComponent(this.jLayeredPane7));
/*       */     
/*   641 */     jPanel9Layout.setVerticalGroup(jPanel9Layout
/*   642 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   643 */         .addGroup(jPanel9Layout.createSequentialGroup()
/*   644 */           .addComponent(this.jLayeredPane8, -2, -1, -2)
/*   645 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   646 */           .addComponent(this.jLayeredPane7)
/*   647 */           .addGap(96, 96, 96)));
/*       */ 
/*       */     
/*   650 */     this.jTabbedPane5.addTab("GOLF CART'S - ASSOCIADOS", this.jPanel9);
/*       */     
/*   652 */     this.jLayeredPane3.setBorder(BorderFactory.createTitledBorder(null, "SCOOTER - ALUGUEL PARA ASSOCIADOS", 0, 0, new Font("Segoe UI", 1, 12), new Color(204, 0, 51)));
/*       */     
/*   654 */     this.jLabel8.setHorizontalAlignment(0);
/*   655 */     this.jLabel8.setIcon(new ImageIcon(getClass().getResource("/VIEW/infoScooters.jpg")));
/*       */     
/*   657 */     this.jButton13.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters9Buracos.jpg")));
/*   658 */     this.jButton13.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   660 */             Principal.this.jButton13ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   664 */     this.jButton14.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters18Buracos.jpg")));
/*   665 */     this.jButton14.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   667 */             Principal.this.jButton14ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   671 */     this.jLayeredPane3.setLayer(this.jLabel8, JLayeredPane.DEFAULT_LAYER.intValue());
/*   672 */     this.jLayeredPane3.setLayer(this.jButton13, JLayeredPane.DEFAULT_LAYER.intValue());
/*   673 */     this.jLayeredPane3.setLayer(this.jButton14, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*   675 */     GroupLayout jLayeredPane3Layout = new GroupLayout(this.jLayeredPane3);
/*   676 */     this.jLayeredPane3.setLayout(jLayeredPane3Layout);
/*   677 */     jLayeredPane3Layout.setHorizontalGroup(jLayeredPane3Layout
/*   678 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   679 */         .addGroup(jLayeredPane3Layout.createSequentialGroup()
/*   680 */           .addGroup(jLayeredPane3Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   681 */             .addGroup(jLayeredPane3Layout.createSequentialGroup()
/*   682 */               .addComponent(this.jButton13, -2, 306, -2)
/*   683 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   684 */               .addComponent(this.jButton14, -2, 310, -2))
/*   685 */             .addComponent(this.jLabel8, -2, 0, 32767))
/*   686 */           .addContainerGap()));
/*       */     
/*   688 */     jLayeredPane3Layout.setVerticalGroup(jLayeredPane3Layout
/*   689 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   690 */         .addGroup(jLayeredPane3Layout.createSequentialGroup()
/*   691 */           .addComponent(this.jLabel8)
/*   692 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   693 */           .addGroup(jLayeredPane3Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*   694 */             .addComponent(this.jButton13, -1, -1, 32767)
/*   695 */             .addComponent(this.jButton14, -1, -1, 32767))
/*   696 */           .addContainerGap()));
/*       */ 
/*       */     
/*   699 */     this.jLayeredPane4.setBorder(BorderFactory.createTitledBorder(null, "TRICICLOS- ALUGUEL PARA ASSOCIADOS", 0, 0, new Font("Segoe UI", 1, 12), new Color(0, 153, 153)));
/*       */     
/*   701 */     this.jLabel9.setHorizontalAlignment(0);
/*   702 */     this.jLabel9.setIcon(new ImageIcon(getClass().getResource("/VIEW/infoTriciclos.jpg")));
/*   703 */     this.jLabel9.setVerticalAlignment(1);
/*       */     
/*   705 */     this.jButton15.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters9Buracos.jpg")));
/*   706 */     this.jButton15.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   708 */             Principal.this.jButton15ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   712 */     this.jButton16.setIcon(new ImageIcon(getClass().getResource("/VIEW/Scooters18Buracos.jpg")));
/*   713 */     this.jButton16.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   715 */             Principal.this.jButton16ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   719 */     this.jLayeredPane4.setLayer(this.jLabel9, JLayeredPane.DEFAULT_LAYER.intValue());
/*   720 */     this.jLayeredPane4.setLayer(this.jButton15, JLayeredPane.DEFAULT_LAYER.intValue());
/*   721 */     this.jLayeredPane4.setLayer(this.jButton16, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*   723 */     GroupLayout jLayeredPane4Layout = new GroupLayout(this.jLayeredPane4);
/*   724 */     this.jLayeredPane4.setLayout(jLayeredPane4Layout);
/*   725 */     jLayeredPane4Layout.setHorizontalGroup(jLayeredPane4Layout
/*   726 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   727 */         .addGroup(jLayeredPane4Layout.createSequentialGroup()
/*   728 */           .addGroup(jLayeredPane4Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   729 */             .addComponent(this.jLabel9, -1, 693, 32767)
/*   730 */             .addGroup(jLayeredPane4Layout.createSequentialGroup()
/*   731 */               .addComponent(this.jButton15, -2, 306, -2)
/*   732 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   733 */               .addComponent(this.jButton16, -2, 310, -2)))
/*   734 */           .addContainerGap()));
/*       */     
/*   736 */     jLayeredPane4Layout.setVerticalGroup(jLayeredPane4Layout
/*   737 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   738 */         .addGroup(jLayeredPane4Layout.createSequentialGroup()
/*   739 */           .addComponent(this.jLabel9)
/*   740 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   741 */           .addGroup(jLayeredPane4Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*   742 */             .addComponent(this.jButton16, -1, -1, 32767)
/*   743 */             .addComponent(this.jButton15, -2, 0, 32767))
/*   744 */           .addContainerGap()));
/*       */ 
/*       */     
/*   747 */     GroupLayout jPanel10Layout = new GroupLayout(this.jPanel10);
/*   748 */     this.jPanel10.setLayout(jPanel10Layout);
/*   749 */     jPanel10Layout.setHorizontalGroup(jPanel10Layout
/*   750 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   751 */         .addGroup(GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
/*   752 */           .addContainerGap()
/*   753 */           .addGroup(jPanel10Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/*   754 */             .addComponent(this.jLayeredPane3)
/*   755 */             .addComponent(this.jLayeredPane4))
/*   756 */           .addContainerGap()));
/*       */     
/*   758 */     jPanel10Layout.setVerticalGroup(jPanel10Layout
/*   759 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   760 */         .addGroup(jPanel10Layout.createSequentialGroup()
/*   761 */           .addContainerGap()
/*   762 */           .addComponent(this.jLayeredPane3, -2, 377, -2)
/*   763 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   764 */           .addComponent(this.jLayeredPane4)
/*   765 */           .addGap(95, 95, 95)));
/*       */ 
/*       */     
/*   768 */     this.jTabbedPane5.addTab("SCOOTER-TRICICLOS - ASSOCIADOS", this.jPanel10);
/*       */     
/*   770 */     this.jTabbedPane3.addTab("ASSOCIADOS", this.jTabbedPane5);
/*       */     
/*   772 */     GroupLayout jPanel1Layout = new GroupLayout(this.jPanel1);
/*   773 */     this.jPanel1.setLayout(jPanel1Layout);
/*   774 */     jPanel1Layout.setHorizontalGroup(jPanel1Layout
/*   775 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   776 */         .addComponent(this.jTabbedPane3, GroupLayout.Alignment.TRAILING));
/*       */     
/*   778 */     jPanel1Layout.setVerticalGroup(jPanel1Layout
/*   779 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   780 */         .addComponent(this.jTabbedPane3));
/*       */ 
/*       */     
/*   783 */     this.jTabbedPane1.addTab("ALUGUEL DE VEÍCULOS ELÉTRICOS", this.jPanel1);
/*       */     
/*   785 */     this.jTabbedPane2.setBorder(BorderFactory.createBevelBorder(0, null, new Color(51, 204, 0), null, null));
/*   786 */     this.jTabbedPane2.setTabLayoutPolicy(1);
/*       */     
/*   788 */     this.jButton6.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee9Buracos180.jpg")));
/*   789 */     this.jButton6.setBorder(BorderFactory.createBevelBorder(0, null, new Color(204, 204, 204), null, null));
/*   790 */     this.jButton6.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   792 */             Principal.this.jButton6ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   796 */     this.jLabel4.setHorizontalAlignment(0);
/*   797 */     this.jLabel4.setIcon(new ImageIcon(getClass().getResource("/VIEW/tercaAsexta.jpg")));
/*       */     
/*   799 */     this.jButton8.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee18Buracos400.jpg")));
/*   800 */     this.jButton8.setBorder(BorderFactory.createBevelBorder(0, null, Color.lightGray, null, null));
/*   801 */     this.jButton8.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   803 */             Principal.this.jButton8ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   807 */     this.jButton9.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee9Buracos320.jpg")));
/*   808 */     this.jButton9.setBorder(BorderFactory.createBevelBorder(0, null, Color.lightGray, null, null));
/*   809 */     this.jButton9.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   811 */             Principal.this.jButton9ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   815 */     this.jLabel5.setHorizontalAlignment(0);
/*   816 */     this.jLabel5.setIcon(new ImageIcon(getClass().getResource("/VIEW/sabadoDomingoferiado.jpg")));
/*       */     
/*   818 */     this.jButton5.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee18Buracos250.jpg")));
/*   819 */     this.jButton5.setBorder(BorderFactory.createBevelBorder(0, null, new Color(153, 153, 153), null, null));
/*   820 */     this.jButton5.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   822 */             Principal.this.jButton5ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   826 */     this.jLabel20.setFont(new Font("Segoe UI", 1, 24));
/*   827 */     this.jLabel20.setForeground(new Color(0, 153, 153));
/*   828 */     this.jLabel20.setHorizontalAlignment(0);
/*   829 */     this.jLabel20.setText("VISITANTE");
/*       */     
/*   831 */     this.jLabel2.setHorizontalAlignment(0);
/*   832 */     this.jLabel2.setIcon(new ImageIcon(getClass().getResource("/VIEW/cgbGiftelaGreenFee (1).gif")));
/*       */     
/*   834 */     GroupLayout jPanel6Layout = new GroupLayout(this.jPanel6);
/*   835 */     this.jPanel6.setLayout(jPanel6Layout);
/*   836 */     jPanel6Layout.setHorizontalGroup(jPanel6Layout
/*   837 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   838 */         .addGroup(jPanel6Layout.createSequentialGroup()
/*   839 */           .addContainerGap()
/*   840 */           .addComponent(this.jLabel2)
/*   841 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 74, 32767)
/*   842 */           .addGroup(jPanel6Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   843 */             .addGroup(GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
/*   844 */               .addGroup(jPanel6Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   845 */                 .addComponent(this.jLabel20, -2, 143, -2)
/*   846 */                 .addComponent(this.jButton8, -2, 343, -2)
/*   847 */                 .addGroup(jPanel6Layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/*   848 */                   .addComponent(this.jButton5, GroupLayout.Alignment.LEADING, -2, 0, 32767)
/*   849 */                   .addComponent(this.jButton6, GroupLayout.Alignment.LEADING, -2, 0, 32767)
/*   850 */                   .addComponent(this.jLabel4, GroupLayout.Alignment.LEADING, -1, -1, 32767)))
/*   851 */               .addGap(24, 24, 24))
/*   852 */             .addGroup(jPanel6Layout.createSequentialGroup()
/*   853 */               .addGroup(jPanel6Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/*   854 */                 .addComponent(this.jButton9, -2, 343, -2)
/*   855 */                 .addComponent(this.jLabel5))
/*   856 */               .addContainerGap()))));
/*       */     
/*   858 */     jPanel6Layout.setVerticalGroup(jPanel6Layout
/*   859 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   860 */         .addGroup(jPanel6Layout.createSequentialGroup()
/*   861 */           .addContainerGap()
/*   862 */           .addGroup(jPanel6Layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/*   863 */             .addComponent(this.jLabel2, -1, -1, 32767)
/*   864 */             .addGroup(jPanel6Layout.createSequentialGroup()
/*   865 */               .addComponent(this.jLabel20)
/*   866 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*   867 */               .addComponent(this.jLabel4, -2, 52, -2)
/*   868 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   869 */               .addComponent(this.jButton6)
/*   870 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   871 */               .addComponent(this.jButton5, -2, 122, -2)
/*   872 */               .addGap(43, 43, 43)
/*   873 */               .addComponent(this.jLabel5)
/*   874 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   875 */               .addComponent(this.jButton9, -2, 129, -2)
/*   876 */               .addGap(18, 18, 18)
/*   877 */               .addComponent(this.jButton8)))
/*   878 */           .addGap(0, 55, 32767)));
/*       */ 
/*       */     
/*   881 */     this.jTabbedPane2.addTab("GREEN FEE", this.jPanel6);
/*       */     
/*   883 */     this.jButton29.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee9Buracos180.jpg")));
/*   884 */     this.jButton29.setBorder(BorderFactory.createBevelBorder(0, null, new Color(204, 204, 204), null, null));
/*   885 */     this.jButton29.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   887 */             Principal.this.jButton29ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   891 */     this.jLabel15.setHorizontalAlignment(0);
/*   892 */     this.jLabel15.setIcon(new ImageIcon(getClass().getResource("/VIEW/tercaAsexta.jpg")));
/*       */     
/*   894 */     this.jButton30.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee18Buracos400.jpg")));
/*   895 */     this.jButton30.setBorder(BorderFactory.createBevelBorder(0, null, Color.lightGray, null, null));
/*   896 */     this.jButton30.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   898 */             Principal.this.jButton30ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   902 */     this.jButton31.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee9Buracos320.jpg")));
/*   903 */     this.jButton31.setBorder(BorderFactory.createBevelBorder(0, null, Color.lightGray, null, null));
/*   904 */     this.jButton31.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   906 */             Principal.this.jButton31ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   910 */     this.jLabel16.setHorizontalAlignment(0);
/*   911 */     this.jLabel16.setIcon(new ImageIcon(getClass().getResource("/VIEW/sabadoDomingoferiado.jpg")));
/*       */     
/*   913 */     this.jButton32.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee18Buracos250.jpg")));
/*   914 */     this.jButton32.setBorder(BorderFactory.createBevelBorder(0, null, new Color(153, 153, 153), null, null));
/*   915 */     this.jButton32.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   917 */             Principal.this.jButton32ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   921 */     this.jLabel17.setFont(new Font("Segoe UI", 1, 18));
/*   922 */     this.jLabel17.setForeground(new Color(255, 0, 0));
/*   923 */     this.jLabel17.setHorizontalAlignment(0);
/*   924 */     this.jLabel17.setText("CONVIDADO");
/*   925 */     this.jLabel17.addMouseListener(new MouseAdapter() {
/*       */           public void mouseClicked(MouseEvent evt) {
/*   927 */             Principal.this.jLabel17MouseClicked(evt);
/*       */           }
/*       */         });
/*       */     
/*   931 */     this.jButton39.setFont(new Font("Segoe UI", 1, 14));
/*   932 */     this.jButton39.setForeground(new Color(0, 153, 153));
/*   933 */     this.jButton39.setText("CONTROLE DE CONVITE");
/*   934 */     this.jButton39.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   936 */             Principal.this.jButton39ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   940 */     this.jLabel18.setHorizontalAlignment(0);
/*   941 */     this.jLabel18.setIcon(new ImageIcon(getClass().getResource("/VIEW/cgbGiftelaGreenFee (2).gif")));
/*       */     
/*   943 */     GroupLayout jPanel15Layout = new GroupLayout(this.jPanel15);
/*   944 */     this.jPanel15.setLayout(jPanel15Layout);
/*   945 */     jPanel15Layout.setHorizontalGroup(jPanel15Layout
/*   946 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   947 */         .addGroup(GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
/*   948 */           .addContainerGap()
/*   949 */           .addComponent(this.jLabel18)
/*   950 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 74, 32767)
/*   951 */           .addGroup(jPanel15Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*   952 */             .addComponent(this.jButton39, GroupLayout.Alignment.TRAILING, -1, -1, 32767)
/*   953 */             .addComponent(this.jButton30, GroupLayout.Alignment.TRAILING, -1, -1, 32767)
/*   954 */             .addComponent(this.jButton31, GroupLayout.Alignment.TRAILING, -1, -1, 32767)
/*   955 */             .addComponent(this.jButton32, GroupLayout.Alignment.TRAILING, -1, -1, 32767)
/*   956 */             .addComponent(this.jButton29, GroupLayout.Alignment.TRAILING, -1, -1, 32767)
/*   957 */             .addComponent(this.jLabel15)
/*   958 */             .addComponent(this.jLabel16)
/*   959 */             .addComponent(this.jLabel17))
/*   960 */           .addContainerGap()));
/*       */     
/*   962 */     jPanel15Layout.setVerticalGroup(jPanel15Layout
/*   963 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*   964 */         .addGroup(jPanel15Layout.createSequentialGroup()
/*   965 */           .addGroup(jPanel15Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*   966 */             .addGroup(jPanel15Layout.createSequentialGroup()
/*   967 */               .addComponent(this.jLabel17)
/*   968 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   969 */               .addComponent(this.jButton39, -2, 50, -2)
/*   970 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   971 */               .addComponent(this.jLabel15, -2, 52, -2)
/*   972 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   973 */               .addComponent(this.jButton29)
/*   974 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   975 */               .addComponent(this.jButton32, -2, 122, -2)
/*   976 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   977 */               .addComponent(this.jLabel16)
/*   978 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*   979 */               .addComponent(this.jButton31, -2, 129, -2)
/*   980 */               .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*   981 */               .addComponent(this.jButton30))
/*   982 */             .addGroup(jPanel15Layout.createSequentialGroup()
/*   983 */               .addContainerGap()
/*   984 */               .addComponent(this.jLabel18)))
/*   985 */           .addContainerGap(57, 32767)));
/*       */ 
/*       */     
/*   988 */     this.jTabbedPane2.addTab("GREEN FEE - CONVIDADO", this.jPanel15);
/*       */     
/*   990 */     this.jButton25.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee9Buracos180.jpg")));
/*   991 */     this.jButton25.setBorder(BorderFactory.createBevelBorder(0, null, new Color(204, 204, 204), null, null));
/*   992 */     this.jButton25.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*   994 */             Principal.this.jButton25ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*   998 */     this.jLabel13.setHorizontalAlignment(0);
/*   999 */     this.jLabel13.setIcon(new ImageIcon(getClass().getResource("/VIEW/tercaAsexta.jpg")));
/*       */     
/*  1001 */     this.jButton26.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee18Buracos400.jpg")));
/*  1002 */     this.jButton26.setBorder(BorderFactory.createBevelBorder(0, null, Color.lightGray, null, null));
/*  1003 */     this.jButton26.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1005 */             Principal.this.jButton26ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1009 */     this.jButton27.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee9Buracos320.jpg")));
/*  1010 */     this.jButton27.setBorder(BorderFactory.createBevelBorder(0, null, Color.lightGray, null, null));
/*  1011 */     this.jButton27.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1013 */             Principal.this.jButton27ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1017 */     this.jLabel14.setHorizontalAlignment(0);
/*  1018 */     this.jLabel14.setIcon(new ImageIcon(getClass().getResource("/VIEW/sabadoDomingoferiado.jpg")));
/*       */     
/*  1020 */     this.jButton28.setIcon(new ImageIcon(getClass().getResource("/VIEW/greenFee18Buracos250.jpg")));
/*  1021 */     this.jButton28.setBorder(BorderFactory.createBevelBorder(0, null, new Color(153, 153, 153), null, null));
/*  1022 */     this.jButton28.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1024 */             Principal.this.jButton28ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1028 */     this.jLabel19.setFont(new Font("Segoe UI", 1, 24));
/*  1029 */     this.jLabel19.setForeground(new Color(51, 204, 0));
/*  1030 */     this.jLabel19.setHorizontalAlignment(0);
/*  1031 */     this.jLabel19.setText("SÓCIO");
/*       */     
/*  1033 */     this.jLabel27.setHorizontalAlignment(0);
/*  1034 */     this.jLabel27.setIcon(new ImageIcon(getClass().getResource("/VIEW/cgbGiftelaGreenFee (3).gif")));
/*       */     
/*  1036 */     GroupLayout jPanel13Layout = new GroupLayout(this.jPanel13);
/*  1037 */     this.jPanel13.setLayout(jPanel13Layout);
/*  1038 */     jPanel13Layout.setHorizontalGroup(jPanel13Layout
/*  1039 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1040 */         .addGroup(jPanel13Layout.createSequentialGroup()
/*  1041 */           .addContainerGap()
/*  1042 */           .addComponent(this.jLabel27)
/*  1043 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 74, 32767)
/*  1044 */           .addGroup(jPanel13Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1045 */             .addGroup(GroupLayout.Alignment.TRAILING, jPanel13Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1046 */               .addGroup(jPanel13Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  1047 */                 .addComponent(this.jButton26, GroupLayout.Alignment.TRAILING, -1, -1, 32767)
/*  1048 */                 .addComponent(this.jButton27, GroupLayout.Alignment.TRAILING)
/*  1049 */                 .addComponent(this.jLabel13))
/*  1050 */               .addComponent(this.jLabel19)
/*  1051 */               .addComponent(this.jLabel14))
/*  1052 */             .addComponent(this.jButton25, GroupLayout.Alignment.TRAILING)
/*  1053 */             .addComponent(this.jButton28, GroupLayout.Alignment.TRAILING, -2, 355, -2))
/*  1054 */           .addContainerGap()));
/*       */     
/*  1056 */     jPanel13Layout.setVerticalGroup(jPanel13Layout
/*  1057 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1058 */         .addGroup(jPanel13Layout.createSequentialGroup()
/*  1059 */           .addGroup(jPanel13Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1060 */             .addGroup(jPanel13Layout.createSequentialGroup()
/*  1061 */               .addComponent(this.jLabel19)
/*  1062 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1063 */               .addComponent(this.jLabel13, -2, 52, -2)
/*  1064 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1065 */               .addComponent(this.jButton25)
/*  1066 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1067 */               .addComponent(this.jButton28, -2, 122, -2)
/*  1068 */               .addGap(66, 66, 66)
/*  1069 */               .addComponent(this.jLabel14)
/*  1070 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1071 */               .addComponent(this.jButton27, -2, 129, -2)
/*  1072 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1073 */               .addComponent(this.jButton26))
/*  1074 */             .addGroup(jPanel13Layout.createSequentialGroup()
/*  1075 */               .addContainerGap()
/*  1076 */               .addComponent(this.jLabel27, -2, 720, -2)))
/*  1077 */           .addContainerGap(56, 32767)));
/*       */ 
/*       */     
/*  1080 */     this.jTabbedPane2.addTab("GREEN FEE - ASSOCIADO", this.jPanel13);
/*       */     
/*  1082 */     GroupLayout jPanel4Layout = new GroupLayout(this.jPanel4);
/*  1083 */     this.jPanel4.setLayout(jPanel4Layout);
/*  1084 */     jPanel4Layout.setHorizontalGroup(jPanel4Layout
/*  1085 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1086 */         .addGroup(jPanel4Layout.createSequentialGroup()
/*  1087 */           .addContainerGap()
/*  1088 */           .addComponent(this.jTabbedPane2, -2, 868, -2)
/*  1089 */           .addGap(35, 35, 35)));
/*       */     
/*  1091 */     jPanel4Layout.setVerticalGroup(jPanel4Layout
/*  1092 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1093 */         .addGroup(jPanel4Layout.createSequentialGroup()
/*  1094 */           .addComponent(this.jTabbedPane2, -2, -1, -2)
/*  1095 */           .addGap(0, 26, 32767)));
/*       */ 
/*       */     
/*  1098 */     this.jTabbedPane1.addTab("GREEN FEE", this.jPanel4);
/*       */     
/*  1100 */     this.jTable1.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4" }));
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1111 */     this.jScrollPane5.setViewportView(this.jTable1);
/*       */     
/*  1113 */     this.jComboBox1.setModel(new DefaultComboBoxModel<>(new String[] { "GOLF CART 02 LUGARES", "GOLF CART 04 LUGARES", "SCOOTER ELÉTRICA", "TRICICLO ELÉTRICO" }));
/*  1114 */     this.jComboBox1.setBorder(BorderFactory.createTitledBorder("TIPO DE VEÍCULO"));
/*  1115 */     this.jComboBox1.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1117 */             Principal.this.jComboBox1ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1121 */     this.jTextField1.setBorder(BorderFactory.createTitledBorder("NOME"));
/*  1122 */     this.jTextField1.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1124 */             Principal.this.jTextField1ActionPerformed(evt);
/*       */           }
/*       */         });
/*  1127 */     this.jTextField1.addKeyListener(new KeyAdapter() {
/*       */           public void keyReleased(KeyEvent evt) {
/*  1129 */             Principal.this.jTextField1KeyReleased(evt);
/*       */           }
/*       */         });
/*       */     
/*  1133 */     this.jFormattedTextField1.setBorder(BorderFactory.createTitledBorder("DATA"));
/*       */     try {
/*  1135 */       this.jFormattedTextField1.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##/##/####")));
/*  1136 */     } catch (ParseException ex) {
/*  1137 */       ex.printStackTrace();
/*       */     } 
/*  1139 */     this.jFormattedTextField1.setHorizontalAlignment(0);
/*  1140 */     this.jFormattedTextField1.addKeyListener(new KeyAdapter() {
/*       */           public void keyReleased(KeyEvent evt) {
/*  1142 */             Principal.this.jFormattedTextField1KeyReleased(evt);
/*       */           }
/*       */         });
/*       */     
/*  1146 */     this.jLabel25.setHorizontalAlignment(0);
/*  1147 */     this.jLabel25.setIcon(new ImageIcon(getClass().getResource("/VIEW/fitaConjsulta870x71.png")));
/*       */     
/*  1149 */     this.jLabel26.setFont(new Font("Segoe UI", 1, 24));
/*  1150 */     this.jLabel26.setForeground(new Color(51, 153, 0));
/*  1151 */     this.jLabel26.setHorizontalAlignment(0);
/*  1152 */     this.jLabel26.setText("Consulta geral de locação de veículos elétricos ");
/*       */     
/*  1154 */     GroupLayout jPanel25Layout = new GroupLayout(this.jPanel25);
/*  1155 */     this.jPanel25.setLayout(jPanel25Layout);
/*  1156 */     jPanel25Layout.setHorizontalGroup(jPanel25Layout
/*  1157 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1158 */         .addComponent(this.jScrollPane5, GroupLayout.Alignment.TRAILING)
/*  1159 */         .addGroup(jPanel25Layout.createSequentialGroup()
/*  1160 */           .addGap(81, 81, 81)
/*  1161 */           .addComponent(this.jComboBox1, -2, 260, -2)
/*  1162 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1163 */           .addComponent(this.jTextField1, -2, 278, -2)
/*  1164 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1165 */           .addComponent(this.jFormattedTextField1, -2, 141, -2)
/*  1166 */           .addContainerGap(112, 32767))
/*  1167 */         .addGroup(jPanel25Layout.createSequentialGroup()
/*  1168 */           .addGap(171, 171, 171)
/*  1169 */           .addComponent(this.jLabel26)
/*  1170 */           .addContainerGap(-1, 32767))
/*  1171 */         .addComponent(this.jLabel25, -1, -1, 32767));
/*       */     
/*  1173 */     jPanel25Layout.setVerticalGroup(jPanel25Layout
/*  1174 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1175 */         .addGroup(jPanel25Layout.createSequentialGroup()
/*  1176 */           .addGap(36, 36, 36)
/*  1177 */           .addComponent(this.jLabel26, -2, 55, -2)
/*  1178 */           .addGap(18, 18, 18)
/*  1179 */           .addComponent(this.jLabel25)
/*  1180 */           .addGap(18, 18, 18)
/*  1181 */           .addGroup(jPanel25Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/*  1182 */             .addComponent(this.jComboBox1, -2, 51, -2)
/*  1183 */             .addComponent(this.jTextField1, -2, 51, -2)
/*  1184 */             .addComponent(this.jFormattedTextField1, -2, 51, -2))
/*  1185 */           .addGap(18, 18, 18)
/*  1186 */           .addComponent(this.jScrollPane5, -2, 248, -2)
/*  1187 */           .addGap(79, 79, 79)));
/*       */ 
/*       */     
/*  1190 */     this.jTabbedPane6.addTab("CONSULTAR ALUGUEL DE VEÍCULOS ELÉTRICOS", this.jPanel25);
/*       */     
/*  1192 */     this.jTable2.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4" }));
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1203 */     this.jScrollPane6.setViewportView(this.jTable2);
/*       */     
/*  1205 */     this.jButton42.setText("jButton42");
/*       */     
/*  1207 */     this.jComboBox2.setModel(new DefaultComboBoxModel<>(new String[] { "GREEN FEE 09 BURACOS (TERÇA A SEXTA)", "GREEN FEE 18 BURACOS (TERÇA A SEXTA)", "GREEN FEE 09 BURACOS (SÁBADO/DOMINGO/FERIADO", "GREEN FEE 18 BURACOS (SÁBADO/DOMINGO/FERIADO)" }));
/*  1208 */     this.jComboBox2.setBorder(BorderFactory.createTitledBorder("TIPO DE VEÍCULO"));
/*  1209 */     this.jComboBox2.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1211 */             Principal.this.jComboBox2ActionPerformed(evt);
/*       */           }
/*       */         });
/*  1214 */     this.jComboBox2.addPropertyChangeListener(new PropertyChangeListener() {
/*       */           public void propertyChange(PropertyChangeEvent evt) {
/*  1216 */             Principal.this.jComboBox2PropertyChange(evt);
/*       */           }
/*       */         });
/*       */     
/*  1220 */     this.jTextField2.setBorder(BorderFactory.createTitledBorder("VISITANTE"));
/*  1221 */     this.jTextField2.addKeyListener(new KeyAdapter() {
/*       */           public void keyReleased(KeyEvent evt) {
/*  1223 */             Principal.this.jTextField2KeyReleased(evt);
/*       */           }
/*       */         });
/*       */     
/*  1227 */     this.jFormattedTextField2.setBorder(BorderFactory.createTitledBorder("DATA"));
/*       */     try {
/*  1229 */       this.jFormattedTextField2.setFormatterFactory(new DefaultFormatterFactory(new MaskFormatter("##/##/####")));
/*  1230 */     } catch (ParseException ex) {
/*  1231 */       ex.printStackTrace();
/*       */     } 
/*  1233 */     this.jFormattedTextField2.setHorizontalAlignment(0);
/*  1234 */     this.jFormattedTextField2.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1236 */             Principal.this.jFormattedTextField2ActionPerformed(evt);
/*       */           }
/*       */         });
/*  1239 */     this.jFormattedTextField2.addKeyListener(new KeyAdapter() {
/*       */           public void keyReleased(KeyEvent evt) {
/*  1241 */             Principal.this.jFormattedTextField2KeyReleased(evt);
/*       */           }
/*       */         });
/*       */     
/*  1245 */     GroupLayout jPanel24Layout = new GroupLayout(this.jPanel24);
/*  1246 */     this.jPanel24.setLayout(jPanel24Layout);
/*  1247 */     jPanel24Layout.setHorizontalGroup(jPanel24Layout
/*  1248 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1249 */         .addGroup(GroupLayout.Alignment.TRAILING, jPanel24Layout.createSequentialGroup()
/*  1250 */           .addContainerGap(-1, 32767)
/*  1251 */           .addComponent(this.jButton42)
/*  1252 */           .addContainerGap())
/*  1253 */         .addComponent(this.jScrollPane6)
/*  1254 */         .addGroup(jPanel24Layout.createSequentialGroup()
/*  1255 */           .addGap(6, 6, 6)
/*  1256 */           .addComponent(this.jComboBox2, -2, -1, -2)
/*  1257 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1258 */           .addComponent(this.jTextField2, -2, 278, -2)
/*  1259 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1260 */           .addComponent(this.jFormattedTextField2, -2, 141, -2)
/*  1261 */           .addContainerGap(112, 32767)));
/*       */     
/*  1263 */     jPanel24Layout.setVerticalGroup(jPanel24Layout
/*  1264 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1265 */         .addGroup(jPanel24Layout.createSequentialGroup()
/*  1266 */           .addGap(160, 160, 160)
/*  1267 */           .addGroup(jPanel24Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  1268 */             .addComponent(this.jComboBox2)
/*  1269 */             .addComponent(this.jFormattedTextField2, GroupLayout.Alignment.TRAILING, -1, 51, 32767)
/*  1270 */             .addComponent(this.jTextField2, GroupLayout.Alignment.TRAILING))
/*  1271 */           .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*  1272 */           .addComponent(this.jScrollPane6, -2, 300, -2)
/*  1273 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1274 */           .addComponent(this.jButton42)
/*  1275 */           .addContainerGap(-1, 32767)));
/*       */ 
/*       */     
/*  1278 */     this.jTabbedPane6.addTab("CONULTAR GREEN FEE", this.jPanel24);
/*       */     
/*  1280 */     GroupLayout jPanel14Layout = new GroupLayout(this.jPanel14);
/*  1281 */     this.jPanel14.setLayout(jPanel14Layout);
/*  1282 */     jPanel14Layout.setHorizontalGroup(jPanel14Layout
/*  1283 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1284 */         .addGroup(jPanel14Layout.createSequentialGroup()
/*  1285 */           .addContainerGap()
/*  1286 */           .addComponent(this.jTabbedPane6)
/*  1287 */           .addContainerGap()));
/*       */     
/*  1289 */     jPanel14Layout.setVerticalGroup(jPanel14Layout
/*  1290 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1291 */         .addGroup(GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
/*  1292 */           .addContainerGap()
/*  1293 */           .addComponent(this.jTabbedPane6, -2, 600, -2)
/*  1294 */           .addContainerGap(234, 32767)));
/*       */ 
/*       */     
/*  1297 */     this.jTabbedPane1.addTab("CONSULTAR", this.jPanel14);
/*       */     
/*  1299 */     this.jButton1.setText("ocorrencias");
/*  1300 */     this.jButton1.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1302 */             Principal.this.jButton1ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1306 */     this.jLabel28.setText("FUNÇÃO AM PRODUÇÃO");
/*       */     
/*  1308 */     GroupLayout jPanel2Layout = new GroupLayout(this.jPanel2);
/*  1309 */     this.jPanel2.setLayout(jPanel2Layout);
/*  1310 */     jPanel2Layout.setHorizontalGroup(jPanel2Layout
/*  1311 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1312 */         .addGroup(jPanel2Layout.createSequentialGroup()
/*  1313 */           .addGap(46, 46, 46)
/*  1314 */           .addComponent(this.jButton1)
/*  1315 */           .addGap(158, 158, 158)
/*  1316 */           .addComponent(this.jLabel28, -2, 187, -2)
/*  1317 */           .addContainerGap(429, 32767)));
/*       */     
/*  1319 */     jPanel2Layout.setVerticalGroup(jPanel2Layout
/*  1320 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1321 */         .addGroup(jPanel2Layout.createSequentialGroup()
/*  1322 */           .addGap(205, 205, 205)
/*  1323 */           .addGroup(jPanel2Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1324 */             .addComponent(this.jLabel28, -2, 80, -2)
/*  1325 */             .addComponent(this.jButton1))
/*  1326 */           .addContainerGap(562, 32767)));
/*       */ 
/*       */     
/*  1329 */     this.jTabbedPane1.addTab("OCORRÊNCIAS", this.jPanel2);
/*       */     
/*  1331 */     this.jLabel30.setText("FUNÇÃO AM PRODUÇÃO");
/*       */     
/*  1333 */     GroupLayout jPanel3Layout = new GroupLayout(this.jPanel3);
/*  1334 */     this.jPanel3.setLayout(jPanel3Layout);
/*  1335 */     jPanel3Layout.setHorizontalGroup(jPanel3Layout
/*  1336 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1337 */         .addGroup(jPanel3Layout.createSequentialGroup()
/*  1338 */           .addGap(313, 313, 313)
/*  1339 */           .addComponent(this.jLabel30, -2, 187, -2)
/*  1340 */           .addContainerGap(415, 32767)));
/*       */     
/*  1342 */     jPanel3Layout.setVerticalGroup(jPanel3Layout
/*  1343 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1344 */         .addGroup(jPanel3Layout.createSequentialGroup()
/*  1345 */           .addGap(232, 232, 232)
/*  1346 */           .addComponent(this.jLabel30, -2, 80, -2)
/*  1347 */           .addContainerGap(535, 32767)));
/*       */ 
/*       */     
/*  1350 */     this.jTabbedPane1.addTab("ADMNISTRATIVO", this.jPanel3);
/*       */     
/*  1352 */     this.jLabel31.setText("FUNÇÃO AM PRODUÇÃO");
/*       */     
/*  1354 */     GroupLayout jPanel5Layout = new GroupLayout(this.jPanel5);
/*  1355 */     this.jPanel5.setLayout(jPanel5Layout);
/*  1356 */     jPanel5Layout.setHorizontalGroup(jPanel5Layout
/*  1357 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1358 */         .addGroup(jPanel5Layout.createSequentialGroup()
/*  1359 */           .addGap(313, 313, 313)
/*  1360 */           .addComponent(this.jLabel31, -2, 187, -2)
/*  1361 */           .addContainerGap(415, 32767)));
/*       */     
/*  1363 */     jPanel5Layout.setVerticalGroup(jPanel5Layout
/*  1364 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1365 */         .addGroup(jPanel5Layout.createSequentialGroup()
/*  1366 */           .addGap(339, 339, 339)
/*  1367 */           .addComponent(this.jLabel31, -2, 80, -2)
/*  1368 */           .addContainerGap(428, 32767)));
/*       */ 
/*       */     
/*  1371 */     this.jTabbedPane1.addTab("SOBRE", this.jPanel5);
/*       */     
/*  1373 */     this.jTabbedPane4.setBorder(BorderFactory.createTitledBorder("CONFIGURAÇÕES"));
/*  1374 */     this.jTabbedPane4.setTabLayoutPolicy(1);
/*  1375 */     this.jTabbedPane4.setTabPlacement(4);
/*       */     
/*  1377 */     this.jLabel29.setText("ATUALIZAÇÃO DE VALORES");
/*       */     
/*  1379 */     this.txtGffds9B.setHorizontalAlignment(0);
/*  1380 */     this.txtGffds9B.setBorder(BorderFactory.createTitledBorder(null, "GF 9B FDSF", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1382 */     this.txtGfts18B.setHorizontalAlignment(0);
/*  1383 */     this.txtGfts18B.setBorder(BorderFactory.createTitledBorder(null, "GF 18B TERÇA A SEXTA", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1385 */     this.txtGffds18B.setHorizontalAlignment(0);
/*  1386 */     this.txtGffds18B.setBorder(BorderFactory.createTitledBorder(null, "GF 18B FDSF", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1388 */     this.txtTriciclo18B.setHorizontalAlignment(0);
/*  1389 */     this.txtTriciclo18B.setBorder(BorderFactory.createTitledBorder(null, "TRICICLO 18B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1391 */     this.txtGolfCart2L18B.setHorizontalAlignment(0);
/*  1392 */     this.txtGolfCart2L18B.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART 2L 18B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1394 */     this.txtGolfCart4L9B.setHorizontalAlignment(0);
/*  1395 */     this.txtGolfCart4L9B.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART 4L 9B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1397 */     this.txtGffdsConvidado9B.setHorizontalAlignment(0);
/*  1398 */     this.txtGffdsConvidado9B.setBorder(BorderFactory.createTitledBorder(null, "GF 9B FDSF CONVIDADO", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1400 */     this.txtGfsConvidado18B.setHorizontalAlignment(0);
/*  1401 */     this.txtGfsConvidado18B.setBorder(BorderFactory.createTitledBorder(null, "GF 18B S CONVIDADO", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1403 */     this.txtTriciclo9B.setHorizontalAlignment(0);
/*  1404 */     this.txtTriciclo9B.setBorder(BorderFactory.createTitledBorder(null, "TRICICLO 9B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1406 */     this.txtGfsConvidado9B.setHorizontalAlignment(0);
/*  1407 */     this.txtGfsConvidado9B.setBorder(BorderFactory.createTitledBorder(null, "GF 9B S CONVIDADO", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1409 */     this.txtScooter9B.setHorizontalAlignment(0);
/*  1410 */     this.txtScooter9B.setBorder(BorderFactory.createTitledBorder(null, "SCOOTER 9B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1412 */     this.txtGolfCart2L9B.setHorizontalAlignment(0);
/*  1413 */     this.txtGolfCart2L9B.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART 2L 9B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1415 */     this.txtGffdsConvidado18B.setHorizontalAlignment(0);
/*  1416 */     this.txtGffdsConvidado18B.setBorder(BorderFactory.createTitledBorder(null, "GF 18B FDSF CONVIDADO", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1418 */     this.txtGolfCart4L18B.setHorizontalAlignment(0);
/*  1419 */     this.txtGolfCart4L18B.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART 4L 18B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1421 */     this.txtGfts9B.setHorizontalAlignment(0);
/*  1422 */     this.txtGfts9B.setBorder(BorderFactory.createTitledBorder(null, "GF 9B TERÇA A SEXTA", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1424 */     this.txtScooter18B.setHorizontalAlignment(0);
/*  1425 */     this.txtScooter18B.setBorder(BorderFactory.createTitledBorder(null, "SCOOTER 18B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1427 */     this.cbbRefValor.setEditable(true);
/*  1428 */     this.cbbRefValor.setModel(new DefaultComboBoxModel<>(new String[] { "REF 1", "REF 2", "REF 3", "REF 4" }));
/*       */     
/*  1430 */     this.jButton35.setText("BUSCAR");
/*  1431 */     this.jButton35.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1433 */             Principal.this.jButton35ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1437 */     this.jButton36.setText("SALVAR");
/*  1438 */     this.jButton36.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1440 */             Principal.this.jButton36ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1444 */     this.jButton37.setText("EXCLUIR");
/*  1445 */     this.jButton37.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1447 */             Principal.this.jButton37ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1451 */     this.jButton38.setText("ALTERAR");
/*  1452 */     this.jButton38.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1454 */             Principal.this.jButton38ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1458 */     this.tblGolfCart.setBorder(BorderFactory.createLineBorder(new Color(0, 0, 0)));
/*  1459 */     this.tblGolfCart.setTabLayoutPolicy(1);
/*  1460 */     this.tblGolfCart.setFont(new Font("Segoe UI", 0, 10));
/*  1461 */     this.tblGolfCart.addMouseListener(new MouseAdapter() {
/*       */           public void mouseClicked(MouseEvent evt) {
/*  1463 */             Principal.this.tblGolfCartMouseClicked(evt);
/*       */           }
/*       */         });
/*       */     
/*  1467 */     this.jLayeredPane9.setBorder(BorderFactory.createTitledBorder(null, "VALORES CONFIGURADOS", 2, 0, new Font("Segoe UI", 0, 14), new Color(0, 153, 153)));
/*       */     
/*  1469 */     this.lblGolfcart4L9b.setFont(new Font("Consolas", 0, 14));
/*  1470 */     this.lblGolfcart4L9b.setForeground(new Color(255, 51, 51));
/*  1471 */     this.lblGolfcart4L9b.setHorizontalAlignment(0);
/*  1472 */     this.lblGolfcart4L9b.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART 4L 9B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1474 */     this.lblGolfcart18b.setFont(new Font("Consolas", 0, 14));
/*  1475 */     this.lblGolfcart18b.setForeground(new Color(255, 51, 51));
/*  1476 */     this.lblGolfcart18b.setHorizontalAlignment(0);
/*  1477 */     this.lblGolfcart18b.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART 2L 18B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1479 */     this.lblGolfcart4L18b.setFont(new Font("Consolas", 0, 14));
/*  1480 */     this.lblGolfcart4L18b.setForeground(new Color(255, 51, 51));
/*  1481 */     this.lblGolfcart4L18b.setHorizontalAlignment(0);
/*  1482 */     this.lblGolfcart4L18b.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART 4L 18B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1484 */     this.lblTriciclo9b.setFont(new Font("Consolas", 0, 14));
/*  1485 */     this.lblTriciclo9b.setForeground(new Color(255, 51, 51));
/*  1486 */     this.lblTriciclo9b.setHorizontalAlignment(0);
/*  1487 */     this.lblTriciclo9b.setBorder(BorderFactory.createTitledBorder(null, "TRICICLO 9B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1489 */     this.lblScooter9b.setFont(new Font("Consolas", 0, 14));
/*  1490 */     this.lblScooter9b.setForeground(new Color(255, 51, 51));
/*  1491 */     this.lblScooter9b.setHorizontalAlignment(0);
/*  1492 */     this.lblScooter9b.setBorder(BorderFactory.createTitledBorder(null, "SCOOTER 9B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1494 */     this.lblRefValores.setFont(new Font("Consolas", 0, 14));
/*  1495 */     this.lblRefValores.setHorizontalAlignment(0);
/*  1496 */     this.lblRefValores.setBorder(BorderFactory.createTitledBorder(null, "REFERENCIA", 2, 0));
/*       */     
/*  1498 */     this.lblGf9bfds.setFont(new Font("Consolas", 0, 14));
/*  1499 */     this.lblGf9bfds.setForeground(new Color(255, 51, 51));
/*  1500 */     this.lblGf9bfds.setHorizontalAlignment(0);
/*  1501 */     this.lblGf9bfds.setBorder(BorderFactory.createTitledBorder(null, "GF 9B FDSF", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1503 */     this.lblGf18bs.setFont(new Font("Consolas", 0, 14));
/*  1504 */     this.lblGf18bs.setForeground(new Color(255, 51, 51));
/*  1505 */     this.lblGf18bs.setHorizontalAlignment(0);
/*  1506 */     this.lblGf18bs.setBorder(BorderFactory.createTitledBorder(null, "GF 18B TERÇA A SEXTA", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1508 */     this.lblGf18bfds.setFont(new Font("Consolas", 0, 14));
/*  1509 */     this.lblGf18bfds.setForeground(new Color(255, 51, 51));
/*  1510 */     this.lblGf18bfds.setHorizontalAlignment(0);
/*  1511 */     this.lblGf18bfds.setBorder(BorderFactory.createTitledBorder(null, "GF 18B FDSF", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1513 */     this.lblGf9bs.setFont(new Font("Consolas", 0, 14));
/*  1514 */     this.lblGf9bs.setForeground(new Color(255, 51, 51));
/*  1515 */     this.lblGf9bs.setHorizontalAlignment(0);
/*  1516 */     this.lblGf9bs.setBorder(BorderFactory.createTitledBorder(null, "GF 9B TERÇA A SEXTA", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1518 */     this.lblGf9bsConvidado.setFont(new Font("Consolas", 0, 14));
/*  1519 */     this.lblGf9bsConvidado.setForeground(new Color(255, 51, 51));
/*  1520 */     this.lblGf9bsConvidado.setHorizontalAlignment(0);
/*  1521 */     this.lblGf9bsConvidado.setBorder(BorderFactory.createTitledBorder(null, "GF 9B S CONVIDADO", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1523 */     this.lblScooter18b.setFont(new Font("Consolas", 0, 14));
/*  1524 */     this.lblScooter18b.setForeground(new Color(255, 51, 51));
/*  1525 */     this.lblScooter18b.setHorizontalAlignment(0);
/*  1526 */     this.lblScooter18b.setBorder(BorderFactory.createTitledBorder(null, "SCOOTER 18B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1528 */     this.lblGolfcart9b.setFont(new Font("Consolas", 0, 14));
/*  1529 */     this.lblGolfcart9b.setForeground(new Color(255, 51, 51));
/*  1530 */     this.lblGolfcart9b.setHorizontalAlignment(0);
/*  1531 */     this.lblGolfcart9b.setBorder(BorderFactory.createTitledBorder(null, "GOLF CART 2L 9B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1533 */     this.lblGf9bfdsConvidado.setFont(new Font("Consolas", 0, 14));
/*  1534 */     this.lblGf9bfdsConvidado.setForeground(new Color(255, 51, 51));
/*  1535 */     this.lblGf9bfdsConvidado.setHorizontalAlignment(0);
/*  1536 */     this.lblGf9bfdsConvidado.setBorder(BorderFactory.createTitledBorder(null, "GF 9B FDSF CONVIDADO", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1538 */     this.lblGf18bsConvidado.setFont(new Font("Consolas", 0, 14));
/*  1539 */     this.lblGf18bsConvidado.setForeground(new Color(255, 51, 51));
/*  1540 */     this.lblGf18bsConvidado.setHorizontalAlignment(0);
/*  1541 */     this.lblGf18bsConvidado.setBorder(BorderFactory.createTitledBorder(null, "GF 18B S CONVIDADO", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1543 */     this.lblGf18bfdsConvidado.setFont(new Font("Consolas", 0, 14));
/*  1544 */     this.lblGf18bfdsConvidado.setForeground(new Color(255, 51, 51));
/*  1545 */     this.lblGf18bfdsConvidado.setHorizontalAlignment(0);
/*  1546 */     this.lblGf18bfdsConvidado.setBorder(BorderFactory.createTitledBorder(null, "GF 18B FDSF CONVIDADO", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1548 */     this.lblTriciclo18b.setFont(new Font("Consolas", 0, 14));
/*  1549 */     this.lblTriciclo18b.setForeground(new Color(255, 51, 51));
/*  1550 */     this.lblTriciclo18b.setHorizontalAlignment(0);
/*  1551 */     this.lblTriciclo18b.setBorder(BorderFactory.createTitledBorder(null, "TRICICLO 18B", 0, 0, new Font("Segoe UI", 0, 10)));
/*       */     
/*  1553 */     this.jLayeredPane9.setLayer(this.lblGolfcart4L9b, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1554 */     this.jLayeredPane9.setLayer(this.lblGolfcart18b, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1555 */     this.jLayeredPane9.setLayer(this.lblGolfcart4L18b, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1556 */     this.jLayeredPane9.setLayer(this.lblTriciclo9b, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1557 */     this.jLayeredPane9.setLayer(this.lblScooter9b, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1558 */     this.jLayeredPane9.setLayer(this.lblRefValores, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1559 */     this.jLayeredPane9.setLayer(this.lblGf9bfds, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1560 */     this.jLayeredPane9.setLayer(this.lblGf18bs, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1561 */     this.jLayeredPane9.setLayer(this.lblGf18bfds, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1562 */     this.jLayeredPane9.setLayer(this.lblGf9bs, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1563 */     this.jLayeredPane9.setLayer(this.lblGf9bsConvidado, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1564 */     this.jLayeredPane9.setLayer(this.lblScooter18b, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1565 */     this.jLayeredPane9.setLayer(this.lblGolfcart9b, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1566 */     this.jLayeredPane9.setLayer(this.lblGf9bfdsConvidado, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1567 */     this.jLayeredPane9.setLayer(this.lblGf18bsConvidado, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1568 */     this.jLayeredPane9.setLayer(this.lblGf18bfdsConvidado, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1569 */     this.jLayeredPane9.setLayer(this.lblTriciclo18b, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*  1571 */     GroupLayout jLayeredPane9Layout = new GroupLayout(this.jLayeredPane9);
/*  1572 */     this.jLayeredPane9.setLayout(jLayeredPane9Layout);
/*  1573 */     jLayeredPane9Layout.setHorizontalGroup(jLayeredPane9Layout
/*  1574 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1575 */         .addGroup(jLayeredPane9Layout.createSequentialGroup()
/*  1576 */           .addContainerGap()
/*  1577 */           .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1578 */             .addGroup(jLayeredPane9Layout.createSequentialGroup()
/*  1579 */               .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1580 */                 .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1581 */                   .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.TRAILING, false)
/*  1582 */                     .addComponent(this.lblGf18bs, GroupLayout.Alignment.LEADING, -1, -1, 32767)
/*  1583 */                     .addComponent(this.lblGf18bfds, -2, 127, -2))
/*  1584 */                   .addComponent(this.lblGf9bs, GroupLayout.Alignment.TRAILING, -2, 127, -2))
/*  1585 */                 .addComponent(this.lblGf9bfds, -2, 127, -2))
/*  1586 */               .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*  1587 */               .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  1588 */                 .addComponent(this.lblGf9bfdsConvidado, -1, -1, 32767)
/*  1589 */                 .addComponent(this.lblGf9bsConvidado, -1, -1, 32767)
/*  1590 */                 .addComponent(this.lblGf18bsConvidado, -1, -1, 32767)
/*  1591 */                 .addComponent(this.lblGf18bfdsConvidado, -2, 136, -2))
/*  1592 */               .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*  1593 */               .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  1594 */                 .addComponent(this.lblScooter18b, -1, -1, 32767)
/*  1595 */                 .addComponent(this.lblScooter9b, -1, -1, 32767)
/*  1596 */                 .addComponent(this.lblTriciclo9b, -1, -1, 32767)
/*  1597 */                 .addComponent(this.lblTriciclo18b, -2, 127, -2))
/*  1598 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1599 */               .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  1600 */                 .addComponent(this.lblGolfcart9b, -1, -1, 32767)
/*  1601 */                 .addComponent(this.lblGolfcart18b, -1, -1, 32767)
/*  1602 */                 .addComponent(this.lblGolfcart4L9b, -1, -1, 32767)
/*  1603 */                 .addComponent(this.lblGolfcart4L18b, -2, 130, -2)))
/*  1604 */             .addComponent(this.lblRefValores, -2, 174, -2))
/*  1605 */           .addContainerGap(-1, 32767)));
/*       */     
/*  1607 */     jLayeredPane9Layout.setVerticalGroup(jLayeredPane9Layout
/*  1608 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1609 */         .addGroup(jLayeredPane9Layout.createSequentialGroup()
/*  1610 */           .addContainerGap()
/*  1611 */           .addComponent(this.lblRefValores, -2, 40, -2)
/*  1612 */           .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*  1613 */           .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/*  1614 */             .addGroup(jLayeredPane9Layout.createSequentialGroup()
/*  1615 */               .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/*  1616 */                 .addComponent(this.lblGf9bsConvidado, -2, 40, -2)
/*  1617 */                 .addComponent(this.lblGf9bs, -2, 40, -2)
/*  1618 */                 .addComponent(this.lblScooter9b, -2, 40, -2)
/*  1619 */                 .addComponent(this.lblGolfcart9b, -2, 40, -2))
/*  1620 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1621 */               .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1622 */                 .addComponent(this.lblGf9bfdsConvidado, -2, 40, -2)
/*  1623 */                 .addComponent(this.lblGf9bfds, -2, 40, -2)
/*  1624 */                 .addComponent(this.lblScooter18b, -2, 40, -2)
/*  1625 */                 .addComponent(this.lblGolfcart18b, -2, 40, -2))
/*  1626 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1627 */               .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  1628 */                 .addGroup(jLayeredPane9Layout.createSequentialGroup()
/*  1629 */                   .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1630 */                     .addComponent(this.lblGf18bs, -2, 40, -2)
/*  1631 */                     .addComponent(this.lblGf18bsConvidado, -2, 40, -2)
/*  1632 */                     .addComponent(this.lblTriciclo9b, -2, 40, -2))
/*  1633 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1634 */                   .addGroup(jLayeredPane9Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  1635 */                     .addComponent(this.lblGf18bfds, -1, -1, 32767)
/*  1636 */                     .addComponent(this.lblGf18bfdsConvidado, -2, 40, -2)))
/*  1637 */                 .addGroup(jLayeredPane9Layout.createSequentialGroup()
/*  1638 */                   .addComponent(this.lblGolfcart4L9b, -2, 40, -2)
/*  1639 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*  1640 */                   .addComponent(this.lblGolfcart4L18b, -2, 40, -2))))
/*  1641 */             .addComponent(this.lblTriciclo18b, -2, 40, -2))
/*  1642 */           .addContainerGap(18, 32767)));
/*       */ 
/*       */     
/*  1645 */     this.tblGolfCart.addTab("VALORES CONFIGURADOS", this.jLayeredPane9);
/*       */     
/*  1647 */     this.tblGreenFee.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4" }));
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1658 */     this.tblGreenFee.addMouseListener(new MouseAdapter() {
/*       */           public void mouseClicked(MouseEvent evt) {
/*  1660 */             Principal.this.tblGreenFeeMouseClicked(evt);
/*       */           }
/*       */         });
/*  1663 */     this.tblGreenFee.addComponentListener(new ComponentAdapter() {
/*       */           public void componentShown(ComponentEvent evt) {
/*  1665 */             Principal.this.tblGreenFeeComponentShown(evt);
/*       */           }
/*       */         });
/*  1668 */     this.jScrollPane1.setViewportView(this.tblGreenFee);
/*       */     
/*  1670 */     GroupLayout jPanel19Layout = new GroupLayout(this.jPanel19);
/*  1671 */     this.jPanel19.setLayout(jPanel19Layout);
/*  1672 */     jPanel19Layout.setHorizontalGroup(jPanel19Layout
/*  1673 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1674 */         .addComponent(this.jScrollPane1, -1, 587, 32767));
/*       */     
/*  1676 */     jPanel19Layout.setVerticalGroup(jPanel19Layout
/*  1677 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1678 */         .addGroup(jPanel19Layout.createSequentialGroup()
/*  1679 */           .addComponent(this.jScrollPane1, -1, 280, 32767)
/*  1680 */           .addContainerGap()));
/*       */ 
/*       */     
/*  1683 */     this.tblGolfCart.addTab("GREEN FEE ", this.jPanel19);
/*       */     
/*  1685 */     this.tblConvidado.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4" }));
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1696 */     this.jScrollPane2.setViewportView(this.tblConvidado);
/*       */     
/*  1698 */     GroupLayout jPanel20Layout = new GroupLayout(this.jPanel20);
/*  1699 */     this.jPanel20.setLayout(jPanel20Layout);
/*  1700 */     jPanel20Layout.setHorizontalGroup(jPanel20Layout
/*  1701 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1702 */         .addComponent(this.jScrollPane2, -1, 587, 32767));
/*       */     
/*  1704 */     jPanel20Layout.setVerticalGroup(jPanel20Layout
/*  1705 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1706 */         .addGroup(jPanel20Layout.createSequentialGroup()
/*  1707 */           .addComponent(this.jScrollPane2, -1, 280, 32767)
/*  1708 */           .addContainerGap()));
/*       */ 
/*       */     
/*  1711 */     this.tblGolfCart.addTab("GREEN FEE CONVIDADO", this.jPanel20);
/*       */     
/*  1713 */     this.tblScooter.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4" }));
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1724 */     this.jScrollPane3.setViewportView(this.tblScooter);
/*       */     
/*  1726 */     GroupLayout jPanel21Layout = new GroupLayout(this.jPanel21);
/*  1727 */     this.jPanel21.setLayout(jPanel21Layout);
/*  1728 */     jPanel21Layout.setHorizontalGroup(jPanel21Layout
/*  1729 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1730 */         .addComponent(this.jScrollPane3, -1, 587, 32767));
/*       */     
/*  1732 */     jPanel21Layout.setVerticalGroup(jPanel21Layout
/*  1733 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1734 */         .addGroup(jPanel21Layout.createSequentialGroup()
/*  1735 */           .addComponent(this.jScrollPane3, -2, 250, -2)
/*  1736 */           .addGap(0, 0, 32767)));
/*       */ 
/*       */     
/*  1739 */     this.tblGolfCart.addTab("SCOOTER E TRICICLO", this.jPanel21);
/*       */     
/*  1741 */     this.tblGolfCarts.setModel(new DefaultTableModel(new Object[][] { { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null }, , { null, null, null, null },  }, (Object[])new String[] { "Title 1", "Title 2", "Title 3", "Title 4" }));
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  1752 */     this.jScrollPane4.setViewportView(this.tblGolfCarts);
/*       */     
/*  1754 */     GroupLayout jPanel22Layout = new GroupLayout(this.jPanel22);
/*  1755 */     this.jPanel22.setLayout(jPanel22Layout);
/*  1756 */     jPanel22Layout.setHorizontalGroup(jPanel22Layout
/*  1757 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1758 */         .addComponent(this.jScrollPane4, -1, 587, 32767));
/*       */     
/*  1760 */     jPanel22Layout.setVerticalGroup(jPanel22Layout
/*  1761 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1762 */         .addGroup(jPanel22Layout.createSequentialGroup()
/*  1763 */           .addComponent(this.jScrollPane4, -1, 280, 32767)
/*  1764 */           .addContainerGap()));
/*       */ 
/*       */     
/*  1767 */     this.tblGolfCart.addTab("GOLF CART", this.jPanel22);
/*       */     
/*  1769 */     GroupLayout jPanel18Layout = new GroupLayout(this.jPanel18);
/*  1770 */     this.jPanel18.setLayout(jPanel18Layout);
/*  1771 */     jPanel18Layout.setHorizontalGroup(jPanel18Layout
/*  1772 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1773 */         .addGroup(jPanel18Layout.createSequentialGroup()
/*  1774 */           .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1775 */             .addGroup(jPanel18Layout.createSequentialGroup()
/*  1776 */               .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1777 */                 .addGroup(jPanel18Layout.createSequentialGroup()
/*  1778 */                   .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  1779 */                     .addComponent(this.txtGfts18B)
/*  1780 */                     .addComponent(this.txtGffds9B, -1, 127, 32767)
/*  1781 */                     .addComponent(this.txtGffds18B))
/*  1782 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1783 */                   .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  1784 */                     .addComponent(this.txtGffdsConvidado18B, -1, 139, 32767)
/*  1785 */                     .addComponent(this.txtGfsConvidado9B)
/*  1786 */                     .addComponent(this.txtGffdsConvidado9B)
/*  1787 */                     .addComponent(this.txtGfsConvidado18B)))
/*  1788 */                 .addComponent(this.txtGfts9B, -2, 127, -2))
/*  1789 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1790 */               .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  1791 */                 .addComponent(this.txtTriciclo9B, -1, 138, 32767)
/*  1792 */                 .addComponent(this.txtScooter18B)
/*  1793 */                 .addComponent(this.txtScooter9B)
/*  1794 */                 .addComponent(this.txtTriciclo18B))
/*  1795 */               .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1796 */                 .addGroup(jPanel18Layout.createSequentialGroup()
/*  1797 */                   .addGap(8, 8, 8)
/*  1798 */                   .addComponent(this.txtGolfCart2L9B))
/*  1799 */                 .addGroup(jPanel18Layout.createSequentialGroup()
/*  1800 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1801 */                   .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1802 */                     .addComponent(this.txtGolfCart2L18B)
/*  1803 */                     .addComponent(this.txtGolfCart4L9B)))
/*  1804 */                 .addGroup(GroupLayout.Alignment.TRAILING, jPanel18Layout.createSequentialGroup()
/*  1805 */                   .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1806 */                   .addComponent(this.txtGolfCart4L18B))))
/*  1807 */             .addGroup(jPanel18Layout.createSequentialGroup()
/*  1808 */               .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1809 */                 .addGroup(jPanel18Layout.createSequentialGroup()
/*  1810 */                   .addComponent(this.jLabel29)
/*  1811 */                   .addGap(31, 31, 31)
/*  1812 */                   .addComponent(this.cbbRefValor, -2, 140, -2))
/*  1813 */                 .addGroup(jPanel18Layout.createSequentialGroup()
/*  1814 */                   .addGap(101, 101, 101)
/*  1815 */                   .addComponent(this.jButton36)
/*  1816 */                   .addGap(18, 18, 18)
/*  1817 */                   .addComponent(this.jButton35)
/*  1818 */                   .addGap(18, 18, 18)
/*  1819 */                   .addComponent(this.jButton38)
/*  1820 */                   .addGap(18, 18, 18)
/*  1821 */                   .addComponent(this.jButton37)))
/*  1822 */               .addGap(0, 0, 32767)))
/*  1823 */           .addContainerGap())
/*  1824 */         .addComponent(this.tblGolfCart, -2, 0, 32767));
/*       */     
/*  1826 */     jPanel18Layout.setVerticalGroup(jPanel18Layout
/*  1827 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1828 */         .addGroup(jPanel18Layout.createSequentialGroup()
/*  1829 */           .addContainerGap()
/*  1830 */           .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/*  1831 */             .addComponent(this.jLabel29)
/*  1832 */             .addComponent(this.cbbRefValor, -2, -1, -2))
/*  1833 */           .addGap(42, 42, 42)
/*  1834 */           .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/*  1835 */             .addComponent(this.txtGfts9B, -2, -1, -2)
/*  1836 */             .addComponent(this.txtGfsConvidado9B, -2, -1, -2)
/*  1837 */             .addComponent(this.txtScooter9B, -2, -1, -2)
/*  1838 */             .addComponent(this.txtGolfCart2L9B, -2, -1, -2))
/*  1839 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1840 */           .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/*  1841 */             .addGroup(GroupLayout.Alignment.LEADING, jPanel18Layout.createSequentialGroup()
/*  1842 */               .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/*  1843 */                 .addComponent(this.txtGffds9B, -2, -1, -2)
/*  1844 */                 .addComponent(this.txtGffdsConvidado9B, -2, -1, -2))
/*  1845 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1846 */               .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/*  1847 */                 .addComponent(this.txtGfts18B, -2, -1, -2)
/*  1848 */                 .addComponent(this.txtGfsConvidado18B, -2, -1, -2))
/*  1849 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1850 */               .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/*  1851 */                 .addComponent(this.txtGffds18B, -2, -1, -2)
/*  1852 */                 .addComponent(this.txtGffdsConvidado18B, -2, -1, -2)
/*  1853 */                 .addComponent(this.txtTriciclo18B, -2, -1, -2)
/*  1854 */                 .addComponent(this.txtGolfCart4L18B, -2, -1, -2)))
/*  1855 */             .addGroup(GroupLayout.Alignment.LEADING, jPanel18Layout.createSequentialGroup()
/*  1856 */               .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/*  1857 */                 .addComponent(this.txtScooter18B, -2, -1, -2)
/*  1858 */                 .addComponent(this.txtGolfCart2L18B, -2, -1, -2))
/*  1859 */               .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1860 */               .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/*  1861 */                 .addComponent(this.txtTriciclo9B, -2, -1, -2)
/*  1862 */                 .addComponent(this.txtGolfCart4L9B, -2, -1, -2))))
/*  1863 */           .addGap(21, 21, 21)
/*  1864 */           .addGroup(jPanel18Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/*  1865 */             .addComponent(this.jButton37)
/*  1866 */             .addComponent(this.jButton38)
/*  1867 */             .addComponent(this.jButton35)
/*  1868 */             .addComponent(this.jButton36))
/*  1869 */           .addGap(50, 50, 50)
/*  1870 */           .addComponent(this.tblGolfCart, -2, 320, -2)
/*  1871 */           .addContainerGap(-1, 32767)));
/*       */ 
/*       */     
/*  1874 */     this.jTabbedPane4.addTab("CONFIGURAÇÃO DE VALORES PADRÃO", this.jPanel18);
/*       */     
/*  1876 */     this.jLabel23.setText("DEFINIR CAMINHOS");
/*       */     
/*  1878 */     this.txtCamImgDoc.setHorizontalAlignment(0);
/*  1879 */     this.txtCamImgDoc.setBorder(BorderFactory.createTitledBorder(null, "CAMINHO DE IMAGENS", 2, 0));
/*       */     
/*  1881 */     this.txtCamReciboScooterTriciclo.setHorizontalAlignment(0);
/*  1882 */     this.txtCamReciboScooterTriciclo.setBorder(BorderFactory.createTitledBorder(null, "CAMINHO RECIBOS TRICICLOS E SCOOTERS", 2, 0));
/*       */     
/*  1884 */     this.txtCamDocGolfCart.setHorizontalAlignment(0);
/*  1885 */     this.txtCamDocGolfCart.setBorder(BorderFactory.createTitledBorder(null, "CAMINHO RECIBOS GOLF CART", 2, 0));
/*       */     
/*  1887 */     this.txtGreenFeeDoc.setHorizontalAlignment(0);
/*  1888 */     this.txtGreenFeeDoc.setBorder(BorderFactory.createTitledBorder(null, "CAMINHO RECIBOS GREEN FEE", 2, 0));
/*       */     
/*  1890 */     this.txtOcorrencias.setHorizontalAlignment(0);
/*  1891 */     this.txtOcorrencias.setBorder(BorderFactory.createTitledBorder(null, "CAMINHO OCORRÊNCIAS", 2, 0));
/*       */     
/*  1893 */     this.jButton3.setText("EXCLUIR");
/*  1894 */     this.jButton3.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1896 */             Principal.this.jButton3ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1900 */     this.jButton4.setText("ALTERAR");
/*  1901 */     this.jButton4.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1903 */             Principal.this.jButton4ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1907 */     this.jButton33.setText("BUSCAR");
/*  1908 */     this.jButton33.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1910 */             Principal.this.jButton33ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1914 */     this.jButton34.setText("SALVAR");
/*  1915 */     this.jButton34.addActionListener(new ActionListener() {
/*       */           public void actionPerformed(ActionEvent evt) {
/*  1917 */             Principal.this.jButton34ActionPerformed(evt);
/*       */           }
/*       */         });
/*       */     
/*  1921 */     this.cbbRefConfig.setEditable(true);
/*  1922 */     this.cbbRefConfig.setModel(new DefaultComboBoxModel<>(new String[] { "CONFIG 1", "CONFIG 2", "CONFIG 3", "CONFIG 4" }));
/*       */     
/*  1924 */     this.jLayeredPane10.setBorder(BorderFactory.createTitledBorder(null, "CONFIGURAÇÕES ATUAIS", 2, 0, new Font("Segoe UI", 0, 14), new Color(0, 153, 51)));
/*       */     
/*  1926 */     this.lblCamImg.setFont(new Font("Segoe UI", 0, 14));
/*  1927 */     this.lblCamImg.setForeground(new Color(204, 0, 0));
/*  1928 */     this.lblCamImg.setHorizontalAlignment(0);
/*  1929 */     this.lblCamImg.setBorder(BorderFactory.createTitledBorder(null, "IMAGENS", 2, 0));
/*       */     
/*  1931 */     this.lblReciboTriciclos.setFont(new Font("Segoe UI", 0, 14));
/*  1932 */     this.lblReciboTriciclos.setForeground(new Color(204, 0, 0));
/*  1933 */     this.lblReciboTriciclos.setHorizontalAlignment(0);
/*  1934 */     this.lblReciboTriciclos.setBorder(BorderFactory.createTitledBorder(null, "TRICICCLOS E SCOOTER'S", 2, 0));
/*       */     
/*  1936 */     this.lblGolfCarts.setFont(new Font("Segoe UI", 0, 14));
/*  1937 */     this.lblGolfCarts.setForeground(new Color(204, 0, 0));
/*  1938 */     this.lblGolfCarts.setHorizontalAlignment(0);
/*  1939 */     this.lblGolfCarts.setBorder(BorderFactory.createTitledBorder(null, "GOLF CARTS", 2, 0));
/*       */     
/*  1941 */     this.lblGreenFee.setFont(new Font("Segoe UI", 0, 14));
/*  1942 */     this.lblGreenFee.setForeground(new Color(204, 0, 0));
/*  1943 */     this.lblGreenFee.setHorizontalAlignment(0);
/*  1944 */     this.lblGreenFee.setBorder(BorderFactory.createTitledBorder(null, "GREEN FEE", 2, 0));
/*       */     
/*  1946 */     this.lblOcocrrencias.setFont(new Font("Segoe UI", 0, 14));
/*  1947 */     this.lblOcocrrencias.setForeground(new Color(204, 0, 0));
/*  1948 */     this.lblOcocrrencias.setHorizontalAlignment(0);
/*  1949 */     this.lblOcocrrencias.setBorder(BorderFactory.createTitledBorder(null, "OCORRÊNCIAS", 2, 0));
/*       */     
/*  1951 */     this.jLayeredPane10.setLayer(this.lblCamImg, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1952 */     this.jLayeredPane10.setLayer(this.lblReciboTriciclos, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1953 */     this.jLayeredPane10.setLayer(this.lblGolfCarts, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1954 */     this.jLayeredPane10.setLayer(this.lblGreenFee, JLayeredPane.DEFAULT_LAYER.intValue());
/*  1955 */     this.jLayeredPane10.setLayer(this.lblOcocrrencias, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*  1957 */     GroupLayout jLayeredPane10Layout = new GroupLayout(this.jLayeredPane10);
/*  1958 */     this.jLayeredPane10.setLayout(jLayeredPane10Layout);
/*  1959 */     jLayeredPane10Layout.setHorizontalGroup(jLayeredPane10Layout
/*  1960 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1961 */         .addComponent(this.lblCamImg, -1, -1, 32767)
/*  1962 */         .addComponent(this.lblReciboTriciclos, -1, -1, 32767)
/*  1963 */         .addComponent(this.lblGolfCarts, -1, -1, 32767)
/*  1964 */         .addComponent(this.lblGreenFee, -1, -1, 32767)
/*  1965 */         .addComponent(this.lblOcocrrencias, -1, -1, 32767));
/*       */     
/*  1967 */     jLayeredPane10Layout.setVerticalGroup(jLayeredPane10Layout
/*  1968 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1969 */         .addGroup(jLayeredPane10Layout.createSequentialGroup()
/*  1970 */           .addGap(25, 25, 25)
/*  1971 */           .addComponent(this.lblCamImg, -2, 40, -2)
/*  1972 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1973 */           .addComponent(this.lblReciboTriciclos, -2, 40, -2)
/*  1974 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1975 */           .addComponent(this.lblGolfCarts, -2, 40, -2)
/*  1976 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1977 */           .addComponent(this.lblGreenFee, -2, 39, -2)
/*  1978 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  1979 */           .addComponent(this.lblOcocrrencias, -2, 40, -2)
/*  1980 */           .addContainerGap(70, 32767)));
/*       */ 
/*       */     
/*  1983 */     GroupLayout jPanel17Layout = new GroupLayout(this.jPanel17);
/*  1984 */     this.jPanel17.setLayout(jPanel17Layout);
/*  1985 */     jPanel17Layout.setHorizontalGroup(jPanel17Layout
/*  1986 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1987 */         .addGroup(jPanel17Layout.createSequentialGroup()
/*  1988 */           .addContainerGap()
/*  1989 */           .addGroup(jPanel17Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  1990 */             .addComponent(this.txtCamImgDoc)
/*  1991 */             .addComponent(this.txtCamReciboScooterTriciclo)
/*  1992 */             .addComponent(this.txtCamDocGolfCart)
/*  1993 */             .addComponent(this.txtGreenFeeDoc)
/*  1994 */             .addComponent(this.txtOcorrencias)
/*  1995 */             .addGroup(GroupLayout.Alignment.TRAILING, jPanel17Layout.createSequentialGroup()
/*  1996 */               .addGap(0, 107, 32767)
/*  1997 */               .addComponent(this.jButton34)
/*  1998 */               .addGap(18, 18, 18)
/*  1999 */               .addComponent(this.jButton33)
/*  2000 */               .addGap(18, 18, 18)
/*  2001 */               .addComponent(this.jButton4)
/*  2002 */               .addGap(18, 18, 18)
/*  2003 */               .addComponent(this.jButton3)
/*  2004 */               .addGap(91, 91, 91))
/*  2005 */             .addGroup(jPanel17Layout.createSequentialGroup()
/*  2006 */               .addGroup(jPanel17Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
/*  2007 */                 .addComponent(this.jLabel23)
/*  2008 */                 .addComponent(this.cbbRefConfig, -2, 140, -2))
/*  2009 */               .addGap(0, 0, 32767))
/*  2010 */             .addComponent(this.jLayeredPane10))
/*  2011 */           .addContainerGap()));
/*       */     
/*  2013 */     jPanel17Layout.setVerticalGroup(jPanel17Layout
/*  2014 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  2015 */         .addGroup(jPanel17Layout.createSequentialGroup()
/*  2016 */           .addContainerGap()
/*  2017 */           .addComponent(this.jLabel23)
/*  2018 */           .addGap(18, 18, 18)
/*  2019 */           .addComponent(this.cbbRefConfig, -2, -1, -2)
/*  2020 */           .addGap(20, 20, 20)
/*  2021 */           .addComponent(this.txtCamImgDoc, -2, -1, -2)
/*  2022 */           .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*  2023 */           .addComponent(this.txtCamReciboScooterTriciclo, -2, -1, -2)
/*  2024 */           .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*  2025 */           .addComponent(this.txtCamDocGolfCart, -2, -1, -2)
/*  2026 */           .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*  2027 */           .addComponent(this.txtGreenFeeDoc, -2, -1, -2)
/*  2028 */           .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*  2029 */           .addComponent(this.txtOcorrencias, -2, -1, -2)
/*  2030 */           .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*  2031 */           .addGroup(jPanel17Layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
/*  2032 */             .addComponent(this.jButton3)
/*  2033 */             .addComponent(this.jButton4)
/*  2034 */             .addComponent(this.jButton33)
/*  2035 */             .addComponent(this.jButton34))
/*  2036 */           .addGap(18, 18, 18)
/*  2037 */           .addComponent(this.jLayeredPane10, -2, -1, -2)
/*  2038 */           .addContainerGap(22, 32767)));
/*       */ 
/*       */     
/*  2041 */     this.jTabbedPane4.addTab("CONFIGURAÇÃO - CAMINHO DE PASTAS E RECIBOS", this.jPanel17);
/*       */     
/*  2043 */     GroupLayout jPanel16Layout = new GroupLayout(this.jPanel16);
/*  2044 */     this.jPanel16.setLayout(jPanel16Layout);
/*  2045 */     jPanel16Layout.setHorizontalGroup(jPanel16Layout
/*  2046 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  2047 */         .addGroup(jPanel16Layout.createSequentialGroup()
/*  2048 */           .addContainerGap()
/*  2049 */           .addComponent(this.jTabbedPane4)));
/*       */     
/*  2051 */     jPanel16Layout.setVerticalGroup(jPanel16Layout
/*  2052 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  2053 */         .addGroup(jPanel16Layout.createSequentialGroup()
/*  2054 */           .addContainerGap()
/*  2055 */           .addComponent(this.jTabbedPane4, -2, 800, -2)
/*  2056 */           .addContainerGap(-1, 32767)));
/*       */ 
/*       */     
/*  2059 */     this.jTabbedPane1.addTab("CONFIGURAÇÕES", this.jPanel16);
/*       */     
/*  2061 */     this.JdpPrincipal.setLayer(this.jLabel1, JLayeredPane.DEFAULT_LAYER.intValue());
/*  2062 */     this.JdpPrincipal.setLayer(this.jTabbedPane1, JLayeredPane.DEFAULT_LAYER.intValue());
/*       */     
/*  2064 */     GroupLayout JdpPrincipalLayout = new GroupLayout(this.JdpPrincipal);
/*  2065 */     this.JdpPrincipal.setLayout(JdpPrincipalLayout);
/*  2066 */     JdpPrincipalLayout.setHorizontalGroup(JdpPrincipalLayout
/*  2067 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  2068 */         .addGroup(JdpPrincipalLayout.createSequentialGroup()
/*  2069 */           .addGap(5, 5, 5)
/*  2070 */           .addComponent(this.jTabbedPane1, -2, 1127, -2)
/*  2071 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  2072 */           .addComponent(this.jLabel1, -1, 20, 32767)
/*  2073 */           .addContainerGap()));
/*       */     
/*  2075 */     JdpPrincipalLayout.setVerticalGroup(JdpPrincipalLayout
/*  2076 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  2077 */         .addGroup(JdpPrincipalLayout.createSequentialGroup()
/*  2078 */           .addContainerGap()
/*  2079 */           .addComponent(this.jLabel1, -1, -1, 32767))
/*  2080 */         .addGroup(JdpPrincipalLayout.createSequentialGroup()
/*  2081 */           .addComponent(this.jTabbedPane1, -2, 852, 32767)
/*  2082 */           .addGap(22, 22, 22)));
/*       */ 
/*       */     
/*  2085 */     this.jLabel21.setFont(new Font("Consolas", 1, 14));
/*  2086 */     this.jLabel21.setForeground(new Color(255, 0, 0));
/*  2087 */     this.jLabel21.setHorizontalAlignment(0);
/*  2088 */     this.jLabel21.setBorder(BorderFactory.createBevelBorder(0, null, Color.darkGray, null, null));
/*  2089 */     this.jLabel21.addPropertyChangeListener(new PropertyChangeListener() {
/*       */           public void propertyChange(PropertyChangeEvent evt) {
/*  2091 */             Principal.this.jLabel21PropertyChange(evt);
/*       */           }
/*       */         });
/*       */     
/*  2095 */     this.jLabel22.setFont(new Font("Consolas", 1, 14));
/*  2096 */     this.jLabel22.setForeground(new Color(255, 0, 0));
/*  2097 */     this.jLabel22.setHorizontalAlignment(0);
/*  2098 */     this.jLabel22.setBorder(BorderFactory.createBevelBorder(0, null, Color.darkGray, null, null));
/*  2099 */     this.jLabel22.addMouseMotionListener(new MouseMotionAdapter() {
/*       */           public void mouseMoved(MouseEvent evt) {
/*  2101 */             Principal.this.jLabel22MouseMoved(evt);
/*       */           }
/*       */         });
/*  2104 */     this.jLabel22.addComponentListener(new ComponentAdapter() {
/*       */           public void componentShown(ComponentEvent evt) {
/*  2106 */             Principal.this.jLabel22ComponentShown(evt);
/*       */           }
/*       */         });
/*  2109 */     this.jLabel22.addPropertyChangeListener(new PropertyChangeListener() {
/*       */           public void propertyChange(PropertyChangeEvent evt) {
/*  2111 */             Principal.this.jLabel22PropertyChange(evt);
/*       */           }
/*       */         });
/*       */     
/*  2115 */     this.jLabel24.setForeground(new Color(255, 255, 255));
/*  2116 */     setJMenuBar(this.jMenuBar1);
/*       */     
/*  2118 */     GroupLayout layout = new GroupLayout(getContentPane());
/*  2119 */     getContentPane().setLayout(layout);
/*  2120 */     layout.setHorizontalGroup(layout
/*  2121 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  2122 */         .addGroup(layout.createSequentialGroup()
/*  2123 */           .addComponent(this.JdpPrincipal, -2, -1, -2)
/*  2124 */           .addGap(0, 0, 32767))
/*  2125 */         .addGroup(layout.createSequentialGroup()
/*  2126 */           .addContainerGap()
/*  2127 */           .addComponent(this.jLabel24, -2, 20, -2)
/*  2128 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, 32767)
/*  2129 */           .addComponent(this.jLabel21, -2, 112, -2)
/*  2130 */           .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
/*  2131 */           .addComponent(this.jLabel22, -2, 103, -2)
/*  2132 */           .addContainerGap()));
/*       */     
/*  2134 */     layout.setVerticalGroup(layout
/*  2135 */         .createParallelGroup(GroupLayout.Alignment.LEADING)
/*  2136 */         .addGroup(layout.createSequentialGroup()
/*  2137 */           .addContainerGap()
/*  2138 */           .addComponent(this.JdpPrincipal, -2, -1, -2)
/*  2139 */           .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
/*  2140 */           .addGroup(layout.createParallelGroup(GroupLayout.Alignment.TRAILING)
/*  2141 */             .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING, false)
/*  2142 */               .addComponent(this.jLabel22, -1, 26, 32767)
/*  2143 */               .addComponent(this.jLabel21, -1, -1, 32767))
/*  2144 */             .addComponent(this.jLabel24, -2, 12, -2))
/*  2145 */           .addContainerGap(-1, 32767)));
/*       */ 
/*       */     
/*  2148 */     pack();
/*  2149 */     setLocationRelativeTo((Component)null);
/*       */   }
/*       */   
/*       */   private void jButton1ActionPerformed(ActionEvent evt) {
/*  2153 */     TelaOcorrencia carregar = new TelaOcorrencia();
/*  2154 */     this.JdpPrincipal.add(carregar);
/*  2155 */     carregar.setVisible(true);
/*       */   }
/*       */ 
/*       */   
/*       */   private void jButton5ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2161 */       GreenFee18BV1();
/*  2162 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2163 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton28ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2169 */       GreenFeeSocio18Bs();
/*  2170 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2171 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton32ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2177 */       validacao2();
/*  2178 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2179 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void jButton6ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2186 */       GreenFee9BV1();
/*  2187 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2188 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void jButton9ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2195 */       GreenFee9BvFds();
/*  2196 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2197 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton8ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2203 */       GreenFee18BvFds();
/*  2204 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2205 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton29ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2211 */       validacao1();
/*  2212 */     } catch (SQLException|DocumentException|IOException ex) {
/*  2213 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton25ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2219 */       GreenFeeSocio9Bs();
/*  2220 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2221 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton27ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2227 */       GreenFeeSocio9BFds();
/*  2228 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2229 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton26ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2235 */       GreenFeeSocio18BFds();
/*  2236 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2237 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton30ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2243 */       validacao4();
/*  2244 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2245 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton31ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2251 */       validacao3();
/*  2252 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2253 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton18ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2259 */       cartDoisLugares9B();
/*  2260 */     } catch (DocumentException|SQLException|IOException ex) {
/*  2261 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void JdpPrincipalComponentShown(ComponentEvent evt) {}
/*       */ 
/*       */ 
/*       */   
/*       */   private void JdpPrincipalPropertyChange(PropertyChangeEvent evt) {}
/*       */ 
/*       */ 
/*       */   
/*       */   private void jLabel21PropertyChange(PropertyChangeEvent evt) {}
/*       */ 
/*       */ 
/*       */   
/*       */   private void jLabel22PropertyChange(PropertyChangeEvent evt) {}
/*       */ 
/*       */ 
/*       */   
/*       */   private void formComponentShown(ComponentEvent evt) {}
/*       */ 
/*       */ 
/*       */   
/*       */   private void jLabel22ComponentShown(ComponentEvent evt) {}
/*       */ 
/*       */   
/*       */   private void formWindowOpened(WindowEvent evt) {
/*  2291 */     carregaConfigurações();
/*  2292 */     carregaValores();
/*       */     
/*  2294 */     Date dhata = new Date();
/*  2295 */     SimpleDateFormat formatar = new SimpleDateFormat("dd/MM/yyyy");
/*  2296 */     String dataFormatada = formatar.format(dhata);
/*  2297 */     this.jLabel21.setText(dataFormatada);
/*       */     
/*  2299 */     Date hora = new Date();
/*  2300 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  2301 */     String horaFormatada = formata.format(hora);
/*  2302 */     this.jLabel22.setText(horaFormatada);
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void jLabel22MouseMoved(MouseEvent evt) {}
/*       */ 
/*       */   
/*       */   private void jButton34ActionPerformed(ActionEvent evt) {
/*  2311 */     salvarConfiguracoes();
/*       */   }
/*       */   
/*       */   private void jButton33ActionPerformed(ActionEvent evt) {
/*  2315 */     buscarConfiguracoes();
/*       */   }
/*       */   
/*       */   private void jButton4ActionPerformed(ActionEvent evt) {
/*  2319 */     atualizarConfiguracoes();
/*       */   }
/*       */   
/*       */   private void jButton3ActionPerformed(ActionEvent evt) {
/*  2323 */     excluirConfiguracoes();
/*       */   }
/*       */ 
/*       */   
/*       */   private void jTabbedPane1ComponentShown(ComponentEvent evt) {}
/*       */ 
/*       */   
/*       */   private void JdpPrincipalMouseMoved(MouseEvent evt) {
/*  2331 */     Date hora = new Date();
/*  2332 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  2333 */     String horaFormatada = formata.format(hora);
/*  2334 */     this.jLabel22.setText(horaFormatada);
/*       */   }
/*       */   
/*       */   private void jButton36ActionPerformed(ActionEvent evt) {
/*  2338 */     salvarValores();
/*       */   }
/*       */   
/*       */   private void jButton35ActionPerformed(ActionEvent evt) {
/*  2342 */     buscarValores();
/*       */   }
/*       */   
/*       */   private void jButton38ActionPerformed(ActionEvent evt) {
/*  2346 */     atualizarValores();
/*       */   }
/*       */   
/*       */   private void jButton37ActionPerformed(ActionEvent evt) {
/*  2350 */     excluirValores();
/*       */   }
/*       */ 
/*       */   
/*       */   private void tblGreenFeeComponentShown(ComponentEvent evt) {}
/*       */ 
/*       */   
/*       */   private void tblGolfCartMouseClicked(MouseEvent evt) {
/*  2358 */     tabelaGreenFee1();
/*  2359 */     tabelaGreenFeeConvidados();
/*  2360 */     tabelaScooterTricicclo();
/*  2361 */     tabelaGolfCarts();
/*       */   }
/*       */ 
/*       */   
/*       */   private void tblGreenFeeMouseClicked(MouseEvent evt) {}
/*       */ 
/*       */   
/*       */   private void jButton20ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2370 */       cartDoisLugares18B();
/*  2371 */     } catch (SQLException|DocumentException|IOException ex) {
/*  2372 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton17ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2379 */         cartQuatroLugares9B();
/*  2380 */       } catch (DocumentException|IOException ex) {
/*  2381 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2383 */     } catch (SQLException ex) {
/*  2384 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton19ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2391 */         cartQuatroLugares18B();
/*  2392 */       } catch (DocumentException ex) {
/*  2393 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*       */       } 
/*  2395 */     } catch (SQLException|IOException ex) {
/*  2396 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton7ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2403 */         scooter9B();
/*  2404 */       } catch (DocumentException|IOException ex) {
/*  2405 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2407 */     } catch (SQLException ex) {
/*  2408 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton10ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2415 */         scooter18B();
/*  2416 */       } catch (DocumentException|IOException ex) {
/*  2417 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2419 */     } catch (SQLException ex) {
/*  2420 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton11ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2427 */         triciclo9B();
/*  2428 */       } catch (DocumentException|IOException ex) {
/*  2429 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2431 */     } catch (SQLException ex) {
/*  2432 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton12ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2439 */         triciclo18B();
/*  2440 */       } catch (IOException|DocumentException ex) {
/*  2441 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2443 */     } catch (SQLException ex) {
/*  2444 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton23ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2451 */         cartSocio2L9B();
/*  2452 */       } catch (DocumentException|IOException ex) {
/*  2453 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2455 */     } catch (SQLException ex) {
/*  2456 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton24ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2463 */         cartSocio2L18B();
/*  2464 */       } catch (IOException|DocumentException ex) {
/*  2465 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2467 */     } catch (SQLException ex) {
/*  2468 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton21ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2475 */         cartSocio4L9B();
/*  2476 */       } catch (IOException|DocumentException ex) {
/*  2477 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2479 */     } catch (SQLException ex) {
/*  2480 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton22ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2487 */         cartSocio4L18B();
/*  2488 */       } catch (IOException|DocumentException ex) {
/*  2489 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2491 */     } catch (SQLException ex) {
/*  2492 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton13ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2499 */         scooterSocio9B();
/*  2500 */       } catch (IOException|DocumentException ex) {
/*  2501 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2503 */     } catch (SQLException ex) {
/*  2504 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton14ActionPerformed(ActionEvent evt) {
/*       */     try {
/*       */       try {
/*  2511 */         scooterSocio18B();
/*  2512 */       } catch (IOException|DocumentException ex) {
/*  2513 */         Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */       } 
/*  2515 */     } catch (SQLException ex) {
/*  2516 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton15ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2522 */       tricicloSocio9B();
/*  2523 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2524 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */   
/*       */   private void jButton16ActionPerformed(ActionEvent evt) {
/*       */     try {
/*  2530 */       tricicloSocio18B();
/*  2531 */     } catch (SQLException|IOException|DocumentException ex) {
/*  2532 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void jLabel17MouseClicked(MouseEvent evt) {}
/*       */ 
/*       */   
/*       */   private void jButton39ActionPerformed(ActionEvent evt) {
/*       */     TelaConsultaConviteGreenFee tela;
/*  2542 */     this.form.abrirFormulario(tela = new TelaConsultaConviteGreenFee(), this.JdpPrincipal);
/*       */   }
/*       */   
/*       */   private void jComboBox1ActionPerformed(ActionEvent evt) {
/*  2546 */     consultaPortipodeveiculo();
/*       */   }
/*       */ 
/*       */   
/*       */   private void jTextField1ActionPerformed(ActionEvent evt) {}
/*       */ 
/*       */   
/*       */   private void jTextField1KeyReleased(KeyEvent evt) {
/*  2554 */     consultaPornomeLocador();
/*       */   }
/*       */   
/*       */   private void jFormattedTextField1KeyReleased(KeyEvent evt) {
/*  2558 */     consultaPorDataLocacao();
/*       */   }
/*       */ 
/*       */   
/*       */   private void jComboBox2PropertyChange(PropertyChangeEvent evt) {}
/*       */ 
/*       */   
/*       */   private void jTextField2KeyReleased(KeyEvent evt) {
/*  2566 */     consultaporNomeVisitante();
/*       */   }
/*       */ 
/*       */   
/*       */   private void jFormattedTextField2KeyReleased(KeyEvent evt) {}
/*       */ 
/*       */   
/*       */   private void jComboBox2ActionPerformed(ActionEvent evt) {
/*  2574 */     consultaPorgreenFee();
/*       */   }
/*       */   
/*       */   private void jFormattedTextField2ActionPerformed(ActionEvent evt) {
/*  2578 */     greenFeeConsultaPorData();
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   public static void main(String[] args) {
/*       */     try {
/*  2591 */       for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
/*  2592 */         if ("Nimbus".equals(info.getName())) {
/*  2593 */           UIManager.setLookAndFeel(info.getClassName());
/*       */           break;
/*       */         } 
/*       */       } 
/*  2597 */     } catch (ClassNotFoundException ex) {
/*  2598 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*  2599 */     } catch (InstantiationException ex) {
/*  2600 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*  2601 */     } catch (IllegalAccessException ex) {
/*  2602 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*  2603 */     } catch (UnsupportedLookAndFeelException ex) {
/*  2604 */       Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, (String)null, ex);
/*       */     } 
/*       */ 
/*       */ 
/*       */     
/*  2609 */     EventQueue.invokeLater(new Runnable() {
/*       */           public void run() {
/*  2611 */             (new Principal()).setVisible(true);
/*       */           }
/*       */         });
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void cartDoisLugares9B() throws DocumentException, SQLException, FileNotFoundException, BadElementException, IOException {
/*  2796 */     String caminhoImagens = this.lblCamImg.getText();
/*  2797 */     String valorGF2L9B = this.lblGolfcart9b.getText();
/*       */     
/*  2799 */     ImageIcon icon = new ImageIcon(caminhoImagens + "cart2LugaresJoptinPane9B.jpg");
/*       */     
/*  2801 */     JTextField Valor = new JTextField(valorGF2L9B);
/*  2802 */     JTextField Visitante = new JTextField("Visitante");
/*  2803 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  2805 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2811 */     JComboBox<String> doc = new JComboBox<>(documento);
/*  2812 */     doc.setSelectedIndex(0);
/*  2813 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/*  2815 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/*  2817 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/*  2819 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/*  2821 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, NdocDoc, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  2825 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GOLF CART PARA 9 BURACOS", 2);
/*       */     
/*  2827 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS - DESCREVA NO CAMPO OBSERVAÇÕES" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  2833 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  2834 */     pg.setSelectedIndex(0);
/*  2835 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  2838 */     String formaDePagamento = selpg.toString();
/*  2839 */     String veiculo = "GOLF CART 02 LUGARES";
/*  2840 */     String percurso = "(NOVE) 09 BURACOS";
/*  2841 */     String observacao = Observacao.getText();
/*       */     
/*  2843 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  2845 */     Random N2 = new Random();
/*  2846 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  2848 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  2850 */     if (Visitante.getText().isEmpty()) {
/*  2851 */       JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/*  2852 */       cartDoisLugares9B();
/*  2853 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  2856 */     if (Cpf.isEmpty()) {
/*  2857 */       JOptionPane.showMessageDialog(null, "Informe o Nº de documento", "Erro no lançamento", 0);
/*  2858 */       cartDoisLugares9B();
/*  2859 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  2862 */     if (option == 0) {
/*       */       
/*  2864 */       String sql = "INSERT INTO veiculos_eletricos (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,N_RECIBO ,DATA,HORA,OBSERVACAO) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/*  2867 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  2869 */         this.pst.setString(1, veiculo);
/*  2870 */         this.pst.setString(2, percurso);
/*  2871 */         this.pst.setString(3, Valor.getText());
/*  2872 */         this.pst.setString(4, formaDePagamento);
/*  2873 */         this.pst.setString(5, Visitante.getText());
/*  2874 */         this.pst.setString(6, tipoDeDocumento);
/*  2875 */         this.pst.setString(7, Cpf);
/*  2876 */         this.pst.setString(8, "" + Nrecibo);
/*  2877 */         this.pst.setString(9, this.jLabel21.getText());
/*  2878 */         this.pst.setString(10, this.jLabel22.getText());
/*  2879 */         this.pst.setString(11, Observacao.getText());
/*       */         
/*  2881 */         int resultado = this.pst.executeUpdate();
/*  2882 */         if (resultado == 1) {
/*       */           
/*  2884 */           String dt = this.jLabel21.getText();
/*  2885 */           String hr = this.jLabel22.getText();
/*  2886 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*       */           
/*  2888 */           JOptionPane.showMessageDialog(null, icon, "GOLF CART 2 LUGARES - (9 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  2891 */           Document documentoPDF = new Document();
/*       */           
/*  2893 */           Date dia = new Date();
/*  2894 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  2895 */           String dataDia = formatar1.format(dia);
/*       */           
/*  2897 */           Date mes = new Date();
/*  2898 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  2899 */           String dataMes = formatar2.format(mes);
/*       */           
/*  2901 */           Date ano = new Date();
/*  2902 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  2903 */           String dataAno = formatar3.format(ano);
/*       */           
/*  2905 */           Date hora = new Date();
/*  2906 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  2907 */           String horarioLoc = formata.format(hora);
/*       */           
/*  2909 */           String dT = this.jLabel21.getText();
/*  2910 */           String valor = Valor.getText();
/*  2911 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  2912 */           String locador = Visitante.getText();
/*  2913 */           String Pontilhado = ".............................................................................";
/*       */           
/*  2915 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_CART2L9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  2920 */           documentoPDF.open();
/*       */           
/*  2922 */           Font myfont = new Font();
/*  2923 */           myfont.setStyle(0);
/*  2924 */           myfont.setSize(9.0F);
/*       */           
/*  2926 */           Font myfont1 = new Font();
/*  2927 */           myfont1.setStyle(1);
/*  2928 */           myfont1.setSize(11.0F);
/*       */           
/*  2930 */           Font myfont2 = new Font();
/*  2931 */           myfont2.setStyle(0);
/*  2932 */           myfont2.setSize(9.0F);
/*       */           
/*  2934 */           Font myfont3 = new Font();
/*  2935 */           myfont3.setStyle(1);
/*  2936 */           myfont3.setColor(204, 89, 51);
/*  2937 */           myfont3.setSize(9.0F);
/*       */           
/*  2939 */           Font myfont4 = new Font();
/*  2940 */           myfont4.setStyle(1);
/*  2941 */           myfont4.setSize(14.0F);
/*       */           
/*  2943 */           Font myfont5 = new Font();
/*  2944 */           myfont5.setStyle(0);
/*  2945 */           myfont5.setSize(11.0F);
/*       */           
/*  2947 */           Font myfont6 = new Font();
/*  2948 */           myfont6.setStyle(1);
/*  2949 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  2952 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  2956 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCart2L9B.png");
/*  2957 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "desenhoTecnicoGolfCart2L.png");
/*  2958 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  2962 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  2963 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  2964 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  2966 */           documentoPDF.newPage();
/*       */           
/*  2968 */           PdfPTable tbl = new PdfPTable(1);
/*  2969 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  2971 */           imagem1.setAlignment(1);
/*       */           
/*  2973 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  2975 */           documentoPDF.add((Element)tbl);
/*       */           
/*  2977 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  2978 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  2979 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  2980 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  2981 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  2982 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  2983 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  2984 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  2985 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  2987 */           header0.setColspan(1);
/*  2988 */           header1.setColspan(1);
/*  2989 */           header2.setColspan(1);
/*  2990 */           header3.setColspan(1);
/*       */           
/*  2992 */           tbl1.setWidthPercentage(105.0F);
/*  2993 */           tbl1.addCell(header0);
/*  2994 */           tbl1.addCell(header1);
/*  2995 */           tbl1.addCell(header2);
/*  2996 */           tbl1.addCell(header3);
/*       */           
/*  2998 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  3000 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  3001 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  3002 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  3004 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  3005 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  3007 */           header16.setColspan(1);
/*  3008 */           header17.setColspan(1);
/*       */           
/*  3010 */           tbl2.setWidthPercentage(105.0F);
/*  3011 */           tbl2.addCell(header16);
/*  3012 */           tbl2.addCell(header17);
/*       */           
/*  3014 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  3016 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  3019 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  3020 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE GOLF CART "));
/*       */           
/*  3022 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  3023 */           header7.setHorizontalAlignment(1);
/*       */           
/*  3025 */           header7.setColspan(1);
/*       */           
/*  3027 */           tbl3.setWidthPercentage(105.0F);
/*  3028 */           tbl3.addCell(header7);
/*       */           
/*  3030 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  3032 */           PdfPTable tbl4 = new PdfPTable(1);
/*  3033 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  3035 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  3037 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  3039 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  3041 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  3042 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do Golf Cart\n", myfont1));
/*  3043 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3044 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  3045 */           header46.setHorizontalAlignment(1);
/*  3046 */           header46.setColspan(1);
/*  3047 */           tbl10.setWidthPercentage(105.0F);
/*  3048 */           tbl10.addCell(header46);
/*  3049 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  3051 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  3052 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos Golf Carts nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  3053 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3054 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  3055 */           header47.setColspan(1);
/*  3056 */           tbl11.setWidthPercentage(105.0F);
/*  3057 */           tbl11.addCell(header47);
/*  3058 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  3060 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  3061 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O Golf Cart deverá ser devolvido nos estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  3062 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3063 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  3064 */           header48.setColspan(1);
/*  3065 */           tbl12.setWidthPercentage(105.0F);
/*  3066 */           tbl12.addCell(header48);
/*  3067 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  3069 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  3070 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do Golf Cart, inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do veículo.", myfont));
/*  3071 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3072 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  3073 */           header49.setColspan(1);
/*  3074 */           tbl13.setWidthPercentage(105.0F);
/*  3075 */           tbl13.addCell(header49);
/*  3076 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  3078 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  3081 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  3082 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do Golf Cart.", myfont));
/*  3083 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  3084 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  3086 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3087 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3088 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3089 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  3090 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  3091 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  3092 */           header50.setHorizontalAlignment(1);
/*  3093 */           header51.setHorizontalAlignment(1);
/*  3094 */           header52.setHorizontalAlignment(1);
/*  3095 */           header50.setColspan(1);
/*  3096 */           header51.setColspan(1);
/*  3097 */           header52.setColspan(1);
/*  3098 */           tbl14.setWidthPercentage(105.0F);
/*  3099 */           tbl14.addCell(header50);
/*  3100 */           tbl14.addCell(header51);
/*  3101 */           tbl14.addCell(header52);
/*  3102 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  3104 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  3107 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  3108 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Locatário : " + locador + "  " + tipoDeDocumento + " - " + Cpf + "   Nº Recibo " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  3109 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  3110 */           header53.setHorizontalAlignment(1);
/*  3111 */           header53.setColspan(1);
/*       */           
/*  3113 */           tbl15.setWidthPercentage(105.0F);
/*  3114 */           tbl15.addCell(header53);
/*       */           
/*  3116 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  3118 */           PdfPTable tbl6 = new PdfPTable(2);
/*  3119 */           tbl6.setWidthPercentage(105.0F);
/*  3120 */           imagem1.setAlignment(1);
/*       */           
/*  3122 */           documentoPDF.add((Element)imagem1);
/*  3123 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  3125 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  3126 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  3127 */           header30.setHorizontalAlignment(1);
/*  3128 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3129 */           header30.setColspan(1);
/*       */           
/*  3131 */           tbl20.setWidthPercentage(105.0F);
/*  3132 */           tbl20.addCell(header30);
/*       */           
/*  3134 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  3136 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  3137 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  3138 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  3139 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  3140 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  3141 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  3142 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  3143 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  3144 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  3146 */           header20.setColspan(1);
/*  3147 */           header21.setColspan(1);
/*  3148 */           header22.setColspan(1);
/*  3149 */           header23.setColspan(1);
/*       */           
/*  3151 */           tbl7.setWidthPercentage(105.0F);
/*  3152 */           tbl7.addCell(header20);
/*  3153 */           tbl7.addCell(header21);
/*  3154 */           tbl7.addCell(header22);
/*  3155 */           tbl7.addCell(header23);
/*       */           
/*  3157 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  3159 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  3160 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  3161 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*  3162 */           PdfPCell header26 = new PdfPCell((Phrase)new Paragraph("   Documento : " + tipoDeDocumento, myfont));
/*  3163 */           PdfPCell header27 = new PdfPCell((Phrase)new Paragraph("   Nº documento : " + Cpf, myfont));
/*       */           
/*  3165 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  3166 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*  3167 */           header26.setBackgroundColor(new BaseColor(232, 232, 232));
/*  3168 */           header27.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  3170 */           header24.setColspan(1);
/*  3171 */           header25.setColspan(1);
/*  3172 */           header26.setColspan(1);
/*  3173 */           header27.setColspan(1);
/*       */           
/*  3175 */           tbl8.setWidthPercentage(105.0F);
/*  3176 */           tbl8.addCell(header24);
/*  3177 */           tbl8.addCell(header25);
/*  3178 */           tbl8.addCell(header26);
/*  3179 */           tbl8.addCell(header27);
/*       */           
/*  3181 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  3183 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  3186 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  3187 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  3188 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  3190 */           header28.setHorizontalAlignment(1);
/*  3191 */           header29.setHorizontalAlignment(1);
/*  3192 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  3193 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  3195 */           header28.setColspan(1);
/*  3196 */           header29.setColspan(1);
/*       */           
/*  3198 */           tbl9.setWidthPercentage(105.0F);
/*  3199 */           tbl9.addCell(header28);
/*  3200 */           tbl9.addCell(header29);
/*  3201 */           documentoPDF.add((Element)tbl9);
/*  3202 */           documentoPDF.close();
/*       */           
/*  3204 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_CART2L9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/*  3207 */           if (resultado == 0) {
/*  3208 */             JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/*  3211 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  3214 */       } catch (SQLException e) {
/*       */         
/*  3216 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void imprimirGolfCart9B() throws DocumentException {
/*  3227 */     Document documentoPDF = new Document();
/*       */ 
/*       */     
/*  3230 */     String sql = "SELECT * FROM config_starter WHERE REF_CF like ?";
/*  3231 */     String sql1 = "SELECT * FROM config_starter WHERE REF_CF like ?";
/*       */     
/*       */     try {
/*  3234 */       this.pst = this.conexao.prepareStatement(sql);
/*       */ 
/*       */       
/*  3237 */       this.rs = this.pst.executeQuery();
/*       */       
/*  3239 */       if (this.rs.next()) {
/*       */         
/*  3241 */         String caminhoRecibo = this.rs.getString("CAM_GOLFCART");
/*  3242 */         String str1 = this.rs.getString("CAM_IMG_DOC");
/*       */       } 
/*       */ 
/*       */       
/*  3246 */       if (this.rs.next()) {
/*  3247 */         this.pst = this.conexao.prepareStatement(sql1);
/*       */ 
/*       */         
/*  3250 */         this.rs = this.pst.executeQuery();
/*       */       }
/*       */     
/*  3253 */     } catch (SQLException e) {
/*  3254 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void salvarConfiguracoes() {
/*  3266 */     String sql = "INSERT INTO config_starter(REF_CF,CAM_IMG_DOC,CAM_SCOOTER_TRICICLO,CAM_GOLFCART,GREENFEE,OCORRENCIAS) VALUES (?,?,?,?,?,?)";
/*       */ 
/*       */     
/*       */     try {
/*  3270 */       this.pst = this.conexao.prepareStatement(sql);
/*  3271 */       this.pst.setString(1, this.cbbRefConfig.getSelectedItem().toString());
/*  3272 */       this.pst.setString(2, this.txtCamImgDoc.getText());
/*  3273 */       this.pst.setString(3, this.txtCamReciboScooterTriciclo.getText());
/*  3274 */       this.pst.setString(4, this.txtCamDocGolfCart.getText());
/*  3275 */       this.pst.setString(5, this.txtGreenFeeDoc.getText());
/*  3276 */       this.pst.setString(6, this.txtOcorrencias.getText());
/*       */       
/*  3278 */       System.out.println(this.pst);
/*       */       
/*  3280 */       int resultado = this.pst.executeUpdate();
/*  3281 */       if (resultado == 1) {
/*  3282 */         JOptionPane.showMessageDialog(null, "CONFIGURAÇÕES SALVAS!");
/*       */         
/*  3284 */         this.txtCamImgDoc.setText("");
/*  3285 */         this.txtCamReciboScooterTriciclo.setText((String)null);
/*  3286 */         this.txtCamDocGolfCart.setText((String)null);
/*  3287 */         this.txtGreenFeeDoc.setText((String)null);
/*  3288 */         this.txtOcorrencias.setText((String)null);
/*       */       } else {
/*  3290 */         JOptionPane.showMessageDialog(null, "NÃO FOI POSIVEL SALVAR AS CONFIGURAÇÕES");
/*       */       } 
/*  3292 */     } catch (SQLException e) {
/*  3293 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void carregaConfigurações() {
/*  3300 */     String sql = "SELECT * FROM config_starter WHERE REF_CF=?";
/*       */     
/*       */     try {
/*  3303 */       this.pst = this.conexao.prepareStatement(sql);
/*  3304 */       this.pst.setString(1, this.cbbRefConfig.getSelectedItem().toString());
/*       */       
/*  3306 */       this.rs = this.pst.executeQuery();
/*       */       
/*  3308 */       if (this.rs.next()) {
/*  3309 */         this.lblCamImg.setText(this.rs.getString("CAM_IMG_DOC"));
/*  3310 */         this.lblReciboTriciclos.setText(this.rs.getString("CAM_SCOOTER_TRICICLO"));
/*  3311 */         this.lblGolfCarts.setText(this.rs.getString("CAM_GOLFCART"));
/*  3312 */         this.lblGreenFee.setText(this.rs.getString("GREENFEE"));
/*  3313 */         this.lblOcocrrencias.setText(this.rs.getString("OCORRENCIAS"));
/*       */       } else {
/*       */         
/*  3316 */         JOptionPane.showMessageDialog(null, "CONFIGURAÇÕES NÃO ENCONTRADAS", "CONFIGUAÇÕES", -1);
/*       */       } 
/*  3318 */     } catch (SQLException e) {
/*  3319 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void buscarConfiguracoes() {
/*  3326 */     String sql = "SELECT * FROM config_starter WHERE REF_CF=?";
/*       */     
/*       */     try {
/*  3329 */       this.pst = this.conexao.prepareStatement(sql);
/*  3330 */       this.pst.setString(1, this.cbbRefConfig.getSelectedItem().toString());
/*       */       
/*  3332 */       this.rs = this.pst.executeQuery();
/*       */       
/*  3334 */       if (this.rs.next()) {
/*  3335 */         this.lblCamImg.setText(this.rs.getString("CAM_IMG_DOC"));
/*  3336 */         this.lblReciboTriciclos.setText(this.rs.getString("CAM_SCOOTER_TRICICLO"));
/*  3337 */         this.lblGolfCarts.setText(this.rs.getString("CAM_GOLFCART"));
/*  3338 */         this.lblGreenFee.setText(this.rs.getString("GREENFEE"));
/*  3339 */         this.lblOcocrrencias.setText(this.rs.getString("OCORRENCIAS"));
/*       */         
/*  3341 */         this.txtCamImgDoc.setText(this.rs.getString("CAM_IMG_DOC"));
/*  3342 */         this.txtCamReciboScooterTriciclo.setText(this.rs.getString("CAM_SCOOTER_TRICICLO"));
/*  3343 */         this.txtCamDocGolfCart.setText(this.rs.getString("CAM_GOLFCART"));
/*  3344 */         this.txtGreenFeeDoc.setText(this.rs.getString("GREENFEE"));
/*  3345 */         this.txtOcorrencias.setText(this.rs.getString("OCORRENCIAS"));
/*       */       } else {
/*       */         
/*  3348 */         JOptionPane.showMessageDialog(null, "CONFIGURAÇÕES NÃO ENCONTRADAS", "CONFIGUAÇÕES", -1);
/*       */       } 
/*  3350 */     } catch (SQLException e) {
/*  3351 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void atualizarConfiguracoes() {
/*  3359 */     String sql = "UPDATE config_starter SET CAM_IMG_DOC=?,CAM_SCOOTER_TRICICLO=?,CAM_GOLFCART=?,GREENFEE=?,OCORRENCIAS=? WHERE REF_CF=?";
/*       */ 
/*       */     
/*       */     try {
/*  3363 */       this.pst = this.conexao.prepareStatement(sql);
/*  3364 */       this.pst.setString(1, this.txtCamImgDoc.getText());
/*  3365 */       this.pst.setString(2, this.txtCamReciboScooterTriciclo.getText());
/*  3366 */       this.pst.setString(3, this.txtCamDocGolfCart.getText());
/*  3367 */       this.pst.setString(4, this.txtGreenFeeDoc.getText());
/*  3368 */       this.pst.setString(5, this.txtOcorrencias.getText());
/*  3369 */       this.pst.setString(6, this.cbbRefConfig.getSelectedItem().toString());
/*       */       
/*  3371 */       System.out.println(this.pst);
/*       */       
/*  3373 */       int resultado = this.pst.executeUpdate();
/*  3374 */       if (resultado == 1) {
/*  3375 */         JOptionPane.showMessageDialog(null, "CONFIGURAÇÕES ATUALIZADAS!");
/*       */         
/*  3377 */         this.txtCamImgDoc.setText("");
/*  3378 */         this.txtCamReciboScooterTriciclo.setText((String)null);
/*  3379 */         this.txtCamDocGolfCart.setText((String)null);
/*  3380 */         this.txtGreenFeeDoc.setText((String)null);
/*  3381 */         this.txtOcorrencias.setText((String)null);
/*       */       } else {
/*  3383 */         JOptionPane.showMessageDialog(null, "NÃO FOI POSIVEL ATUALIZAR AS CONFIGURAÇÕES");
/*       */       } 
/*  3385 */     } catch (SQLException e) {
/*  3386 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void excluirConfiguracoes() {
/*  3393 */     int confirma = JOptionPane.showConfirmDialog(null, "DESEJA EXCLUIR AS CONFIGURAÇÕES ?", "ATENÇÃO", 0);
/*       */     
/*  3395 */     if (confirma == 0) {
/*  3396 */       String sql = "DELETE FROM config_starter WHERE REF_CF=?";
/*       */       
/*       */       try {
/*  3399 */         this.pst = this.conexao.prepareStatement(sql);
/*  3400 */         this.pst.setString(1, this.cbbRefConfig.getSelectedItem().toString());
/*  3401 */         this.pst.executeUpdate();
/*       */         
/*  3403 */         JOptionPane.showMessageDialog(null, "CONFIGURAÇÕES APAGADAS!");
/*       */         
/*  3405 */         this.txtCamImgDoc.setText("");
/*  3406 */         this.txtCamReciboScooterTriciclo.setText((String)null);
/*  3407 */         this.txtCamDocGolfCart.setText((String)null);
/*  3408 */         this.txtGreenFeeDoc.setText((String)null);
/*  3409 */         this.txtOcorrencias.setText((String)null);
/*       */       }
/*  3411 */       catch (Exception e) {
/*  3412 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void salvarValores() {
/*  3421 */     String sql = "INSERT INTO valores (REF_VALOR,green_fee_9s,green_fee_9fds,green_fee_18s,green_fee_18fds,green_fee_9s_convidado,green_fee_9fds_convidado,green_fee_18s_convidado,green_fee_18fds_convidado,scooter9b,scooter18b,triciclo9b,triciclo18b,golfcart2L9b,golfcart2L18b,golfcart4L9b,golfcart4L18b) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
/*       */ 
/*       */     
/*       */     try {
/*  3425 */       this.pst = this.conexao.prepareStatement(sql);
/*  3426 */       this.pst.setString(1, this.cbbRefValor.getSelectedItem().toString());
/*  3427 */       this.pst.setString(2, this.txtGfts9B.getText());
/*  3428 */       this.pst.setString(3, this.txtGffds9B.getText());
/*  3429 */       this.pst.setString(4, this.txtGfts18B.getText());
/*  3430 */       this.pst.setString(5, this.txtGffds18B.getText());
/*  3431 */       this.pst.setString(6, this.txtGfsConvidado9B.getText());
/*  3432 */       this.pst.setString(7, this.txtGffdsConvidado9B.getText());
/*  3433 */       this.pst.setString(8, this.txtGfsConvidado18B.getText());
/*  3434 */       this.pst.setString(9, this.txtGffdsConvidado18B.getText());
/*  3435 */       this.pst.setString(10, this.txtScooter9B.getText());
/*  3436 */       this.pst.setString(11, this.txtScooter18B.getText());
/*  3437 */       this.pst.setString(12, this.txtTriciclo9B.getText());
/*  3438 */       this.pst.setString(13, this.txtTriciclo18B.getText());
/*  3439 */       this.pst.setString(14, this.txtGolfCart2L9B.getText());
/*  3440 */       this.pst.setString(15, this.txtGolfCart2L18B.getText());
/*  3441 */       this.pst.setString(16, this.txtGolfCart4L9B.getText());
/*  3442 */       this.pst.setString(17, this.txtGolfCart4L18B.getText());
/*       */       
/*  3444 */       System.out.println(this.pst);
/*       */       
/*  3446 */       int resultado = this.pst.executeUpdate();
/*  3447 */       if (resultado == 1) {
/*  3448 */         JOptionPane.showMessageDialog(null, "VALORES SALVOS!");
/*       */         
/*  3450 */         this.txtGffds9B.setText((String)null);
/*  3451 */         this.txtGfts18B.setText((String)null);
/*  3452 */         this.txtGffds18B.setText((String)null);
/*  3453 */         this.txtGfsConvidado9B.setText((String)null);
/*  3454 */         this.txtGffdsConvidado9B.setText((String)null);
/*  3455 */         this.txtGfsConvidado18B.setText((String)null);
/*  3456 */         this.txtGffdsConvidado18B.setText((String)null);
/*  3457 */         this.txtScooter9B.setText((String)null);
/*  3458 */         this.txtScooter18B.setText((String)null);
/*  3459 */         this.txtTriciclo9B.setText((String)null);
/*  3460 */         this.txtTriciclo18B.setText((String)null);
/*  3461 */         this.txtGolfCart2L9B.setText((String)null);
/*  3462 */         this.txtGolfCart2L18B.setText((String)null);
/*  3463 */         this.txtGolfCart4L9B.setText((String)null);
/*  3464 */         this.txtGolfCart4L18B.setText((String)null);
/*       */       } else {
/*       */         
/*  3467 */         JOptionPane.showMessageDialog(null, "NÃO FOI POSIVEL SALVAR OS VALORES");
/*       */       } 
/*  3469 */     } catch (SQLException e) {
/*  3470 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void buscarValores() {
/*  3477 */     String sql = "SELECT * FROM valores WHERE REF_VALOR=?";
/*       */     
/*       */     try {
/*  3480 */       this.pst = this.conexao.prepareStatement(sql);
/*  3481 */       this.pst.setString(1, this.cbbRefValor.getSelectedItem().toString());
/*       */       
/*  3483 */       this.rs = this.pst.executeQuery();
/*       */       
/*  3485 */       if (this.rs.next()) {
/*       */         
/*  3487 */         this.txtGfts9B.setText(this.rs.getString("green_fee_9s"));
/*  3488 */         this.txtGffds9B.setText(this.rs.getString("green_fee_9fds"));
/*  3489 */         this.txtGfts18B.setText(this.rs.getString("green_fee_18s"));
/*  3490 */         this.txtGffds18B.setText(this.rs.getString("green_fee_18fds"));
/*  3491 */         this.txtGfsConvidado9B.setText(this.rs.getString("green_fee_9s_convidado"));
/*  3492 */         this.txtGffdsConvidado9B.setText(this.rs.getString("green_fee_9fds_convidado"));
/*  3493 */         this.txtGfsConvidado18B.setText(this.rs.getString("green_fee_18s_convidado"));
/*  3494 */         this.txtGffdsConvidado18B.setText(this.rs.getString("green_fee_18fds_convidado"));
/*  3495 */         this.txtScooter9B.setText(this.rs.getString("scooter9b"));
/*  3496 */         this.txtScooter18B.setText(this.rs.getString("scooter18b"));
/*  3497 */         this.txtTriciclo9B.setText(this.rs.getString("triciclo9b"));
/*  3498 */         this.txtTriciclo18B.setText(this.rs.getString("triciclo18b"));
/*  3499 */         this.txtGolfCart2L9B.setText(this.rs.getString("golfcart2L9b"));
/*  3500 */         this.txtGolfCart2L18B.setText(this.rs.getString("golfcart2L18b"));
/*  3501 */         this.txtGolfCart4L9B.setText(this.rs.getString("golfcart4L9b"));
/*  3502 */         this.txtGolfCart4L18B.setText(this.rs.getString("golfcart4L18b"));
/*       */       } else {
/*       */         
/*  3505 */         JOptionPane.showMessageDialog(null, "VALORES ENCONTRADOS", "CONFIGUAÇÕES", -1);
/*       */       } 
/*  3507 */     } catch (SQLException e) {
/*  3508 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void carregaValores() {
/*  3515 */     String sql = "SELECT * FROM valores WHERE REF_VALOR=?";
/*       */     
/*       */     try {
/*  3518 */       this.pst = this.conexao.prepareStatement(sql);
/*  3519 */       this.pst.setString(1, this.cbbRefValor.getSelectedItem().toString());
/*       */       
/*  3521 */       this.rs = this.pst.executeQuery();
/*       */       
/*  3523 */       if (this.rs.next())
/*       */       {
/*  3525 */         this.lblRefValores.setText(this.rs.getString("REF_VALOR"));
/*       */         
/*  3527 */         this.lblGf9bs.setText(this.rs.getString("green_fee_9s"));
/*  3528 */         this.lblGf9bfds.setText(this.rs.getString("green_fee_9fds"));
/*  3529 */         this.lblGf18bs.setText(this.rs.getString("green_fee_18s"));
/*  3530 */         this.lblGf18bfds.setText(this.rs.getString("green_fee_18fds"));
/*  3531 */         this.lblGf9bsConvidado.setText(this.rs.getString("green_fee_9s_convidado"));
/*  3532 */         this.lblGf9bfdsConvidado.setText(this.rs.getString("green_fee_9fds_convidado"));
/*  3533 */         this.lblGf18bsConvidado.setText(this.rs.getString("green_fee_18s_convidado"));
/*  3534 */         this.lblGf18bfdsConvidado.setText(this.rs.getString("green_fee_18fds_convidado"));
/*  3535 */         this.lblScooter9b.setText(this.rs.getString("scooter9b"));
/*  3536 */         this.lblScooter18b.setText(this.rs.getString("scooter18b"));
/*  3537 */         this.lblTriciclo9b.setText(this.rs.getString("triciclo9b"));
/*  3538 */         this.lblTriciclo18b.setText(this.rs.getString("triciclo18b"));
/*  3539 */         this.lblGolfcart9b.setText(this.rs.getString("golfcart2L9b"));
/*  3540 */         this.lblGolfcart18b.setText(this.rs.getString("golfcart2L18b"));
/*  3541 */         this.lblGolfcart4L9b.setText(this.rs.getString("golfcart4L9b"));
/*  3542 */         this.lblGolfcart4L18b.setText(this.rs.getString("golfcart4L18b"));
/*       */       }
/*       */     
/*       */     }
/*  3546 */     catch (SQLException e) {
/*  3547 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void atualizarValores() {
/*  3555 */     String sql = "UPDATE valores SET green_fee_9s=?,green_fee_9fds=?,green_fee_18s=?,green_fee_18fds=?,green_fee_9s_convidado=?,green_fee_9fds_convidado=?,green_fee_18s_convidado=?,green_fee_18fds_convidado=?,scooter9b=?,scooter18b=?,triciclo9b=?,triciclo18b=?,golfcart2L9b=?,golfcart2L18b=?,golfcart4L9b=?,golfcart4L18b=? WHERE REF_VALOR=?";
/*       */ 
/*       */     
/*       */     try {
/*  3559 */       this.pst = this.conexao.prepareStatement(sql);
/*  3560 */       this.pst.setString(1, this.txtGfts9B.getText());
/*  3561 */       this.pst.setString(2, this.txtGffds9B.getText());
/*  3562 */       this.pst.setString(3, this.txtGfts18B.getText());
/*  3563 */       this.pst.setString(4, this.txtGffds18B.getText());
/*  3564 */       this.pst.setString(5, this.txtGfsConvidado9B.getText());
/*  3565 */       this.pst.setString(6, this.txtGffdsConvidado9B.getText());
/*  3566 */       this.pst.setString(7, this.txtGfsConvidado18B.getText());
/*  3567 */       this.pst.setString(8, this.txtGffdsConvidado18B.getText());
/*  3568 */       this.pst.setString(9, this.txtScooter9B.getText());
/*  3569 */       this.pst.setString(10, this.txtScooter18B.getText());
/*  3570 */       this.pst.setString(11, this.txtTriciclo9B.getText());
/*  3571 */       this.pst.setString(12, this.txtTriciclo18B.getText());
/*  3572 */       this.pst.setString(13, this.txtGolfCart2L9B.getText());
/*  3573 */       this.pst.setString(14, this.txtGolfCart2L18B.getText());
/*  3574 */       this.pst.setString(15, this.txtGolfCart4L9B.getText());
/*  3575 */       this.pst.setString(16, this.txtGolfCart4L18B.getText());
/*  3576 */       this.pst.setString(17, this.cbbRefValor.getSelectedItem().toString());
/*       */       
/*  3578 */       System.out.println(this.pst);
/*       */       
/*  3580 */       int resultado = this.pst.executeUpdate();
/*  3581 */       if (resultado == 1) {
/*  3582 */         JOptionPane.showMessageDialog(null, "VALORES ATUALIZADOS!");
/*       */         
/*  3584 */         this.txtGffds9B.setText((String)null);
/*  3585 */         this.txtGfts18B.setText((String)null);
/*  3586 */         this.txtGffds18B.setText((String)null);
/*  3587 */         this.txtGfsConvidado9B.setText((String)null);
/*  3588 */         this.txtGffdsConvidado9B.setText((String)null);
/*  3589 */         this.txtGfsConvidado18B.setText((String)null);
/*  3590 */         this.txtGffdsConvidado18B.setText((String)null);
/*  3591 */         this.txtScooter9B.setText((String)null);
/*  3592 */         this.txtScooter18B.setText((String)null);
/*  3593 */         this.txtTriciclo9B.setText((String)null);
/*  3594 */         this.txtTriciclo18B.setText((String)null);
/*  3595 */         this.txtGolfCart2L9B.setText((String)null);
/*  3596 */         this.txtGolfCart2L18B.setText((String)null);
/*  3597 */         this.txtGolfCart4L9B.setText((String)null);
/*  3598 */         this.txtGolfCart4L18B.setText((String)null);
/*       */       } else {
/*       */         
/*  3601 */         JOptionPane.showMessageDialog(null, "NÃO FOI POSIVEL ATUALIZAR OS VALORES");
/*       */       } 
/*  3603 */     } catch (SQLException e) {
/*  3604 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void excluirValores() {
/*  3611 */     int confirma = JOptionPane.showConfirmDialog(null, "DESEJA EXCLUIR OS VALORES ATUAIS ?", "ATENÇÃO", 0);
/*       */     
/*  3613 */     if (confirma == 0) {
/*  3614 */       String sql = "DELETE FROM valores WHERE REF_VALOR=?";
/*       */       
/*       */       try {
/*  3617 */         this.pst = this.conexao.prepareStatement(sql);
/*  3618 */         this.pst.setString(1, this.cbbRefValor.getSelectedItem().toString());
/*  3619 */         this.pst.executeUpdate();
/*       */         
/*  3621 */         JOptionPane.showMessageDialog(null, "VALORES APAGADOS!");
/*       */         
/*  3623 */         this.txtGffds9B.setText((String)null);
/*  3624 */         this.txtGfts18B.setText((String)null);
/*  3625 */         this.txtGffds18B.setText((String)null);
/*  3626 */         this.txtGfsConvidado9B.setText((String)null);
/*  3627 */         this.txtGffdsConvidado9B.setText((String)null);
/*  3628 */         this.txtGfsConvidado18B.setText((String)null);
/*  3629 */         this.txtGffdsConvidado18B.setText((String)null);
/*  3630 */         this.txtScooter9B.setText((String)null);
/*  3631 */         this.txtScooter18B.setText((String)null);
/*  3632 */         this.txtTriciclo9B.setText((String)null);
/*  3633 */         this.txtTriciclo18B.setText((String)null);
/*  3634 */         this.txtGolfCart2L9B.setText((String)null);
/*  3635 */         this.txtGolfCart2L18B.setText((String)null);
/*  3636 */         this.txtGolfCart4L9B.setText((String)null);
/*  3637 */         this.txtGolfCart4L18B.setText((String)null);
/*       */       }
/*  3639 */       catch (Exception e) {
/*  3640 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void tabelaGreenFee1() {
/*  3649 */     String sql = "SELECT green_fee_9s,green_fee_9fds,green_fee_18s,green_fee_18fds FROM valores WHERE REF_VALOR=?";
/*       */     
/*       */     try {
/*  3652 */       this.pst = this.conexao.prepareStatement(sql);
/*  3653 */       this.pst.setString(1, this.cbbRefValor.getSelectedItem().toString());
/*  3654 */       this.rs = this.pst.executeQuery();
/*  3655 */       this.tblGreenFee.setModel(DbUtils.resultSetToTableModel(this.rs));
/*       */     }
/*  3657 */     catch (SQLException e) {
/*  3658 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void tabelaGreenFeeConvidados() {
/*  3664 */     String sql = "SELECT green_fee_9s_convidado,green_fee_9fds_convidado,green_fee_18s_convidado,green_fee_18fds_convidado FROM valores WHERE REF_VALOR=?";
/*       */     
/*       */     try {
/*  3667 */       this.pst = this.conexao.prepareStatement(sql);
/*  3668 */       this.pst.setString(1, this.cbbRefValor.getSelectedItem().toString());
/*  3669 */       this.rs = this.pst.executeQuery();
/*  3670 */       this.tblConvidado.setModel(DbUtils.resultSetToTableModel(this.rs));
/*       */     }
/*  3672 */     catch (SQLException e) {
/*  3673 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void tabelaScooterTricicclo() {
/*  3679 */     String sql = "SELECT scooter9b,scooter18b,triciclo9b,triciclo18b FROM valores WHERE REF_VALOR=?";
/*       */     
/*       */     try {
/*  3682 */       this.pst = this.conexao.prepareStatement(sql);
/*  3683 */       this.pst.setString(1, this.cbbRefValor.getSelectedItem().toString());
/*  3684 */       this.rs = this.pst.executeQuery();
/*  3685 */       this.tblScooter.setModel(DbUtils.resultSetToTableModel(this.rs));
/*       */     }
/*  3687 */     catch (SQLException e) {
/*  3688 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void tabelaGolfCarts() {
/*  3694 */     String sql = "SELECT golfcart2L9b,golfcart2L18b,golfcart4L9b,golfcart4L18b FROM valores WHERE REF_VALOR=?";
/*       */     
/*       */     try {
/*  3697 */       this.pst = this.conexao.prepareStatement(sql);
/*  3698 */       this.pst.setString(1, this.cbbRefValor.getSelectedItem().toString());
/*  3699 */       this.rs = this.pst.executeQuery();
/*  3700 */       this.tblGolfCarts.setModel(DbUtils.resultSetToTableModel(this.rs));
/*       */     }
/*  3702 */     catch (SQLException e) {
/*  3703 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void cartQuatroLugares9B() throws SQLException, DocumentException, IOException {
/*  3710 */     String caminhoImagens = this.lblCamImg.getText();
/*  3711 */     String valorGF4L9B = this.lblGolfcart4L9b.getText();
/*       */     
/*  3713 */     ImageIcon icon = new ImageIcon(caminhoImagens + "cart4LugaresJoptinPane9B.jpg");
/*       */     
/*  3715 */     JTextField Valor = new JTextField(valorGF4L9B);
/*  3716 */     JTextField Visitante = new JTextField("Visitante");
/*  3717 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  3719 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3725 */     JComboBox<String> doc = new JComboBox<>(documento);
/*  3726 */     doc.setSelectedIndex(0);
/*  3727 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/*  3729 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/*  3731 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/*  3733 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/*  3735 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, NdocDoc, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  3739 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GOLF CART PARA 9 BURACOS", 2);
/*       */     
/*  3741 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS - DESCREVA NO CAMPO OBSERVAÇÕES" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  3747 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  3748 */     pg.setSelectedIndex(0);
/*  3749 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  3752 */     String formaDePagamento = selpg.toString();
/*  3753 */     String veiculo = "GOLF CART 04 LUGARES";
/*  3754 */     String percurso = "(NOVE) 09 BURACOS";
/*  3755 */     String observacao = Observacao.getText();
/*       */     
/*  3757 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  3759 */     Random N2 = new Random();
/*  3760 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  3762 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  3764 */     if (Visitante.getText().isEmpty()) {
/*  3765 */       JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/*  3766 */       cartQuatroLugares9B();
/*  3767 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  3770 */     if (Cpf.isEmpty()) {
/*  3771 */       JOptionPane.showMessageDialog(null, "Informe o Nº de documento", "Erro no lançamento", 0);
/*  3772 */       cartQuatroLugares9B();
/*  3773 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  3776 */     if (option == 0) {
/*       */       
/*  3778 */       String sql = "INSERT INTO veiculos_eletricos (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,N_RECIBO ,DATA,HORA,OBSERVACAO) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/*  3781 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  3783 */         this.pst.setString(1, veiculo);
/*  3784 */         this.pst.setString(2, percurso);
/*  3785 */         this.pst.setString(3, Valor.getText());
/*  3786 */         this.pst.setString(4, formaDePagamento);
/*  3787 */         this.pst.setString(5, Visitante.getText());
/*  3788 */         this.pst.setString(6, tipoDeDocumento);
/*  3789 */         this.pst.setString(7, Cpf);
/*  3790 */         this.pst.setString(8, "" + Nrecibo);
/*  3791 */         this.pst.setString(9, this.jLabel21.getText());
/*  3792 */         this.pst.setString(10, this.jLabel22.getText());
/*  3793 */         this.pst.setString(11, Observacao.getText());
/*       */         
/*  3795 */         int resultado = this.pst.executeUpdate();
/*  3796 */         if (resultado == 1)
/*       */         {
/*  3798 */           String dt = this.jLabel21.getText();
/*  3799 */           String hr = this.jLabel22.getText();
/*  3800 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  3801 */           JOptionPane.showMessageDialog(null, icon, "GOLF CART 4 LUGARES - (9 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  3804 */           Document documentoPDF = new Document();
/*       */           
/*  3806 */           Date dia = new Date();
/*  3807 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  3808 */           String dataDia = formatar1.format(dia);
/*       */           
/*  3810 */           Date mes = new Date();
/*  3811 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  3812 */           String dataMes = formatar2.format(mes);
/*       */           
/*  3814 */           Date ano = new Date();
/*  3815 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  3816 */           String dataAno = formatar3.format(ano);
/*       */           
/*  3818 */           Date hora = new Date();
/*  3819 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  3820 */           String horarioLoc = formata.format(hora);
/*       */           
/*  3822 */           String dT = this.jLabel21.getText();
/*  3823 */           String valor = Valor.getText();
/*  3824 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  3825 */           String locador = Visitante.getText();
/*  3826 */           String Pontilhado = ".............................................................................";
/*       */           
/*  3828 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_CART4L9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  3833 */           documentoPDF.open();
/*       */           
/*  3835 */           Font myfont = new Font();
/*  3836 */           myfont.setStyle(0);
/*  3837 */           myfont.setSize(9.0F);
/*       */           
/*  3839 */           Font myfont1 = new Font();
/*  3840 */           myfont1.setStyle(1);
/*  3841 */           myfont1.setSize(11.0F);
/*       */           
/*  3843 */           Font myfont2 = new Font();
/*  3844 */           myfont2.setStyle(0);
/*  3845 */           myfont2.setSize(9.0F);
/*       */           
/*  3847 */           Font myfont3 = new Font();
/*  3848 */           myfont3.setStyle(1);
/*  3849 */           myfont3.setColor(204, 89, 51);
/*  3850 */           myfont3.setSize(9.0F);
/*       */           
/*  3852 */           Font myfont4 = new Font();
/*  3853 */           myfont4.setStyle(1);
/*  3854 */           myfont4.setSize(14.0F);
/*       */           
/*  3856 */           Font myfont5 = new Font();
/*  3857 */           myfont5.setStyle(0);
/*  3858 */           myfont5.setSize(11.0F);
/*       */           
/*  3860 */           Font myfont6 = new Font();
/*  3861 */           myfont6.setStyle(1);
/*  3862 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  3865 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  3869 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCart4L9B.png");
/*  3870 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "desenhoTecnicoGolfCart4L.png");
/*  3871 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  3875 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  3876 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  3877 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  3879 */           documentoPDF.newPage();
/*       */           
/*  3881 */           PdfPTable tbl = new PdfPTable(1);
/*  3882 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  3884 */           imagem1.setAlignment(1);
/*       */           
/*  3886 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  3888 */           documentoPDF.add((Element)tbl);
/*       */           
/*  3890 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  3891 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  3892 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  3893 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  3894 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  3895 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  3896 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  3897 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  3898 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  3900 */           header0.setColspan(1);
/*  3901 */           header1.setColspan(1);
/*  3902 */           header2.setColspan(1);
/*  3903 */           header3.setColspan(1);
/*       */           
/*  3905 */           tbl1.setWidthPercentage(105.0F);
/*  3906 */           tbl1.addCell(header0);
/*  3907 */           tbl1.addCell(header1);
/*  3908 */           tbl1.addCell(header2);
/*  3909 */           tbl1.addCell(header3);
/*       */           
/*  3911 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  3913 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  3914 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  3915 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  3917 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  3918 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  3920 */           header16.setColspan(1);
/*  3921 */           header17.setColspan(1);
/*       */           
/*  3923 */           tbl2.setWidthPercentage(105.0F);
/*  3924 */           tbl2.addCell(header16);
/*  3925 */           tbl2.addCell(header17);
/*       */           
/*  3927 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  3929 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  3932 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  3933 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE GOLF CART "));
/*       */           
/*  3935 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  3936 */           header7.setHorizontalAlignment(1);
/*       */           
/*  3938 */           header7.setColspan(1);
/*       */           
/*  3940 */           tbl3.setWidthPercentage(105.0F);
/*  3941 */           tbl3.addCell(header7);
/*       */           
/*  3943 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  3945 */           PdfPTable tbl4 = new PdfPTable(1);
/*  3946 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  3948 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  3950 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  3952 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  3954 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  3955 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do Golf Cart\n", myfont1));
/*  3956 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3957 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  3958 */           header46.setHorizontalAlignment(1);
/*  3959 */           header46.setColspan(1);
/*  3960 */           tbl10.setWidthPercentage(105.0F);
/*  3961 */           tbl10.addCell(header46);
/*  3962 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  3964 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  3965 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos Golf Carts nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  3966 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3967 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  3968 */           header47.setColspan(1);
/*  3969 */           tbl11.setWidthPercentage(105.0F);
/*  3970 */           tbl11.addCell(header47);
/*  3971 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  3973 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  3974 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O Golf Cart deverá ser devolvido nos estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  3975 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3976 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  3977 */           header48.setColspan(1);
/*  3978 */           tbl12.setWidthPercentage(105.0F);
/*  3979 */           tbl12.addCell(header48);
/*  3980 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  3982 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  3983 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do Golf Cart, inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do veículo.", myfont));
/*  3984 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  3985 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  3986 */           header49.setColspan(1);
/*  3987 */           tbl13.setWidthPercentage(105.0F);
/*  3988 */           tbl13.addCell(header49);
/*  3989 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  3991 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  3994 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  3995 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do Golf Cart.", myfont));
/*  3996 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  3997 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  3999 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4000 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4001 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4002 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  4003 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  4004 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  4005 */           header50.setHorizontalAlignment(1);
/*  4006 */           header51.setHorizontalAlignment(1);
/*  4007 */           header52.setHorizontalAlignment(1);
/*  4008 */           header50.setColspan(1);
/*  4009 */           header51.setColspan(1);
/*  4010 */           header52.setColspan(1);
/*  4011 */           tbl14.setWidthPercentage(105.0F);
/*  4012 */           tbl14.addCell(header50);
/*  4013 */           tbl14.addCell(header51);
/*  4014 */           tbl14.addCell(header52);
/*  4015 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  4017 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  4020 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  4021 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Locatário : " + locador + "  " + tipoDeDocumento + " - " + Cpf + "   Nº Recibo " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  4022 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4023 */           header53.setHorizontalAlignment(1);
/*  4024 */           header53.setColspan(1);
/*       */           
/*  4026 */           tbl15.setWidthPercentage(105.0F);
/*  4027 */           tbl15.addCell(header53);
/*       */           
/*  4029 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  4031 */           PdfPTable tbl6 = new PdfPTable(2);
/*  4032 */           tbl6.setWidthPercentage(105.0F);
/*  4033 */           imagem1.setAlignment(1);
/*       */           
/*  4035 */           documentoPDF.add((Element)imagem1);
/*  4036 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  4038 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  4039 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  4040 */           header30.setHorizontalAlignment(1);
/*  4041 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4042 */           header30.setColspan(1);
/*       */           
/*  4044 */           tbl20.setWidthPercentage(105.0F);
/*  4045 */           tbl20.addCell(header30);
/*       */           
/*  4047 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  4049 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  4050 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  4051 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  4052 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  4053 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  4054 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4055 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4056 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4057 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4059 */           header20.setColspan(1);
/*  4060 */           header21.setColspan(1);
/*  4061 */           header22.setColspan(1);
/*  4062 */           header23.setColspan(1);
/*       */           
/*  4064 */           tbl7.setWidthPercentage(105.0F);
/*  4065 */           tbl7.addCell(header20);
/*  4066 */           tbl7.addCell(header21);
/*  4067 */           tbl7.addCell(header22);
/*  4068 */           tbl7.addCell(header23);
/*       */           
/*  4070 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  4072 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  4073 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  4074 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*  4075 */           PdfPCell header26 = new PdfPCell((Phrase)new Paragraph("   Documento : " + tipoDeDocumento, myfont));
/*  4076 */           PdfPCell header27 = new PdfPCell((Phrase)new Paragraph("   Nº documento : " + Cpf, myfont));
/*       */           
/*  4078 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4079 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4080 */           header26.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4081 */           header27.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4083 */           header24.setColspan(1);
/*  4084 */           header25.setColspan(1);
/*  4085 */           header26.setColspan(1);
/*  4086 */           header27.setColspan(1);
/*       */           
/*  4088 */           tbl8.setWidthPercentage(105.0F);
/*  4089 */           tbl8.addCell(header24);
/*  4090 */           tbl8.addCell(header25);
/*  4091 */           tbl8.addCell(header26);
/*  4092 */           tbl8.addCell(header27);
/*       */           
/*  4094 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  4096 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  4099 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  4100 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  4101 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  4103 */           header28.setHorizontalAlignment(1);
/*  4104 */           header29.setHorizontalAlignment(1);
/*  4105 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4106 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4108 */           header28.setColspan(1);
/*  4109 */           header29.setColspan(1);
/*       */           
/*  4111 */           tbl9.setWidthPercentage(105.0F);
/*  4112 */           tbl9.addCell(header28);
/*  4113 */           tbl9.addCell(header29);
/*  4114 */           documentoPDF.add((Element)tbl9);
/*  4115 */           documentoPDF.close();
/*       */           
/*  4117 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_CART4L9B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  4122 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  4125 */       } catch (SQLException e) {
/*       */         
/*  4127 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void cartQuatroLugares18B() throws SQLException, IOException, DocumentException {
/*  4137 */     String caminhoImagens = this.lblCamImg.getText();
/*  4138 */     String valorGF4L18B = this.lblGolfcart4L18b.getText();
/*       */     
/*  4140 */     ImageIcon icon = new ImageIcon(caminhoImagens + "cart4LugaresJoptinPane18B.jpg");
/*       */     
/*  4142 */     JTextField Valor = new JTextField(valorGF4L18B);
/*  4143 */     JTextField Visitante = new JTextField("Visitante");
/*  4144 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  4146 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4152 */     JComboBox<String> doc = new JComboBox<>(documento);
/*  4153 */     doc.setSelectedIndex(0);
/*  4154 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/*  4156 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/*  4158 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/*  4160 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/*  4162 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, NdocDoc, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  4166 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GOLF CART PARA 18 BURACOS", 2);
/*       */     
/*  4168 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS - DESCREVA NO CAMPO OBSERVAÇÕES" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4174 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  4175 */     pg.setSelectedIndex(0);
/*  4176 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  4179 */     String formaDePagamento = selpg.toString();
/*  4180 */     String veiculo = "GOLF CART 04 LUGARES";
/*  4181 */     String percurso = "(DEZOITO) 18 BURACOS";
/*  4182 */     String observacao = Observacao.getText();
/*       */     
/*  4184 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  4186 */     Random N2 = new Random();
/*  4187 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  4189 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  4191 */     if (Visitante.getText().isEmpty()) {
/*  4192 */       JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/*  4193 */       cartQuatroLugares18B();
/*  4194 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  4197 */     if (Cpf.isEmpty()) {
/*  4198 */       JOptionPane.showMessageDialog(null, "Informe o Nº de documento", "Erro no lançamento", 0);
/*  4199 */       cartQuatroLugares18B();
/*  4200 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  4203 */     if (option == 0) {
/*       */       
/*  4205 */       String sql = "INSERT INTO veiculos_eletricos (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,N_RECIBO ,DATA,HORA,OBSERVACAO) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/*  4208 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  4210 */         this.pst.setString(1, veiculo);
/*  4211 */         this.pst.setString(2, percurso);
/*  4212 */         this.pst.setString(3, Valor.getText());
/*  4213 */         this.pst.setString(4, formaDePagamento);
/*  4214 */         this.pst.setString(5, Visitante.getText());
/*  4215 */         this.pst.setString(6, tipoDeDocumento);
/*  4216 */         this.pst.setString(7, Cpf);
/*  4217 */         this.pst.setString(8, "" + Nrecibo);
/*  4218 */         this.pst.setString(9, this.jLabel21.getText());
/*  4219 */         this.pst.setString(10, this.jLabel22.getText());
/*  4220 */         this.pst.setString(11, Observacao.getText());
/*       */         
/*  4222 */         int resultado = this.pst.executeUpdate();
/*  4223 */         if (resultado == 1)
/*       */         {
/*  4225 */           String dt = this.jLabel21.getText();
/*  4226 */           String hr = this.jLabel22.getText();
/*  4227 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  4228 */           JOptionPane.showMessageDialog(null, icon, "GOLF CART 4 LUGARES - (18 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  4231 */           Document documentoPDF = new Document();
/*       */           
/*  4233 */           Date dia = new Date();
/*  4234 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  4235 */           String dataDia = formatar1.format(dia);
/*       */           
/*  4237 */           Date mes = new Date();
/*  4238 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  4239 */           String dataMes = formatar2.format(mes);
/*       */           
/*  4241 */           Date ano = new Date();
/*  4242 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  4243 */           String dataAno = formatar3.format(ano);
/*       */           
/*  4245 */           Date hora = new Date();
/*  4246 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  4247 */           String horarioLoc = formata.format(hora);
/*       */           
/*  4249 */           String dT = this.jLabel21.getText();
/*  4250 */           String valor = Valor.getText();
/*  4251 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  4252 */           String locador = Visitante.getText();
/*  4253 */           String Pontilhado = ".............................................................................";
/*       */           
/*  4255 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_CART4L18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  4260 */           documentoPDF.open();
/*       */           
/*  4262 */           Font myfont = new Font();
/*  4263 */           myfont.setStyle(0);
/*  4264 */           myfont.setSize(9.0F);
/*       */           
/*  4266 */           Font myfont1 = new Font();
/*  4267 */           myfont1.setStyle(1);
/*  4268 */           myfont1.setSize(11.0F);
/*       */           
/*  4270 */           Font myfont2 = new Font();
/*  4271 */           myfont2.setStyle(0);
/*  4272 */           myfont2.setSize(9.0F);
/*       */           
/*  4274 */           Font myfont3 = new Font();
/*  4275 */           myfont3.setStyle(1);
/*  4276 */           myfont3.setColor(204, 89, 51);
/*  4277 */           myfont3.setSize(9.0F);
/*       */           
/*  4279 */           Font myfont4 = new Font();
/*  4280 */           myfont4.setStyle(1);
/*  4281 */           myfont4.setSize(14.0F);
/*       */           
/*  4283 */           Font myfont5 = new Font();
/*  4284 */           myfont5.setStyle(0);
/*  4285 */           myfont5.setSize(11.0F);
/*       */           
/*  4287 */           Font myfont6 = new Font();
/*  4288 */           myfont6.setStyle(1);
/*  4289 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  4292 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  4296 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCart4L18B.png");
/*  4297 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "desenhoTecnicoGolfCart4L.png");
/*  4298 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  4302 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  4303 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  4304 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  4306 */           documentoPDF.newPage();
/*       */           
/*  4308 */           PdfPTable tbl = new PdfPTable(1);
/*  4309 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  4311 */           imagem1.setAlignment(1);
/*       */           
/*  4313 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  4315 */           documentoPDF.add((Element)tbl);
/*       */           
/*  4317 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  4318 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  4319 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  4320 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  4321 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  4322 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4323 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4324 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4325 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4327 */           header0.setColspan(1);
/*  4328 */           header1.setColspan(1);
/*  4329 */           header2.setColspan(1);
/*  4330 */           header3.setColspan(1);
/*       */           
/*  4332 */           tbl1.setWidthPercentage(105.0F);
/*  4333 */           tbl1.addCell(header0);
/*  4334 */           tbl1.addCell(header1);
/*  4335 */           tbl1.addCell(header2);
/*  4336 */           tbl1.addCell(header3);
/*       */           
/*  4338 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  4340 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  4341 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  4342 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  4344 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4345 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4346 */           header16.setColspan(1);
/*  4347 */           header17.setColspan(1);
/*  4348 */           tbl2.setWidthPercentage(105.0F);
/*  4349 */           tbl2.addCell(header16);
/*  4350 */           tbl2.addCell(header17);
/*  4351 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  4353 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  4356 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  4357 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE GOLF CART "));
/*       */           
/*  4359 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4360 */           header7.setHorizontalAlignment(1);
/*       */           
/*  4362 */           header7.setColspan(1);
/*       */           
/*  4364 */           tbl3.setWidthPercentage(105.0F);
/*  4365 */           tbl3.addCell(header7);
/*       */           
/*  4367 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  4369 */           PdfPTable tbl4 = new PdfPTable(1);
/*  4370 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  4372 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  4374 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  4376 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  4378 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  4379 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do Golf Cart\n", myfont1));
/*  4380 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4381 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  4382 */           header46.setHorizontalAlignment(1);
/*  4383 */           header46.setColspan(1);
/*  4384 */           tbl10.setWidthPercentage(105.0F);
/*  4385 */           tbl10.addCell(header46);
/*  4386 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  4388 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  4389 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos Golf Carts nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  4390 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4391 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  4392 */           header47.setColspan(1);
/*  4393 */           tbl11.setWidthPercentage(105.0F);
/*  4394 */           tbl11.addCell(header47);
/*  4395 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  4397 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  4398 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O Golf Cart deverá ser devolvido nos estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  4399 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4400 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  4401 */           header48.setColspan(1);
/*  4402 */           tbl12.setWidthPercentage(105.0F);
/*  4403 */           tbl12.addCell(header48);
/*  4404 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  4406 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  4407 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do Golf Cart, inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do veículo.", myfont));
/*  4408 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4409 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  4410 */           header49.setColspan(1);
/*  4411 */           tbl13.setWidthPercentage(105.0F);
/*  4412 */           tbl13.addCell(header49);
/*  4413 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  4415 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  4418 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  4419 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do Golf Cart.", myfont));
/*  4420 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  4421 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  4423 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4424 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4425 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4426 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  4427 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  4428 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  4429 */           header50.setHorizontalAlignment(1);
/*  4430 */           header51.setHorizontalAlignment(1);
/*  4431 */           header52.setHorizontalAlignment(1);
/*  4432 */           header50.setColspan(1);
/*  4433 */           header51.setColspan(1);
/*  4434 */           header52.setColspan(1);
/*  4435 */           tbl14.setWidthPercentage(105.0F);
/*  4436 */           tbl14.addCell(header50);
/*  4437 */           tbl14.addCell(header51);
/*  4438 */           tbl14.addCell(header52);
/*  4439 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  4441 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  4444 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  4445 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Locatário : " + locador + "  " + tipoDeDocumento + " - " + Cpf + "   Nº Recibo " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  4446 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4447 */           header53.setHorizontalAlignment(1);
/*  4448 */           header53.setColspan(1);
/*       */           
/*  4450 */           tbl15.setWidthPercentage(105.0F);
/*  4451 */           tbl15.addCell(header53);
/*       */           
/*  4453 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  4455 */           PdfPTable tbl6 = new PdfPTable(2);
/*  4456 */           tbl6.setWidthPercentage(105.0F);
/*  4457 */           imagem1.setAlignment(1);
/*       */           
/*  4459 */           documentoPDF.add((Element)imagem1);
/*  4460 */           documentoPDF.add((Element)tbl6);
/*  4461 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  4462 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  4463 */           header30.setHorizontalAlignment(1);
/*  4464 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4465 */           header30.setColspan(1);
/*       */           
/*  4467 */           tbl20.setWidthPercentage(105.0F);
/*  4468 */           tbl20.addCell(header30);
/*       */           
/*  4470 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  4472 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  4473 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  4474 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  4475 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  4476 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  4477 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4478 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4479 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4480 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4482 */           header20.setColspan(1);
/*  4483 */           header21.setColspan(1);
/*  4484 */           header22.setColspan(1);
/*  4485 */           header23.setColspan(1);
/*       */           
/*  4487 */           tbl7.setWidthPercentage(105.0F);
/*  4488 */           tbl7.addCell(header20);
/*  4489 */           tbl7.addCell(header21);
/*  4490 */           tbl7.addCell(header22);
/*  4491 */           tbl7.addCell(header23);
/*       */           
/*  4493 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  4495 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  4496 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  4497 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*  4498 */           PdfPCell header26 = new PdfPCell((Phrase)new Paragraph("   Documento : " + tipoDeDocumento, myfont));
/*  4499 */           PdfPCell header27 = new PdfPCell((Phrase)new Paragraph("   Nº documento : " + Cpf, myfont));
/*       */           
/*  4501 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4502 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4503 */           header26.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4504 */           header27.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4506 */           header24.setColspan(1);
/*  4507 */           header25.setColspan(1);
/*  4508 */           header26.setColspan(1);
/*  4509 */           header27.setColspan(1);
/*       */           
/*  4511 */           tbl8.setWidthPercentage(105.0F);
/*  4512 */           tbl8.addCell(header24);
/*  4513 */           tbl8.addCell(header25);
/*  4514 */           tbl8.addCell(header26);
/*  4515 */           tbl8.addCell(header27);
/*       */           
/*  4517 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  4519 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  4522 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  4523 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  4524 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  4526 */           header28.setHorizontalAlignment(1);
/*  4527 */           header29.setHorizontalAlignment(1);
/*  4528 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4529 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4531 */           header28.setColspan(1);
/*  4532 */           header29.setColspan(1);
/*       */           
/*  4534 */           tbl9.setWidthPercentage(105.0F);
/*  4535 */           tbl9.addCell(header28);
/*  4536 */           tbl9.addCell(header29);
/*  4537 */           documentoPDF.add((Element)tbl9);
/*  4538 */           documentoPDF.close();
/*       */           
/*  4540 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_CART4L18B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  4545 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  4548 */       } catch (SQLException e) {
/*       */         
/*  4550 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void scooter9B() throws SQLException, DocumentException, IOException {
/*  4559 */     String caminhoImagens = this.lblCamImg.getText();
/*  4560 */     String valorScooter9B = this.lblScooter9b.getText();
/*       */     
/*  4562 */     ImageIcon icon = new ImageIcon(caminhoImagens + "scooterJoptinPane9B.jpg");
/*       */     
/*  4564 */     JTextField Valor = new JTextField(valorScooter9B);
/*  4565 */     JTextField Visitante = new JTextField("Visitante");
/*  4566 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  4568 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4574 */     JComboBox<String> doc = new JComboBox<>(documento);
/*  4575 */     doc.setSelectedIndex(0);
/*  4576 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/*  4578 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/*  4580 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/*  4582 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/*  4584 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, NdocDoc, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  4588 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "SCOOTER ELÉTRICA - (9 BURACOS)", 2);
/*       */     
/*  4590 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4596 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  4597 */     pg.setSelectedIndex(0);
/*  4598 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  4601 */     String formaDePagamento = selpg.toString();
/*  4602 */     String veiculo = "SCOOTER ELÉTRICA";
/*  4603 */     String percurso = "(NOVE) 9 BURACOS";
/*  4604 */     String observacao = Observacao.getText();
/*       */     
/*  4606 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  4608 */     Random N2 = new Random();
/*  4609 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  4611 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  4613 */     if (Visitante.getText().isEmpty()) {
/*  4614 */       JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/*  4615 */       scooter9B();
/*  4616 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  4619 */     if (Cpf.isEmpty()) {
/*  4620 */       JOptionPane.showMessageDialog(null, "Informe o Nº de documento", "Erro no lançamento", 0);
/*  4621 */       scooter9B();
/*  4622 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  4625 */     if (option == 0) {
/*       */       
/*  4627 */       String sql = "INSERT INTO veiculos_eletricos (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,N_RECIBO ,DATA,HORA,OBSERVACAO) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/*  4630 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  4632 */         this.pst.setString(1, veiculo);
/*  4633 */         this.pst.setString(2, percurso);
/*  4634 */         this.pst.setString(3, Valor.getText());
/*  4635 */         this.pst.setString(4, formaDePagamento);
/*  4636 */         this.pst.setString(5, Visitante.getText());
/*  4637 */         this.pst.setString(6, tipoDeDocumento);
/*  4638 */         this.pst.setString(7, Cpf);
/*  4639 */         this.pst.setString(8, "" + Nrecibo);
/*  4640 */         this.pst.setString(9, this.jLabel21.getText());
/*  4641 */         this.pst.setString(10, this.jLabel22.getText());
/*  4642 */         this.pst.setString(11, Observacao.getText());
/*  4643 */         int resultado = this.pst.executeUpdate();
/*  4644 */         if (resultado == 1)
/*       */         {
/*  4646 */           String dt = this.jLabel21.getText();
/*  4647 */           String hr = this.jLabel22.getText();
/*  4648 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  4649 */           JOptionPane.showMessageDialog(null, icon, "SCOOTER ELÉTRICA - (9 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  4652 */           Document documentoPDF = new Document();
/*       */           
/*  4654 */           Date dia = new Date();
/*  4655 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  4656 */           String dataDia = formatar1.format(dia);
/*       */           
/*  4658 */           Date mes = new Date();
/*  4659 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  4660 */           String dataMes = formatar2.format(mes);
/*       */           
/*  4662 */           Date ano = new Date();
/*  4663 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  4664 */           String dataAno = formatar3.format(ano);
/*       */           
/*  4666 */           Date hora = new Date();
/*  4667 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  4668 */           String horarioLoc = formata.format(hora);
/*       */           
/*  4670 */           String dT = this.jLabel21.getText();
/*  4671 */           String valor = Valor.getText();
/*  4672 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  4673 */           String locador = Visitante.getText();
/*  4674 */           String Pontilhado = ".............................................................................";
/*       */           
/*  4676 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SCOOTER9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  4681 */           documentoPDF.open();
/*       */           
/*  4683 */           Font myfont = new Font();
/*  4684 */           myfont.setStyle(0);
/*  4685 */           myfont.setSize(9.0F);
/*       */           
/*  4687 */           Font myfont1 = new Font();
/*  4688 */           myfont1.setStyle(1);
/*  4689 */           myfont1.setSize(11.0F);
/*       */           
/*  4691 */           Font myfont2 = new Font();
/*  4692 */           myfont2.setStyle(0);
/*  4693 */           myfont2.setSize(9.0F);
/*       */           
/*  4695 */           Font myfont3 = new Font();
/*  4696 */           myfont3.setStyle(1);
/*  4697 */           myfont3.setColor(204, 89, 51);
/*  4698 */           myfont3.setSize(9.0F);
/*       */           
/*  4700 */           Font myfont4 = new Font();
/*  4701 */           myfont4.setStyle(1);
/*  4702 */           myfont4.setSize(14.0F);
/*       */           
/*  4704 */           Font myfont5 = new Font();
/*  4705 */           myfont5.setStyle(0);
/*  4706 */           myfont5.setSize(11.0F);
/*       */           
/*  4708 */           Font myfont6 = new Font();
/*  4709 */           myfont6.setStyle(1);
/*  4710 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  4713 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  4717 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCartScooter9B.png");
/*  4718 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "scooterImgTermo.png");
/*  4719 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  4723 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  4724 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  4725 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  4727 */           documentoPDF.newPage();
/*       */           
/*  4729 */           PdfPTable tbl = new PdfPTable(1);
/*  4730 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  4732 */           imagem1.setAlignment(1);
/*       */           
/*  4734 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  4736 */           documentoPDF.add((Element)tbl);
/*       */           
/*  4738 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  4739 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  4740 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  4741 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  4742 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  4743 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4744 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4745 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4746 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4748 */           header0.setColspan(1);
/*  4749 */           header1.setColspan(1);
/*  4750 */           header2.setColspan(1);
/*  4751 */           header3.setColspan(1);
/*       */           
/*  4753 */           tbl1.setWidthPercentage(105.0F);
/*  4754 */           tbl1.addCell(header0);
/*  4755 */           tbl1.addCell(header1);
/*  4756 */           tbl1.addCell(header2);
/*  4757 */           tbl1.addCell(header3);
/*       */           
/*  4759 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  4761 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  4762 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  4763 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  4765 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4766 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4768 */           header16.setColspan(1);
/*  4769 */           header17.setColspan(1);
/*       */           
/*  4771 */           tbl2.setWidthPercentage(105.0F);
/*  4772 */           tbl2.addCell(header16);
/*  4773 */           tbl2.addCell(header17);
/*       */           
/*  4775 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  4777 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  4780 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  4781 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE SCOOTER ELÉTRICA "));
/*       */           
/*  4783 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4784 */           header7.setHorizontalAlignment(1);
/*       */           
/*  4786 */           header7.setColspan(1);
/*       */           
/*  4788 */           tbl3.setWidthPercentage(105.0F);
/*  4789 */           tbl3.addCell(header7);
/*       */           
/*  4791 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  4793 */           PdfPTable tbl4 = new PdfPTable(1);
/*  4794 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  4796 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  4798 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  4800 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  4802 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  4803 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do véiculo \n", myfont1));
/*  4804 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4805 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  4806 */           header46.setHorizontalAlignment(1);
/*  4807 */           header46.setColspan(1);
/*  4808 */           tbl10.setWidthPercentage(105.0F);
/*  4809 */           tbl10.addCell(header46);
/*  4810 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  4812 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  4813 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos meios de transporte nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  4814 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4815 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  4816 */           header47.setColspan(1);
/*  4817 */           tbl11.setWidthPercentage(105.0F);
/*  4818 */           tbl11.addCell(header47);
/*  4819 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  4821 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  4822 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O meio de transporte (Scooter elétrica) deverá ser devolvido no estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  4823 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4824 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  4825 */           header48.setColspan(1);
/*  4826 */           tbl12.setWidthPercentage(105.0F);
/*  4827 */           tbl12.addCell(header48);
/*  4828 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  4830 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  4831 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do veículo de transporte (Scooter elétrica), inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do meio de trasnporte.", myfont));
/*  4832 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4833 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  4834 */           header49.setColspan(1);
/*  4835 */           tbl13.setWidthPercentage(105.0F);
/*  4836 */           tbl13.addCell(header49);
/*  4837 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  4839 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  4842 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  4843 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do meio de transporte.", myfont));
/*  4844 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  4845 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  4847 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4848 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4849 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4850 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  4851 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  4852 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  4853 */           header50.setHorizontalAlignment(1);
/*  4854 */           header51.setHorizontalAlignment(1);
/*  4855 */           header52.setHorizontalAlignment(1);
/*  4856 */           header50.setColspan(1);
/*  4857 */           header51.setColspan(1);
/*  4858 */           header52.setColspan(1);
/*  4859 */           tbl14.setWidthPercentage(105.0F);
/*  4860 */           tbl14.addCell(header50);
/*  4861 */           tbl14.addCell(header51);
/*  4862 */           tbl14.addCell(header52);
/*  4863 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  4865 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  4868 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  4869 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Locatário : " + locador + "  " + tipoDeDocumento + " - " + Cpf + "   Nº Recibo " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  4870 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4871 */           header53.setHorizontalAlignment(1);
/*  4872 */           header53.setColspan(1);
/*       */           
/*  4874 */           tbl15.setWidthPercentage(105.0F);
/*  4875 */           tbl15.addCell(header53);
/*       */           
/*  4877 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  4879 */           PdfPTable tbl6 = new PdfPTable(2);
/*  4880 */           tbl6.setWidthPercentage(105.0F);
/*  4881 */           imagem1.setAlignment(1);
/*       */           
/*  4883 */           documentoPDF.add((Element)imagem1);
/*  4884 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  4886 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  4887 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  4888 */           header30.setHorizontalAlignment(1);
/*  4889 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  4890 */           header30.setColspan(1);
/*       */           
/*  4892 */           tbl20.setWidthPercentage(105.0F);
/*  4893 */           tbl20.addCell(header30);
/*       */           
/*  4895 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  4897 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  4898 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  4899 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  4900 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  4901 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  4902 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4903 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4904 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4905 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4907 */           header20.setColspan(1);
/*  4908 */           header21.setColspan(1);
/*  4909 */           header22.setColspan(1);
/*  4910 */           header23.setColspan(1);
/*       */           
/*  4912 */           tbl7.setWidthPercentage(105.0F);
/*  4913 */           tbl7.addCell(header20);
/*  4914 */           tbl7.addCell(header21);
/*  4915 */           tbl7.addCell(header22);
/*  4916 */           tbl7.addCell(header23);
/*       */           
/*  4918 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  4920 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  4921 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  4922 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*  4923 */           PdfPCell header26 = new PdfPCell((Phrase)new Paragraph("   Documento : " + tipoDeDocumento, myfont));
/*  4924 */           PdfPCell header27 = new PdfPCell((Phrase)new Paragraph("   Nº documento : " + Cpf, myfont));
/*       */           
/*  4926 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4927 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4928 */           header26.setBackgroundColor(new BaseColor(232, 232, 232));
/*  4929 */           header27.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4931 */           header24.setColspan(1);
/*  4932 */           header25.setColspan(1);
/*  4933 */           header26.setColspan(1);
/*  4934 */           header27.setColspan(1);
/*       */           
/*  4936 */           tbl8.setWidthPercentage(105.0F);
/*  4937 */           tbl8.addCell(header24);
/*  4938 */           tbl8.addCell(header25);
/*  4939 */           tbl8.addCell(header26);
/*  4940 */           tbl8.addCell(header27);
/*       */           
/*  4942 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  4944 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  4947 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  4948 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  4949 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  4951 */           header28.setHorizontalAlignment(1);
/*  4952 */           header29.setHorizontalAlignment(1);
/*  4953 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  4954 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  4956 */           header28.setColspan(1);
/*  4957 */           header29.setColspan(1);
/*       */           
/*  4959 */           tbl9.setWidthPercentage(105.0F);
/*  4960 */           tbl9.addCell(header28);
/*  4961 */           tbl9.addCell(header29);
/*  4962 */           documentoPDF.add((Element)tbl9);
/*  4963 */           documentoPDF.close();
/*       */           
/*  4965 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SCOOTER9B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  4970 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  4973 */       } catch (SQLException e) {
/*       */         
/*  4975 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void scooter18B() throws SQLException, DocumentException, IOException {
/*  4984 */     String caminhoImagens = this.lblCamImg.getText();
/*  4985 */     String valorScooter18B = this.lblScooter18b.getText();
/*       */     
/*  4987 */     ImageIcon icon = new ImageIcon(caminhoImagens + "scooterJoptinPane18B.jpg");
/*       */     
/*  4989 */     JTextField Valor = new JTextField(valorScooter18B);
/*  4990 */     JTextField Visitante = new JTextField("Visitante");
/*  4991 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  4993 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  4999 */     JComboBox<String> doc = new JComboBox<>(documento);
/*  5000 */     doc.setSelectedIndex(0);
/*  5001 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/*  5003 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/*  5005 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/*  5007 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/*  5009 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, NdocDoc, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  5013 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "SCOOTER ELÉTRICA - (18 BURACOS)", 2);
/*       */     
/*  5015 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5021 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  5022 */     pg.setSelectedIndex(0);
/*  5023 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  5026 */     String formaDePagamento = selpg.toString();
/*  5027 */     String veiculo = "SCOOTER ELÉTRICA";
/*  5028 */     String percurso = "(DEZOITO) 18 BURACOS";
/*  5029 */     String observacao = Observacao.getText();
/*       */     
/*  5031 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  5033 */     Random N2 = new Random();
/*  5034 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  5036 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  5038 */     if (Visitante.getText().isEmpty()) {
/*  5039 */       JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/*  5040 */       scooter18B();
/*  5041 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  5044 */     if (Cpf.isEmpty()) {
/*  5045 */       JOptionPane.showMessageDialog(null, "Informe o Nº de documento", "Erro no lançamento", 0);
/*  5046 */       scooter18B();
/*  5047 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  5050 */     if (option == 0) {
/*       */       
/*  5052 */       String sql = "INSERT INTO veiculos_eletricos (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,N_RECIBO ,DATA,HORA,OBSERVACAO) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/*  5055 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  5057 */         this.pst.setString(1, veiculo);
/*  5058 */         this.pst.setString(2, percurso);
/*  5059 */         this.pst.setString(3, Valor.getText());
/*  5060 */         this.pst.setString(4, formaDePagamento);
/*  5061 */         this.pst.setString(5, Visitante.getText());
/*  5062 */         this.pst.setString(6, tipoDeDocumento);
/*  5063 */         this.pst.setString(7, Cpf);
/*  5064 */         this.pst.setString(8, "" + Nrecibo);
/*  5065 */         this.pst.setString(9, this.jLabel21.getText());
/*  5066 */         this.pst.setString(10, this.jLabel22.getText());
/*  5067 */         this.pst.setString(11, Observacao.getText());
/*       */         
/*  5069 */         int resultado = this.pst.executeUpdate();
/*  5070 */         if (resultado == 1)
/*       */         {
/*  5072 */           String dt = this.jLabel21.getText();
/*  5073 */           String hr = this.jLabel22.getText();
/*  5074 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  5075 */           JOptionPane.showMessageDialog(null, icon, "SCOOTER ELÉTRICA - (18 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  5078 */           Document documentoPDF = new Document();
/*       */           
/*  5080 */           Date dia = new Date();
/*  5081 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  5082 */           String dataDia = formatar1.format(dia);
/*       */           
/*  5084 */           Date mes = new Date();
/*  5085 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  5086 */           String dataMes = formatar2.format(mes);
/*       */           
/*  5088 */           Date ano = new Date();
/*  5089 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  5090 */           String dataAno = formatar3.format(ano);
/*       */           
/*  5092 */           Date hora = new Date();
/*  5093 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  5094 */           String horarioLoc = formata.format(hora);
/*       */           
/*  5096 */           String dT = this.jLabel21.getText();
/*  5097 */           String valor = Valor.getText();
/*  5098 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  5099 */           String locador = Visitante.getText();
/*  5100 */           String Pontilhado = ".............................................................................";
/*       */           
/*  5102 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SCOOTER18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  5107 */           documentoPDF.open();
/*       */           
/*  5109 */           Font myfont = new Font();
/*  5110 */           myfont.setStyle(0);
/*  5111 */           myfont.setSize(9.0F);
/*       */           
/*  5113 */           Font myfont1 = new Font();
/*  5114 */           myfont1.setStyle(1);
/*  5115 */           myfont1.setSize(11.0F);
/*       */           
/*  5117 */           Font myfont2 = new Font();
/*  5118 */           myfont2.setStyle(0);
/*  5119 */           myfont2.setSize(9.0F);
/*       */           
/*  5121 */           Font myfont3 = new Font();
/*  5122 */           myfont3.setStyle(1);
/*  5123 */           myfont3.setColor(204, 89, 51);
/*  5124 */           myfont3.setSize(9.0F);
/*       */           
/*  5126 */           Font myfont4 = new Font();
/*  5127 */           myfont4.setStyle(1);
/*  5128 */           myfont4.setSize(14.0F);
/*       */           
/*  5130 */           Font myfont5 = new Font();
/*  5131 */           myfont5.setStyle(0);
/*  5132 */           myfont5.setSize(11.0F);
/*       */           
/*  5134 */           Font myfont6 = new Font();
/*  5135 */           myfont6.setStyle(1);
/*  5136 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  5139 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  5143 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCartScooter18B.png");
/*  5144 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "scooterImgTermo.png");
/*  5145 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  5149 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  5150 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  5151 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  5153 */           documentoPDF.newPage();
/*       */           
/*  5155 */           PdfPTable tbl = new PdfPTable(1);
/*  5156 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  5158 */           imagem1.setAlignment(1);
/*       */           
/*  5160 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  5162 */           documentoPDF.add((Element)tbl);
/*       */           
/*  5164 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  5165 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  5166 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  5167 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  5168 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  5169 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5170 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5171 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5172 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  5174 */           header0.setColspan(1);
/*  5175 */           header1.setColspan(1);
/*  5176 */           header2.setColspan(1);
/*  5177 */           header3.setColspan(1);
/*       */           
/*  5179 */           tbl1.setWidthPercentage(105.0F);
/*  5180 */           tbl1.addCell(header0);
/*  5181 */           tbl1.addCell(header1);
/*  5182 */           tbl1.addCell(header2);
/*  5183 */           tbl1.addCell(header3);
/*       */           
/*  5185 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  5187 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  5188 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  5189 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  5191 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5192 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  5194 */           header16.setColspan(1);
/*  5195 */           header17.setColspan(1);
/*       */           
/*  5197 */           tbl2.setWidthPercentage(105.0F);
/*  5198 */           tbl2.addCell(header16);
/*  5199 */           tbl2.addCell(header17);
/*       */           
/*  5201 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  5203 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  5206 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  5207 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE SCOOTER ELÉTRICA "));
/*       */           
/*  5209 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5210 */           header7.setHorizontalAlignment(1);
/*       */           
/*  5212 */           header7.setColspan(1);
/*       */           
/*  5214 */           tbl3.setWidthPercentage(105.0F);
/*  5215 */           tbl3.addCell(header7);
/*       */           
/*  5217 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  5219 */           PdfPTable tbl4 = new PdfPTable(1);
/*  5220 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  5222 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  5224 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  5226 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  5228 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  5229 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do véiculo \n", myfont1));
/*  5230 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5231 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  5232 */           header46.setHorizontalAlignment(1);
/*  5233 */           header46.setColspan(1);
/*  5234 */           tbl10.setWidthPercentage(105.0F);
/*  5235 */           tbl10.addCell(header46);
/*  5236 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  5238 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  5239 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos meios de transporte nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  5240 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5241 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  5242 */           header47.setColspan(1);
/*  5243 */           tbl11.setWidthPercentage(105.0F);
/*  5244 */           tbl11.addCell(header47);
/*  5245 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  5247 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  5248 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O meio de transporte (Scooter elétrica) deverá ser devolvido no estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  5249 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5250 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  5251 */           header48.setColspan(1);
/*  5252 */           tbl12.setWidthPercentage(105.0F);
/*  5253 */           tbl12.addCell(header48);
/*  5254 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  5256 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  5257 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do veículo de transporte (Scooter elétrica), inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do meio de trasnporte.", myfont));
/*  5258 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5259 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  5260 */           header49.setColspan(1);
/*  5261 */           tbl13.setWidthPercentage(105.0F);
/*  5262 */           tbl13.addCell(header49);
/*  5263 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  5265 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  5268 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  5269 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do meio de transporte.", myfont));
/*  5270 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  5271 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  5273 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5274 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5275 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5276 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  5277 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  5278 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  5279 */           header50.setHorizontalAlignment(1);
/*  5280 */           header51.setHorizontalAlignment(1);
/*  5281 */           header52.setHorizontalAlignment(1);
/*  5282 */           header50.setColspan(1);
/*  5283 */           header51.setColspan(1);
/*  5284 */           header52.setColspan(1);
/*  5285 */           tbl14.setWidthPercentage(105.0F);
/*  5286 */           tbl14.addCell(header50);
/*  5287 */           tbl14.addCell(header51);
/*  5288 */           tbl14.addCell(header52);
/*  5289 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  5291 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  5294 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  5295 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Locatário : " + locador + "  " + tipoDeDocumento + " - " + Cpf + "   Nº Recibo " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  5296 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5297 */           header53.setHorizontalAlignment(1);
/*  5298 */           header53.setColspan(1);
/*       */           
/*  5300 */           tbl15.setWidthPercentage(105.0F);
/*  5301 */           tbl15.addCell(header53);
/*       */           
/*  5303 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  5305 */           PdfPTable tbl6 = new PdfPTable(2);
/*  5306 */           tbl6.setWidthPercentage(105.0F);
/*  5307 */           imagem1.setAlignment(1);
/*       */           
/*  5309 */           documentoPDF.add((Element)imagem1);
/*  5310 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  5312 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  5313 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  5314 */           header30.setHorizontalAlignment(1);
/*  5315 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5316 */           header30.setColspan(1);
/*       */           
/*  5318 */           tbl20.setWidthPercentage(105.0F);
/*  5319 */           tbl20.addCell(header30);
/*       */           
/*  5321 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  5323 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  5324 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  5325 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  5326 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  5327 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  5328 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5329 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5330 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5331 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  5333 */           header20.setColspan(1);
/*  5334 */           header21.setColspan(1);
/*  5335 */           header22.setColspan(1);
/*  5336 */           header23.setColspan(1);
/*       */           
/*  5338 */           tbl7.setWidthPercentage(105.0F);
/*  5339 */           tbl7.addCell(header20);
/*  5340 */           tbl7.addCell(header21);
/*  5341 */           tbl7.addCell(header22);
/*  5342 */           tbl7.addCell(header23);
/*       */           
/*  5344 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  5346 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  5347 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  5348 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*  5349 */           PdfPCell header26 = new PdfPCell((Phrase)new Paragraph("   Documento : " + tipoDeDocumento, myfont));
/*  5350 */           PdfPCell header27 = new PdfPCell((Phrase)new Paragraph("   Nº documento : " + Cpf, myfont));
/*       */           
/*  5352 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5353 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5354 */           header26.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5355 */           header27.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  5357 */           header24.setColspan(1);
/*  5358 */           header25.setColspan(1);
/*  5359 */           header26.setColspan(1);
/*  5360 */           header27.setColspan(1);
/*       */           
/*  5362 */           tbl8.setWidthPercentage(105.0F);
/*  5363 */           tbl8.addCell(header24);
/*  5364 */           tbl8.addCell(header25);
/*  5365 */           tbl8.addCell(header26);
/*  5366 */           tbl8.addCell(header27);
/*       */           
/*  5368 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  5370 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  5373 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  5374 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  5375 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  5377 */           header28.setHorizontalAlignment(1);
/*  5378 */           header29.setHorizontalAlignment(1);
/*  5379 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5380 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  5382 */           header28.setColspan(1);
/*  5383 */           header29.setColspan(1);
/*       */           
/*  5385 */           tbl9.setWidthPercentage(105.0F);
/*  5386 */           tbl9.addCell(header28);
/*  5387 */           tbl9.addCell(header29);
/*  5388 */           documentoPDF.add((Element)tbl9);
/*  5389 */           documentoPDF.close();
/*       */           
/*  5391 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SCOOTER18B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  5396 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  5399 */       } catch (SQLException e) {
/*       */         
/*  5401 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void triciclo9B() throws SQLException, DocumentException, IOException {
/*  5411 */     String caminhoImagens = this.lblCamImg.getText();
/*  5412 */     String valorTriciclo9B = this.lblTriciclo9b.getText();
/*       */     
/*  5414 */     ImageIcon icon = new ImageIcon(caminhoImagens + "tricicloJoptinPane9B.jpg");
/*       */     
/*  5416 */     JTextField Valor = new JTextField(valorTriciclo9B);
/*  5417 */     JTextField Visitante = new JTextField("Visitante");
/*  5418 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  5420 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5426 */     JComboBox<String> doc = new JComboBox<>(documento);
/*  5427 */     doc.setSelectedIndex(0);
/*  5428 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/*  5430 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/*  5432 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/*  5434 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/*  5436 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, NdocDoc, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  5440 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "TRICICLO ELÉTRICO - (9 BURACOS)", 2);
/*       */     
/*  5442 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5448 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  5449 */     pg.setSelectedIndex(0);
/*  5450 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  5453 */     String formaDePagamento = selpg.toString();
/*  5454 */     String veiculo = "TRICICLO ELÉTRICO";
/*  5455 */     String percurso = "(NOVE) 9 BURACOS";
/*  5456 */     String observacao = Observacao.getText();
/*       */     
/*  5458 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  5460 */     Random N2 = new Random();
/*  5461 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  5463 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  5465 */     if (Visitante.getText().isEmpty()) {
/*  5466 */       JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/*  5467 */       triciclo9B();
/*  5468 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  5471 */     if (Cpf.isEmpty()) {
/*  5472 */       JOptionPane.showMessageDialog(null, "Informe o Nº de documento", "Erro no lançamento", 0);
/*  5473 */       triciclo9B();
/*  5474 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  5477 */     if (option == 0) {
/*       */       
/*  5479 */       String sql = "INSERT INTO veiculos_eletricos (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,N_RECIBO ,DATA,HORA,OBSERVACAO) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/*  5482 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  5484 */         this.pst.setString(1, veiculo);
/*  5485 */         this.pst.setString(2, percurso);
/*  5486 */         this.pst.setString(3, Valor.getText());
/*  5487 */         this.pst.setString(4, formaDePagamento);
/*  5488 */         this.pst.setString(5, Visitante.getText());
/*  5489 */         this.pst.setString(6, tipoDeDocumento);
/*  5490 */         this.pst.setString(7, Cpf);
/*  5491 */         this.pst.setString(8, "" + Nrecibo);
/*  5492 */         this.pst.setString(9, this.jLabel21.getText());
/*  5493 */         this.pst.setString(10, this.jLabel22.getText());
/*  5494 */         this.pst.setString(11, Observacao.getText());
/*       */         
/*  5496 */         int resultado = this.pst.executeUpdate();
/*  5497 */         if (resultado == 1)
/*       */         {
/*  5499 */           String dt = this.jLabel21.getText();
/*  5500 */           String hr = this.jLabel22.getText();
/*  5501 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  5502 */           JOptionPane.showMessageDialog(null, icon, "TRICICLO ELÉTRICO - (9 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  5505 */           Document documentoPDF = new Document();
/*       */           
/*  5507 */           Date dia = new Date();
/*  5508 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  5509 */           String dataDia = formatar1.format(dia);
/*       */           
/*  5511 */           Date mes = new Date();
/*  5512 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  5513 */           String dataMes = formatar2.format(mes);
/*       */           
/*  5515 */           Date ano = new Date();
/*  5516 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  5517 */           String dataAno = formatar3.format(ano);
/*       */           
/*  5519 */           Date hora = new Date();
/*  5520 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  5521 */           String horarioLoc = formata.format(hora);
/*       */           
/*  5523 */           String dT = this.jLabel21.getText();
/*  5524 */           String valor = Valor.getText();
/*  5525 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  5526 */           String locador = Visitante.getText();
/*  5527 */           String Pontilhado = ".............................................................................";
/*       */           
/*  5529 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_TRICICLO9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  5534 */           documentoPDF.open();
/*       */           
/*  5536 */           Font myfont = new Font();
/*  5537 */           myfont.setStyle(0);
/*  5538 */           myfont.setSize(9.0F);
/*       */           
/*  5540 */           Font myfont1 = new Font();
/*  5541 */           myfont1.setStyle(1);
/*  5542 */           myfont1.setSize(11.0F);
/*       */           
/*  5544 */           Font myfont2 = new Font();
/*  5545 */           myfont2.setStyle(0);
/*  5546 */           myfont2.setSize(9.0F);
/*       */           
/*  5548 */           Font myfont3 = new Font();
/*  5549 */           myfont3.setStyle(1);
/*  5550 */           myfont3.setColor(204, 89, 51);
/*  5551 */           myfont3.setSize(9.0F);
/*       */           
/*  5553 */           Font myfont4 = new Font();
/*  5554 */           myfont4.setStyle(1);
/*  5555 */           myfont4.setSize(14.0F);
/*       */           
/*  5557 */           Font myfont5 = new Font();
/*  5558 */           myfont5.setStyle(0);
/*  5559 */           myfont5.setSize(11.0F);
/*       */           
/*  5561 */           Font myfont6 = new Font();
/*  5562 */           myfont6.setStyle(1);
/*  5563 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  5566 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  5570 */           Image imagem1 = Image.getInstance(caminhoImagens + "recibotriciclo9B.png");
/*  5571 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "tricicloTermo.png");
/*  5572 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  5576 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  5577 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  5578 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  5580 */           documentoPDF.newPage();
/*       */           
/*  5582 */           PdfPTable tbl = new PdfPTable(1);
/*  5583 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  5585 */           imagem1.setAlignment(1);
/*       */           
/*  5587 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  5589 */           documentoPDF.add((Element)tbl);
/*       */           
/*  5591 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  5592 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  5593 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  5594 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  5595 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  5596 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5597 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5598 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5599 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  5601 */           header0.setColspan(1);
/*  5602 */           header1.setColspan(1);
/*  5603 */           header2.setColspan(1);
/*  5604 */           header3.setColspan(1);
/*       */           
/*  5606 */           tbl1.setWidthPercentage(105.0F);
/*  5607 */           tbl1.addCell(header0);
/*  5608 */           tbl1.addCell(header1);
/*  5609 */           tbl1.addCell(header2);
/*  5610 */           tbl1.addCell(header3);
/*       */           
/*  5612 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  5614 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  5615 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  5616 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  5618 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5619 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  5621 */           header16.setColspan(1);
/*  5622 */           header17.setColspan(1);
/*       */           
/*  5624 */           tbl2.setWidthPercentage(105.0F);
/*  5625 */           tbl2.addCell(header16);
/*  5626 */           tbl2.addCell(header17);
/*       */           
/*  5628 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  5630 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  5633 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  5634 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE TRICICLO ELÉTRICO "));
/*       */           
/*  5636 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5637 */           header7.setHorizontalAlignment(1);
/*       */           
/*  5639 */           header7.setColspan(1);
/*       */           
/*  5641 */           tbl3.setWidthPercentage(105.0F);
/*  5642 */           tbl3.addCell(header7);
/*       */           
/*  5644 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  5646 */           PdfPTable tbl4 = new PdfPTable(1);
/*  5647 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  5649 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  5651 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  5653 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  5655 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  5656 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do véiculo \n", myfont1));
/*  5657 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5658 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  5659 */           header46.setHorizontalAlignment(1);
/*  5660 */           header46.setColspan(1);
/*  5661 */           tbl10.setWidthPercentage(105.0F);
/*  5662 */           tbl10.addCell(header46);
/*  5663 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  5665 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  5666 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos meios de transporte nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  5667 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5668 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  5669 */           header47.setColspan(1);
/*  5670 */           tbl11.setWidthPercentage(105.0F);
/*  5671 */           tbl11.addCell(header47);
/*  5672 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  5674 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  5675 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O meio de transporte (Triciclo elétrico) deverá ser devolvido no estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  5676 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5677 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  5678 */           header48.setColspan(1);
/*  5679 */           tbl12.setWidthPercentage(105.0F);
/*  5680 */           tbl12.addCell(header48);
/*  5681 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  5683 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  5684 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do veículo de transporte (Triciclo elétrico), inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do meio de trasnporte.", myfont));
/*  5685 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5686 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  5687 */           header49.setColspan(1);
/*  5688 */           tbl13.setWidthPercentage(105.0F);
/*  5689 */           tbl13.addCell(header49);
/*  5690 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  5692 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  5695 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  5696 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do meio de transporte.", myfont));
/*  5697 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  5698 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  5700 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5701 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5702 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5703 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  5704 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  5705 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  5706 */           header50.setHorizontalAlignment(1);
/*  5707 */           header51.setHorizontalAlignment(1);
/*  5708 */           header52.setHorizontalAlignment(1);
/*  5709 */           header50.setColspan(1);
/*  5710 */           header51.setColspan(1);
/*  5711 */           header52.setColspan(1);
/*  5712 */           tbl14.setWidthPercentage(105.0F);
/*  5713 */           tbl14.addCell(header50);
/*  5714 */           tbl14.addCell(header51);
/*  5715 */           tbl14.addCell(header52);
/*  5716 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  5718 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  5721 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  5722 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Locatário : " + locador + "  " + tipoDeDocumento + " - " + Cpf + "   Nº Recibo " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  5723 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5724 */           header53.setHorizontalAlignment(1);
/*  5725 */           header53.setColspan(1);
/*       */           
/*  5727 */           tbl15.setWidthPercentage(105.0F);
/*  5728 */           tbl15.addCell(header53);
/*       */           
/*  5730 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  5732 */           PdfPTable tbl6 = new PdfPTable(2);
/*  5733 */           tbl6.setWidthPercentage(105.0F);
/*  5734 */           imagem1.setAlignment(1);
/*       */           
/*  5736 */           documentoPDF.add((Element)imagem1);
/*  5737 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  5739 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  5740 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  5741 */           header30.setHorizontalAlignment(1);
/*  5742 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  5743 */           header30.setColspan(1);
/*       */           
/*  5745 */           tbl20.setWidthPercentage(105.0F);
/*  5746 */           tbl20.addCell(header30);
/*       */           
/*  5748 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  5750 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  5751 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  5752 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  5753 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  5754 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  5755 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5756 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5757 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5758 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  5760 */           header20.setColspan(1);
/*  5761 */           header21.setColspan(1);
/*  5762 */           header22.setColspan(1);
/*  5763 */           header23.setColspan(1);
/*       */           
/*  5765 */           tbl7.setWidthPercentage(105.0F);
/*  5766 */           tbl7.addCell(header20);
/*  5767 */           tbl7.addCell(header21);
/*  5768 */           tbl7.addCell(header22);
/*  5769 */           tbl7.addCell(header23);
/*       */           
/*  5771 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  5773 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  5774 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  5775 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*  5776 */           PdfPCell header26 = new PdfPCell((Phrase)new Paragraph("   Documento : " + tipoDeDocumento, myfont));
/*  5777 */           PdfPCell header27 = new PdfPCell((Phrase)new Paragraph("   Nº documento : " + Cpf, myfont));
/*       */           
/*  5779 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5780 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5781 */           header26.setBackgroundColor(new BaseColor(232, 232, 232));
/*  5782 */           header27.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  5784 */           header24.setColspan(1);
/*  5785 */           header25.setColspan(1);
/*  5786 */           header26.setColspan(1);
/*  5787 */           header27.setColspan(1);
/*       */           
/*  5789 */           tbl8.setWidthPercentage(105.0F);
/*  5790 */           tbl8.addCell(header24);
/*  5791 */           tbl8.addCell(header25);
/*  5792 */           tbl8.addCell(header26);
/*  5793 */           tbl8.addCell(header27);
/*       */           
/*  5795 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  5797 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  5800 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  5801 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  5802 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  5804 */           header28.setHorizontalAlignment(1);
/*  5805 */           header29.setHorizontalAlignment(1);
/*  5806 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  5807 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  5809 */           header28.setColspan(1);
/*  5810 */           header29.setColspan(1);
/*       */           
/*  5812 */           tbl9.setWidthPercentage(105.0F);
/*  5813 */           tbl9.addCell(header28);
/*  5814 */           tbl9.addCell(header29);
/*  5815 */           documentoPDF.add((Element)tbl9);
/*  5816 */           documentoPDF.close();
/*       */           
/*  5818 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_TRICICLO9B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  5823 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  5826 */       } catch (SQLException e) {
/*       */         
/*  5828 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void triciclo18B() throws SQLException, IOException, DocumentException {
/*  5838 */     String caminhoImagens = this.lblCamImg.getText();
/*  5839 */     String valorTriciclo18B = this.lblTriciclo18b.getText();
/*       */     
/*  5841 */     ImageIcon icon = new ImageIcon(caminhoImagens + "tricicloJoptinPane18B.jpg");
/*       */     
/*  5843 */     JTextField Valor = new JTextField(valorTriciclo18B);
/*  5844 */     JTextField Visitante = new JTextField("Visitante");
/*  5845 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  5847 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5853 */     JComboBox<String> doc = new JComboBox<>(documento);
/*  5854 */     doc.setSelectedIndex(0);
/*  5855 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/*  5857 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/*  5859 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/*  5861 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/*  5863 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, NdocDoc, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  5867 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "TRICICLO ELÉTRICO - (18 BURACOS)", 2);
/*       */     
/*  5869 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  5875 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  5876 */     pg.setSelectedIndex(0);
/*  5877 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  5880 */     String formaDePagamento = selpg.toString();
/*  5881 */     String veiculo = "TRICICLO ELÉTRICO";
/*  5882 */     String percurso = "(DEZOITO) 18 BURACOS";
/*  5883 */     String observacao = Observacao.getText();
/*       */     
/*  5885 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  5887 */     Random N2 = new Random();
/*  5888 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  5890 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  5892 */     if (Visitante.getText().isEmpty()) {
/*  5893 */       JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/*  5894 */       triciclo18B();
/*  5895 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  5898 */     if (Cpf.isEmpty()) {
/*  5899 */       JOptionPane.showMessageDialog(null, "Informe o Nº de documento", "Erro no lançamento", 0);
/*  5900 */       triciclo18B();
/*  5901 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  5904 */     if (option == 0) {
/*       */       
/*  5906 */       String sql = "INSERT INTO veiculos_eletricos (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,N_RECIBO ,DATA,HORA,OBSERVACAO) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/*  5909 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  5911 */         this.pst.setString(1, veiculo);
/*  5912 */         this.pst.setString(2, percurso);
/*  5913 */         this.pst.setString(3, Valor.getText());
/*  5914 */         this.pst.setString(4, formaDePagamento);
/*  5915 */         this.pst.setString(5, Visitante.getText());
/*  5916 */         this.pst.setString(6, tipoDeDocumento);
/*  5917 */         this.pst.setString(7, Cpf);
/*  5918 */         this.pst.setString(8, "" + Nrecibo);
/*  5919 */         this.pst.setString(9, this.jLabel21.getText());
/*  5920 */         this.pst.setString(10, this.jLabel22.getText());
/*  5921 */         this.pst.setString(11, Observacao.getText());
/*       */         
/*  5923 */         int resultado = this.pst.executeUpdate();
/*  5924 */         if (resultado == 1)
/*       */         {
/*  5926 */           String dt = this.jLabel21.getText();
/*  5927 */           String hr = this.jLabel22.getText();
/*  5928 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  5929 */           JOptionPane.showMessageDialog(null, icon, "TRICICLO ELÉTRICO - (18 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  5932 */           Document documentoPDF = new Document();
/*       */           
/*  5934 */           Date dia = new Date();
/*  5935 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  5936 */           String dataDia = formatar1.format(dia);
/*       */           
/*  5938 */           Date mes = new Date();
/*  5939 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  5940 */           String dataMes = formatar2.format(mes);
/*       */           
/*  5942 */           Date ano = new Date();
/*  5943 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  5944 */           String dataAno = formatar3.format(ano);
/*       */           
/*  5946 */           Date hora = new Date();
/*  5947 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  5948 */           String horarioLoc = formata.format(hora);
/*       */           
/*  5950 */           String dT = this.jLabel21.getText();
/*  5951 */           String valor = Valor.getText();
/*  5952 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  5953 */           String locador = Visitante.getText();
/*  5954 */           String Pontilhado = ".............................................................................";
/*       */           
/*  5956 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_TRICICLO18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  5961 */           documentoPDF.open();
/*       */           
/*  5963 */           Font myfont = new Font();
/*  5964 */           myfont.setStyle(0);
/*  5965 */           myfont.setSize(9.0F);
/*       */           
/*  5967 */           Font myfont1 = new Font();
/*  5968 */           myfont1.setStyle(1);
/*  5969 */           myfont1.setSize(11.0F);
/*       */           
/*  5971 */           Font myfont2 = new Font();
/*  5972 */           myfont2.setStyle(0);
/*  5973 */           myfont2.setSize(9.0F);
/*       */           
/*  5975 */           Font myfont3 = new Font();
/*  5976 */           myfont3.setStyle(1);
/*  5977 */           myfont3.setColor(204, 89, 51);
/*  5978 */           myfont3.setSize(9.0F);
/*       */           
/*  5980 */           Font myfont4 = new Font();
/*  5981 */           myfont4.setStyle(1);
/*  5982 */           myfont4.setSize(14.0F);
/*       */           
/*  5984 */           Font myfont5 = new Font();
/*  5985 */           myfont5.setStyle(0);
/*  5986 */           myfont5.setSize(11.0F);
/*       */           
/*  5988 */           Font myfont6 = new Font();
/*  5989 */           myfont6.setStyle(1);
/*  5990 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  5993 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  5997 */           Image imagem1 = Image.getInstance(caminhoImagens + "recibotriciclo18B.png");
/*  5998 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "tricicloTermo.png");
/*  5999 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  6003 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  6004 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  6005 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  6007 */           documentoPDF.newPage();
/*       */           
/*  6009 */           PdfPTable tbl = new PdfPTable(1);
/*  6010 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  6012 */           imagem1.setAlignment(1);
/*       */           
/*  6014 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  6016 */           documentoPDF.add((Element)tbl);
/*       */           
/*  6018 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6019 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  6020 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  6021 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  6022 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  6023 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6024 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6025 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6026 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6028 */           header0.setColspan(1);
/*  6029 */           header1.setColspan(1);
/*  6030 */           header2.setColspan(1);
/*  6031 */           header3.setColspan(1);
/*       */           
/*  6033 */           tbl1.setWidthPercentage(105.0F);
/*  6034 */           tbl1.addCell(header0);
/*  6035 */           tbl1.addCell(header1);
/*  6036 */           tbl1.addCell(header2);
/*  6037 */           tbl1.addCell(header3);
/*       */           
/*  6039 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  6041 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6042 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  6043 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  6045 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6046 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6048 */           header16.setColspan(1);
/*  6049 */           header17.setColspan(1);
/*       */           
/*  6051 */           tbl2.setWidthPercentage(105.0F);
/*  6052 */           tbl2.addCell(header16);
/*  6053 */           tbl2.addCell(header17);
/*       */           
/*  6055 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  6057 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  6060 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  6061 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE TRICICLO ELÉTRICO "));
/*       */           
/*  6063 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6064 */           header7.setHorizontalAlignment(1);
/*       */           
/*  6066 */           header7.setColspan(1);
/*       */           
/*  6068 */           tbl3.setWidthPercentage(105.0F);
/*  6069 */           tbl3.addCell(header7);
/*       */           
/*  6071 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  6073 */           PdfPTable tbl4 = new PdfPTable(1);
/*  6074 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  6076 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  6078 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  6080 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  6082 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  6083 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do véiculo \n", myfont1));
/*  6084 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6085 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  6086 */           header46.setHorizontalAlignment(1);
/*  6087 */           header46.setColspan(1);
/*  6088 */           tbl10.setWidthPercentage(105.0F);
/*  6089 */           tbl10.addCell(header46);
/*  6090 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  6092 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  6093 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos meios de transporte nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  6094 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6095 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  6096 */           header47.setColspan(1);
/*  6097 */           tbl11.setWidthPercentage(105.0F);
/*  6098 */           tbl11.addCell(header47);
/*  6099 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  6101 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  6102 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O meio de transporte (Triciclo elétrico) deverá ser devolvido no estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  6103 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6104 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  6105 */           header48.setColspan(1);
/*  6106 */           tbl12.setWidthPercentage(105.0F);
/*  6107 */           tbl12.addCell(header48);
/*  6108 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  6110 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  6111 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do veículo de transporte (Triciclo elétrico), inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do meio de trasnporte.", myfont));
/*  6112 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6113 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  6114 */           header49.setColspan(1);
/*  6115 */           tbl13.setWidthPercentage(105.0F);
/*  6116 */           tbl13.addCell(header49);
/*  6117 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  6119 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  6122 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  6123 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do meio de transporte.", myfont));
/*  6124 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  6125 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  6127 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6128 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6129 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6130 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  6131 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  6132 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  6133 */           header50.setHorizontalAlignment(1);
/*  6134 */           header51.setHorizontalAlignment(1);
/*  6135 */           header52.setHorizontalAlignment(1);
/*  6136 */           header50.setColspan(1);
/*  6137 */           header51.setColspan(1);
/*  6138 */           header52.setColspan(1);
/*  6139 */           tbl14.setWidthPercentage(105.0F);
/*  6140 */           tbl14.addCell(header50);
/*  6141 */           tbl14.addCell(header51);
/*  6142 */           tbl14.addCell(header52);
/*  6143 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  6145 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  6148 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  6149 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Locatário : " + locador + "  " + tipoDeDocumento + " - " + Cpf + "   Nº Recibo " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  6150 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6151 */           header53.setHorizontalAlignment(1);
/*  6152 */           header53.setColspan(1);
/*       */           
/*  6154 */           tbl15.setWidthPercentage(105.0F);
/*  6155 */           tbl15.addCell(header53);
/*       */           
/*  6157 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  6159 */           PdfPTable tbl6 = new PdfPTable(2);
/*  6160 */           tbl6.setWidthPercentage(105.0F);
/*  6161 */           imagem1.setAlignment(1);
/*       */           
/*  6163 */           documentoPDF.add((Element)imagem1);
/*  6164 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  6166 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  6167 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  6168 */           header30.setHorizontalAlignment(1);
/*  6169 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6170 */           header30.setColspan(1);
/*       */           
/*  6172 */           tbl20.setWidthPercentage(105.0F);
/*  6173 */           tbl20.addCell(header30);
/*       */           
/*  6175 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  6177 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6178 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/*  6179 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  6180 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  6181 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  6182 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6183 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6184 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6185 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6187 */           header20.setColspan(1);
/*  6188 */           header21.setColspan(1);
/*  6189 */           header22.setColspan(1);
/*  6190 */           header23.setColspan(1);
/*       */           
/*  6192 */           tbl7.setWidthPercentage(105.0F);
/*  6193 */           tbl7.addCell(header20);
/*  6194 */           tbl7.addCell(header21);
/*  6195 */           tbl7.addCell(header22);
/*  6196 */           tbl7.addCell(header23);
/*       */           
/*  6198 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  6200 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6201 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  6202 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*  6203 */           PdfPCell header26 = new PdfPCell((Phrase)new Paragraph("   Documento : " + tipoDeDocumento, myfont));
/*  6204 */           PdfPCell header27 = new PdfPCell((Phrase)new Paragraph("   Nº documento : " + Cpf, myfont));
/*       */           
/*  6206 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6207 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6208 */           header26.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6209 */           header27.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6211 */           header24.setColspan(1);
/*  6212 */           header25.setColspan(1);
/*  6213 */           header26.setColspan(1);
/*  6214 */           header27.setColspan(1);
/*       */           
/*  6216 */           tbl8.setWidthPercentage(105.0F);
/*  6217 */           tbl8.addCell(header24);
/*  6218 */           tbl8.addCell(header25);
/*  6219 */           tbl8.addCell(header26);
/*  6220 */           tbl8.addCell(header27);
/*       */           
/*  6222 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  6224 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  6227 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  6228 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  6229 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  6231 */           header28.setHorizontalAlignment(1);
/*  6232 */           header29.setHorizontalAlignment(1);
/*  6233 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6234 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6236 */           header28.setColspan(1);
/*  6237 */           header29.setColspan(1);
/*       */           
/*  6239 */           tbl9.setWidthPercentage(105.0F);
/*  6240 */           tbl9.addCell(header28);
/*  6241 */           tbl9.addCell(header29);
/*  6242 */           documentoPDF.add((Element)tbl9);
/*  6243 */           documentoPDF.close();
/*       */           
/*  6245 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_TRICICLO18B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  6250 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  6253 */       } catch (SQLException e) {
/*       */         
/*  6255 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void cartSocio2L9B() throws SQLException, DocumentException, IOException {
/*  6265 */     String caminhoImagens = this.lblCamImg.getText();
/*  6266 */     String valorGF2L9B = this.lblGolfcart9b.getText();
/*       */     
/*  6268 */     ImageIcon icon = new ImageIcon(caminhoImagens + "cart2LugaresJoptinPane9Bsocio.jpg");
/*       */     
/*  6270 */     JTextField Valor = new JTextField(valorGF2L9B);
/*  6271 */     JTextField Socio = new JTextField("Associado");
/*  6272 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*  6273 */     JTextField Titulo = new JTextField("");
/*       */     
/*  6275 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO(A) ", Socio, "Nº TÍTULO ", Titulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  6279 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GOLF CART PARA 9 BURACOS", 2);
/*       */     
/*  6281 */     String[] optionsPag1 = { "LANÇAR NA MENSALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS " };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6287 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  6288 */     pg.setSelectedIndex(0);
/*  6289 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  6292 */     String formaDePagamento = selpg.toString();
/*  6293 */     String veiculo = "GOLF CART 02 LUGARES";
/*  6294 */     String percurso = "(NOVE) 09 BURACOS";
/*  6295 */     String observacao = Observacao.getText();
/*  6296 */     String titulo = Titulo.getText();
/*       */     
/*  6298 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  6300 */     Random N2 = new Random();
/*  6301 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  6303 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  6305 */     if (option == 0) {
/*       */       
/*  6307 */       String sql = "INSERT INTO veiculos_eletricos_socios (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACAO,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*  6309 */       if (Socio.getText().isEmpty()) {
/*  6310 */         JOptionPane.showMessageDialog(null, "Digite o nome do sócio", "Erro no lançamento", 0);
/*  6311 */         cartSocio2L9B();
/*  6312 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*  6314 */       if (Titulo.getText().isEmpty()) {
/*  6315 */         JOptionPane.showMessageDialog(null, "Digite o Título do sócio", "Erro no lançamento", 0);
/*  6316 */         cartSocio2L9B();
/*  6317 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       try {
/*  6320 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  6322 */         this.pst.setString(1, veiculo);
/*  6323 */         this.pst.setString(2, percurso);
/*  6324 */         this.pst.setString(3, Valor.getText());
/*  6325 */         this.pst.setString(4, formaDePagamento);
/*  6326 */         this.pst.setString(5, Socio.getText());
/*  6327 */         this.pst.setString(6, Titulo.getText());
/*  6328 */         this.pst.setString(7, this.jLabel21.getText());
/*  6329 */         this.pst.setString(8, this.jLabel22.getText());
/*  6330 */         this.pst.setString(9, Observacao.getText());
/*  6331 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/*  6333 */         int resultado = this.pst.executeUpdate();
/*  6334 */         if (resultado == 1)
/*       */         {
/*  6336 */           String dt = this.jLabel21.getText();
/*  6337 */           String hr = this.jLabel22.getText();
/*  6338 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  6339 */           JOptionPane.showMessageDialog(null, icon, "GOLF CART 2 LUGARES - (9 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  6342 */           Document documentoPDF = new Document();
/*       */           
/*  6344 */           Date dia = new Date();
/*  6345 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  6346 */           String dataDia = formatar1.format(dia);
/*       */           
/*  6348 */           Date mes = new Date();
/*  6349 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  6350 */           String dataMes = formatar2.format(mes);
/*       */           
/*  6352 */           Date ano = new Date();
/*  6353 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  6354 */           String dataAno = formatar3.format(ano);
/*       */           
/*  6356 */           Date hora = new Date();
/*  6357 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  6358 */           String horarioLoc = formata.format(hora);
/*       */           
/*  6360 */           String dT = this.jLabel21.getText();
/*  6361 */           String valor = Valor.getText();
/*  6362 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  6363 */           String locador = Socio.getText();
/*  6364 */           String Pontilhado = ".............................................................................";
/*       */           
/*  6366 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIO_CART2L9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  6371 */           documentoPDF.open();
/*       */           
/*  6373 */           Font myfont = new Font();
/*  6374 */           myfont.setStyle(0);
/*  6375 */           myfont.setSize(9.0F);
/*       */           
/*  6377 */           Font myfont1 = new Font();
/*  6378 */           myfont1.setStyle(1);
/*  6379 */           myfont1.setSize(11.0F);
/*       */           
/*  6381 */           Font myfont2 = new Font();
/*  6382 */           myfont2.setStyle(0);
/*  6383 */           myfont2.setSize(9.0F);
/*       */           
/*  6385 */           Font myfont3 = new Font();
/*  6386 */           myfont3.setStyle(1);
/*  6387 */           myfont3.setColor(204, 89, 51);
/*  6388 */           myfont3.setSize(9.0F);
/*       */           
/*  6390 */           Font myfont4 = new Font();
/*  6391 */           myfont4.setStyle(1);
/*  6392 */           myfont4.setSize(14.0F);
/*       */           
/*  6394 */           Font myfont5 = new Font();
/*  6395 */           myfont5.setStyle(0);
/*  6396 */           myfont5.setSize(11.0F);
/*       */           
/*  6398 */           Font myfont6 = new Font();
/*  6399 */           myfont6.setStyle(1);
/*  6400 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  6403 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  6407 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCart2L9B.png");
/*  6408 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "desenhoTecnicoGolfCart2L.png");
/*  6409 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  6413 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  6414 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  6415 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  6417 */           documentoPDF.newPage();
/*       */           
/*  6419 */           PdfPTable tbl = new PdfPTable(1);
/*  6420 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  6422 */           imagem1.setAlignment(1);
/*       */           
/*  6424 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  6426 */           documentoPDF.add((Element)tbl);
/*       */           
/*  6428 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6429 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador, myfont));
/*  6430 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  6431 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  6432 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  6433 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6434 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6435 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6436 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6438 */           header0.setColspan(1);
/*  6439 */           header1.setColspan(1);
/*  6440 */           header2.setColspan(1);
/*  6441 */           header3.setColspan(1);
/*       */           
/*  6443 */           tbl1.setWidthPercentage(105.0F);
/*  6444 */           tbl1.addCell(header0);
/*  6445 */           tbl1.addCell(header1);
/*  6446 */           tbl1.addCell(header2);
/*  6447 */           tbl1.addCell(header3);
/*       */           
/*  6449 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  6451 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6452 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  6453 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  6455 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6456 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6458 */           header16.setColspan(1);
/*  6459 */           header17.setColspan(1);
/*       */           
/*  6461 */           tbl2.setWidthPercentage(105.0F);
/*  6462 */           tbl2.addCell(header16);
/*  6463 */           tbl2.addCell(header17);
/*       */           
/*  6465 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  6467 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  6470 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  6471 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE GOLF CART "));
/*       */           
/*  6473 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6474 */           header7.setHorizontalAlignment(1);
/*       */           
/*  6476 */           header7.setColspan(1);
/*       */           
/*  6478 */           tbl3.setWidthPercentage(105.0F);
/*  6479 */           tbl3.addCell(header7);
/*       */           
/*  6481 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  6483 */           PdfPTable tbl4 = new PdfPTable(1);
/*  6484 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  6486 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  6488 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  6490 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  6492 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  6493 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do Golf Cart\n", myfont1));
/*  6494 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6495 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  6496 */           header46.setHorizontalAlignment(1);
/*  6497 */           header46.setColspan(1);
/*  6498 */           tbl10.setWidthPercentage(105.0F);
/*  6499 */           tbl10.addCell(header46);
/*  6500 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  6502 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  6503 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos Golf Carts nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  6504 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6505 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  6506 */           header47.setColspan(1);
/*  6507 */           tbl11.setWidthPercentage(105.0F);
/*  6508 */           tbl11.addCell(header47);
/*  6509 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  6511 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  6512 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O Golf Cart deverá ser devolvido nos estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  6513 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6514 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  6515 */           header48.setColspan(1);
/*  6516 */           tbl12.setWidthPercentage(105.0F);
/*  6517 */           tbl12.addCell(header48);
/*  6518 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  6520 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  6521 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do Golf Cart, inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do veículo.", myfont));
/*  6522 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6523 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  6524 */           header49.setColspan(1);
/*  6525 */           tbl13.setWidthPercentage(105.0F);
/*  6526 */           tbl13.addCell(header49);
/*  6527 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  6529 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  6532 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  6533 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do Golf Cart.", myfont));
/*  6534 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  6535 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  6537 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6538 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6539 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6540 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  6541 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  6542 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  6543 */           header50.setHorizontalAlignment(1);
/*  6544 */           header51.setHorizontalAlignment(1);
/*  6545 */           header52.setHorizontalAlignment(1);
/*  6546 */           header50.setColspan(1);
/*  6547 */           header51.setColspan(1);
/*  6548 */           header52.setColspan(1);
/*  6549 */           tbl14.setWidthPercentage(105.0F);
/*  6550 */           tbl14.addCell(header50);
/*  6551 */           tbl14.addCell(header51);
/*  6552 */           tbl14.addCell(header52);
/*  6553 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  6555 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  6558 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  6559 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + locador + "  -Nº Título : " + titulo + "   Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  6560 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6561 */           header53.setHorizontalAlignment(1);
/*  6562 */           header53.setColspan(1);
/*       */           
/*  6564 */           tbl15.setWidthPercentage(105.0F);
/*  6565 */           tbl15.addCell(header53);
/*       */           
/*  6567 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  6569 */           PdfPTable tbl6 = new PdfPTable(2);
/*  6570 */           tbl6.setWidthPercentage(105.0F);
/*  6571 */           imagem1.setAlignment(1);
/*       */           
/*  6573 */           documentoPDF.add((Element)imagem1);
/*  6574 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  6576 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  6577 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  6578 */           header30.setHorizontalAlignment(1);
/*  6579 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6580 */           header30.setColspan(1);
/*       */           
/*  6582 */           tbl20.setWidthPercentage(105.0F);
/*  6583 */           tbl20.addCell(header30);
/*       */           
/*  6585 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  6587 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6588 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador + "    -  Nº Título :" + titulo, myfont));
/*  6589 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  6590 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  6591 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  6592 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6593 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6594 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6595 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6597 */           header20.setColspan(1);
/*  6598 */           header21.setColspan(1);
/*  6599 */           header22.setColspan(1);
/*  6600 */           header23.setColspan(1);
/*       */           
/*  6602 */           tbl7.setWidthPercentage(105.0F);
/*  6603 */           tbl7.addCell(header20);
/*  6604 */           tbl7.addCell(header21);
/*  6605 */           tbl7.addCell(header22);
/*  6606 */           tbl7.addCell(header23);
/*       */           
/*  6608 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  6610 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6611 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  6612 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  6614 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6615 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6617 */           header24.setColspan(1);
/*  6618 */           header25.setColspan(1);
/*       */           
/*  6620 */           tbl8.setWidthPercentage(105.0F);
/*  6621 */           tbl8.addCell(header24);
/*  6622 */           tbl8.addCell(header25);
/*  6623 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  6625 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  6628 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  6629 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  6630 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  6632 */           header28.setHorizontalAlignment(1);
/*  6633 */           header29.setHorizontalAlignment(1);
/*  6634 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6635 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6637 */           header28.setColspan(1);
/*  6638 */           header29.setColspan(1);
/*       */           
/*  6640 */           tbl9.setWidthPercentage(105.0F);
/*  6641 */           tbl9.addCell(header28);
/*  6642 */           tbl9.addCell(header29);
/*  6643 */           documentoPDF.add((Element)tbl9);
/*  6644 */           documentoPDF.close();
/*       */           
/*  6646 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIO_CART2L9B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  6651 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  6654 */       } catch (SQLException e) {
/*       */         
/*  6656 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void cartSocio2L18B() throws SQLException, IOException, DocumentException {
/*  6665 */     String caminhoImagens = this.lblCamImg.getText();
/*  6666 */     String valorGF2L18B = this.lblGolfcart18b.getText();
/*       */     
/*  6668 */     ImageIcon icon = new ImageIcon(caminhoImagens + "cart2LugaresJoptinPane18Bsocio.jpg");
/*       */     
/*  6670 */     JTextField Valor = new JTextField(valorGF2L18B);
/*  6671 */     JTextField Socio = new JTextField("Associado");
/*  6672 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*  6673 */     JTextField Titulo = new JTextField("");
/*       */     
/*  6675 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO(A) ", Socio, "Nº TÍTULO ", Titulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  6679 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GOLF CART PARA 18 BURACOS", 2);
/*       */     
/*  6681 */     String[] optionsPag1 = { "LANÇAR NA MENSALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS " };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  6687 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  6688 */     pg.setSelectedIndex(0);
/*  6689 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  6692 */     String formaDePagamento = selpg.toString();
/*  6693 */     String veiculo = "GOLF CART 02 LUGARES";
/*  6694 */     String percurso = "(DEZOITO) 18 BURACOS";
/*  6695 */     String observacao = Observacao.getText();
/*  6696 */     String titulo = Titulo.getText();
/*       */     
/*  6698 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  6700 */     Random N2 = new Random();
/*  6701 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  6703 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  6705 */     if (option == 0) {
/*       */       
/*  6707 */       String sql = "INSERT INTO veiculos_eletricos_socios (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACAO,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*  6709 */       if (Socio.getText().isEmpty()) {
/*  6710 */         JOptionPane.showMessageDialog(null, "Digite o nome do sócio", "Erro no lançamento", 0);
/*  6711 */         cartSocio2L18B();
/*  6712 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*  6714 */       if (Titulo.getText().isEmpty()) {
/*  6715 */         JOptionPane.showMessageDialog(null, "Digite o Título do sócio", "Erro no lançamento", 0);
/*  6716 */         cartSocio2L18B();
/*  6717 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       
/*       */       try {
/*  6721 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  6723 */         this.pst.setString(1, veiculo);
/*  6724 */         this.pst.setString(2, percurso);
/*  6725 */         this.pst.setString(3, Valor.getText());
/*  6726 */         this.pst.setString(4, formaDePagamento);
/*  6727 */         this.pst.setString(5, Socio.getText());
/*  6728 */         this.pst.setString(6, Titulo.getText());
/*  6729 */         this.pst.setString(7, this.jLabel21.getText());
/*  6730 */         this.pst.setString(8, this.jLabel22.getText());
/*  6731 */         this.pst.setString(9, Observacao.getText());
/*  6732 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/*  6734 */         int resultado = this.pst.executeUpdate();
/*  6735 */         if (resultado == 1)
/*       */         {
/*  6737 */           String dt = this.jLabel21.getText();
/*  6738 */           String hr = this.jLabel22.getText();
/*  6739 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  6740 */           JOptionPane.showMessageDialog(null, icon, "GOLF CART 2 LUGARES - (18 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  6743 */           Document documentoPDF = new Document();
/*       */           
/*  6745 */           Date dia = new Date();
/*  6746 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  6747 */           String dataDia = formatar1.format(dia);
/*       */           
/*  6749 */           Date mes = new Date();
/*  6750 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  6751 */           String dataMes = formatar2.format(mes);
/*       */           
/*  6753 */           Date ano = new Date();
/*  6754 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  6755 */           String dataAno = formatar3.format(ano);
/*       */           
/*  6757 */           Date hora = new Date();
/*  6758 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  6759 */           String horarioLoc = formata.format(hora);
/*       */           
/*  6761 */           String dT = this.jLabel21.getText();
/*  6762 */           String valor = Valor.getText();
/*  6763 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  6764 */           String locador = Socio.getText();
/*  6765 */           String Pontilhado = ".............................................................................";
/*       */           
/*  6767 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIO_CART2L18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  6772 */           documentoPDF.open();
/*       */           
/*  6774 */           Font myfont = new Font();
/*  6775 */           myfont.setStyle(0);
/*  6776 */           myfont.setSize(9.0F);
/*       */           
/*  6778 */           Font myfont1 = new Font();
/*  6779 */           myfont1.setStyle(1);
/*  6780 */           myfont1.setSize(11.0F);
/*       */           
/*  6782 */           Font myfont2 = new Font();
/*  6783 */           myfont2.setStyle(0);
/*  6784 */           myfont2.setSize(9.0F);
/*       */           
/*  6786 */           Font myfont3 = new Font();
/*  6787 */           myfont3.setStyle(1);
/*  6788 */           myfont3.setColor(204, 89, 51);
/*  6789 */           myfont3.setSize(9.0F);
/*       */           
/*  6791 */           Font myfont4 = new Font();
/*  6792 */           myfont4.setStyle(1);
/*  6793 */           myfont4.setSize(14.0F);
/*       */           
/*  6795 */           Font myfont5 = new Font();
/*  6796 */           myfont5.setStyle(0);
/*  6797 */           myfont5.setSize(11.0F);
/*       */           
/*  6799 */           Font myfont6 = new Font();
/*  6800 */           myfont6.setStyle(1);
/*  6801 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  6804 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  6808 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCart2L18B.png");
/*  6809 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "desenhoTecnicoGolfCart2L.png");
/*  6810 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  6814 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  6815 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  6816 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  6818 */           documentoPDF.newPage();
/*       */           
/*  6820 */           PdfPTable tbl = new PdfPTable(1);
/*  6821 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  6823 */           imagem1.setAlignment(1);
/*       */           
/*  6825 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  6827 */           documentoPDF.add((Element)tbl);
/*       */           
/*  6829 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6830 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador, myfont));
/*  6831 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  6832 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  6833 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  6834 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6835 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6836 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6837 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6839 */           header0.setColspan(1);
/*  6840 */           header1.setColspan(1);
/*  6841 */           header2.setColspan(1);
/*  6842 */           header3.setColspan(1);
/*       */           
/*  6844 */           tbl1.setWidthPercentage(105.0F);
/*  6845 */           tbl1.addCell(header0);
/*  6846 */           tbl1.addCell(header1);
/*  6847 */           tbl1.addCell(header2);
/*  6848 */           tbl1.addCell(header3);
/*       */           
/*  6850 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  6852 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6853 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  6854 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  6856 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6857 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6859 */           header16.setColspan(1);
/*  6860 */           header17.setColspan(1);
/*       */           
/*  6862 */           tbl2.setWidthPercentage(105.0F);
/*  6863 */           tbl2.addCell(header16);
/*  6864 */           tbl2.addCell(header17);
/*       */           
/*  6866 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  6868 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  6871 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  6872 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE GOLF CART "));
/*       */           
/*  6874 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6875 */           header7.setHorizontalAlignment(1);
/*       */           
/*  6877 */           header7.setColspan(1);
/*       */           
/*  6879 */           tbl3.setWidthPercentage(105.0F);
/*  6880 */           tbl3.addCell(header7);
/*       */           
/*  6882 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  6884 */           PdfPTable tbl4 = new PdfPTable(1);
/*  6885 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  6887 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  6889 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  6891 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  6893 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  6894 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do Golf Cart\n", myfont1));
/*  6895 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6896 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  6897 */           header46.setHorizontalAlignment(1);
/*  6898 */           header46.setColspan(1);
/*  6899 */           tbl10.setWidthPercentage(105.0F);
/*  6900 */           tbl10.addCell(header46);
/*  6901 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  6903 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  6904 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos Golf Carts nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  6905 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6906 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  6907 */           header47.setColspan(1);
/*  6908 */           tbl11.setWidthPercentage(105.0F);
/*  6909 */           tbl11.addCell(header47);
/*  6910 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  6912 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  6913 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O Golf Cart deverá ser devolvido nos estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  6914 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6915 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  6916 */           header48.setColspan(1);
/*  6917 */           tbl12.setWidthPercentage(105.0F);
/*  6918 */           tbl12.addCell(header48);
/*  6919 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  6921 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  6922 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do Golf Cart, inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do veículo.", myfont));
/*  6923 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6924 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  6925 */           header49.setColspan(1);
/*  6926 */           tbl13.setWidthPercentage(105.0F);
/*  6927 */           tbl13.addCell(header49);
/*  6928 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  6930 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  6933 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  6934 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do Golf Cart.", myfont));
/*  6935 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  6936 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  6938 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6939 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6940 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6941 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  6942 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  6943 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  6944 */           header50.setHorizontalAlignment(1);
/*  6945 */           header51.setHorizontalAlignment(1);
/*  6946 */           header52.setHorizontalAlignment(1);
/*  6947 */           header50.setColspan(1);
/*  6948 */           header51.setColspan(1);
/*  6949 */           header52.setColspan(1);
/*  6950 */           tbl14.setWidthPercentage(105.0F);
/*  6951 */           tbl14.addCell(header50);
/*  6952 */           tbl14.addCell(header51);
/*  6953 */           tbl14.addCell(header52);
/*  6954 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  6956 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  6959 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  6960 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + locador + "  -Nº Título : " + titulo + "   Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  6961 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6962 */           header53.setHorizontalAlignment(1);
/*  6963 */           header53.setColspan(1);
/*       */           
/*  6965 */           tbl15.setWidthPercentage(105.0F);
/*  6966 */           tbl15.addCell(header53);
/*       */           
/*  6968 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  6970 */           PdfPTable tbl6 = new PdfPTable(2);
/*  6971 */           tbl6.setWidthPercentage(105.0F);
/*  6972 */           imagem1.setAlignment(1);
/*       */           
/*  6974 */           documentoPDF.add((Element)imagem1);
/*  6975 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  6977 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  6978 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  6979 */           header30.setHorizontalAlignment(1);
/*  6980 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  6981 */           header30.setColspan(1);
/*       */           
/*  6983 */           tbl20.setWidthPercentage(105.0F);
/*  6984 */           tbl20.addCell(header30);
/*       */           
/*  6986 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  6988 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  6989 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador + "    -  Nº Título :" + titulo, myfont));
/*  6990 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  6991 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  6992 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  6993 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6994 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  6995 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  6996 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  6998 */           header20.setColspan(1);
/*  6999 */           header21.setColspan(1);
/*  7000 */           header22.setColspan(1);
/*  7001 */           header23.setColspan(1);
/*       */           
/*  7003 */           tbl7.setWidthPercentage(105.0F);
/*  7004 */           tbl7.addCell(header20);
/*  7005 */           tbl7.addCell(header21);
/*  7006 */           tbl7.addCell(header22);
/*  7007 */           tbl7.addCell(header23);
/*       */           
/*  7009 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  7011 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  7012 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  7013 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  7015 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  7016 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7018 */           header24.setColspan(1);
/*  7019 */           header25.setColspan(1);
/*       */           
/*  7021 */           tbl8.setWidthPercentage(105.0F);
/*  7022 */           tbl8.addCell(header24);
/*  7023 */           tbl8.addCell(header25);
/*  7024 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  7026 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  7029 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  7030 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  7031 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  7033 */           header28.setHorizontalAlignment(1);
/*  7034 */           header29.setHorizontalAlignment(1);
/*  7035 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7036 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7038 */           header28.setColspan(1);
/*  7039 */           header29.setColspan(1);
/*       */           
/*  7041 */           tbl9.setWidthPercentage(105.0F);
/*  7042 */           tbl9.addCell(header28);
/*  7043 */           tbl9.addCell(header29);
/*  7044 */           documentoPDF.add((Element)tbl9);
/*  7045 */           documentoPDF.close();
/*       */           
/*  7047 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIO_CART2L18B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  7052 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  7055 */       } catch (SQLException e) {
/*       */         
/*  7057 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void cartSocio4L9B() throws SQLException, IOException, DocumentException {
/*  7067 */     String caminhoImagens = this.lblCamImg.getText();
/*  7068 */     String valorGF4L9B = this.lblGolfcart4L9b.getText();
/*       */     
/*  7070 */     ImageIcon icon = new ImageIcon(caminhoImagens + "cart4LugaresJoptinPane9Bsocio.jpg");
/*       */     
/*  7072 */     JTextField Valor = new JTextField(valorGF4L9B);
/*  7073 */     JTextField Socio = new JTextField("Associado");
/*  7074 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*  7075 */     JTextField Titulo = new JTextField("");
/*       */     
/*  7077 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO(A) ", Socio, "Nº TÍTULO ", Titulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  7081 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GOLF CART PARA 09 BURACOS", 2);
/*       */     
/*  7083 */     String[] optionsPag1 = { "LANÇAR NA MENSALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS " };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7089 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  7090 */     pg.setSelectedIndex(0);
/*  7091 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  7094 */     String formaDePagamento = selpg.toString();
/*  7095 */     String veiculo = "GOLF CART 04 LUGARES";
/*  7096 */     String percurso = "(NOVE) 09 BURACOS";
/*  7097 */     String observacao = Observacao.getText();
/*  7098 */     String titulo = Titulo.getText();
/*       */     
/*  7100 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  7102 */     Random N2 = new Random();
/*  7103 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  7105 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  7107 */     if (option == 0) {
/*       */       
/*  7109 */       String sql = "INSERT INTO veiculos_eletricos_socios (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACAO,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*  7111 */       if (Socio.getText().isEmpty()) {
/*  7112 */         JOptionPane.showMessageDialog(null, "Digite o nome do sócio", "Erro no lançamento", 0);
/*  7113 */         cartSocio4L9B();
/*  7114 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*  7116 */       if (Titulo.getText().isEmpty()) {
/*  7117 */         JOptionPane.showMessageDialog(null, "Digite o Título do sócio", "Erro no lançamento", 0);
/*  7118 */         cartSocio4L9B();
/*  7119 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       
/*       */       try {
/*  7123 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  7125 */         this.pst.setString(1, veiculo);
/*  7126 */         this.pst.setString(2, percurso);
/*  7127 */         this.pst.setString(3, Valor.getText());
/*  7128 */         this.pst.setString(4, formaDePagamento);
/*  7129 */         this.pst.setString(5, Socio.getText());
/*  7130 */         this.pst.setString(6, Titulo.getText());
/*  7131 */         this.pst.setString(7, this.jLabel21.getText());
/*  7132 */         this.pst.setString(8, this.jLabel22.getText());
/*  7133 */         this.pst.setString(9, Observacao.getText());
/*  7134 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/*  7136 */         int resultado = this.pst.executeUpdate();
/*  7137 */         if (resultado == 1)
/*       */         {
/*  7139 */           String dt = this.jLabel21.getText();
/*  7140 */           String hr = this.jLabel22.getText();
/*  7141 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  7142 */           JOptionPane.showMessageDialog(null, icon, "GOLF CART 4 LUGARES - (09 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  7145 */           Document documentoPDF = new Document();
/*       */           
/*  7147 */           Date dia = new Date();
/*  7148 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  7149 */           String dataDia = formatar1.format(dia);
/*       */           
/*  7151 */           Date mes = new Date();
/*  7152 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  7153 */           String dataMes = formatar2.format(mes);
/*       */           
/*  7155 */           Date ano = new Date();
/*  7156 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  7157 */           String dataAno = formatar3.format(ano);
/*       */           
/*  7159 */           Date hora = new Date();
/*  7160 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  7161 */           String horarioLoc = formata.format(hora);
/*       */           
/*  7163 */           String dT = this.jLabel21.getText();
/*  7164 */           String valor = Valor.getText();
/*  7165 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  7166 */           String locador = Socio.getText();
/*  7167 */           String Pontilhado = ".............................................................................";
/*       */           
/*  7169 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIO_CART4L9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  7174 */           documentoPDF.open();
/*       */           
/*  7176 */           Font myfont = new Font();
/*  7177 */           myfont.setStyle(0);
/*  7178 */           myfont.setSize(9.0F);
/*       */           
/*  7180 */           Font myfont1 = new Font();
/*  7181 */           myfont1.setStyle(1);
/*  7182 */           myfont1.setSize(11.0F);
/*       */           
/*  7184 */           Font myfont2 = new Font();
/*  7185 */           myfont2.setStyle(0);
/*  7186 */           myfont2.setSize(9.0F);
/*       */           
/*  7188 */           Font myfont3 = new Font();
/*  7189 */           myfont3.setStyle(1);
/*  7190 */           myfont3.setColor(204, 89, 51);
/*  7191 */           myfont3.setSize(9.0F);
/*       */           
/*  7193 */           Font myfont4 = new Font();
/*  7194 */           myfont4.setStyle(1);
/*  7195 */           myfont4.setSize(14.0F);
/*       */           
/*  7197 */           Font myfont5 = new Font();
/*  7198 */           myfont5.setStyle(0);
/*  7199 */           myfont5.setSize(11.0F);
/*       */           
/*  7201 */           Font myfont6 = new Font();
/*  7202 */           myfont6.setStyle(1);
/*  7203 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  7206 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  7210 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCart4L9B.png");
/*  7211 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "desenhoTecnicoGolfCart4L.png");
/*  7212 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  7216 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  7217 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  7218 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  7220 */           documentoPDF.newPage();
/*       */           
/*  7222 */           PdfPTable tbl = new PdfPTable(1);
/*  7223 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  7225 */           imagem1.setAlignment(1);
/*       */           
/*  7227 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  7229 */           documentoPDF.add((Element)tbl);
/*       */           
/*  7231 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  7232 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador, myfont));
/*  7233 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  7234 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  7235 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  7236 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7237 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7238 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  7239 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7241 */           header0.setColspan(1);
/*  7242 */           header1.setColspan(1);
/*  7243 */           header2.setColspan(1);
/*  7244 */           header3.setColspan(1);
/*       */           
/*  7246 */           tbl1.setWidthPercentage(105.0F);
/*  7247 */           tbl1.addCell(header0);
/*  7248 */           tbl1.addCell(header1);
/*  7249 */           tbl1.addCell(header2);
/*  7250 */           tbl1.addCell(header3);
/*       */           
/*  7252 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  7254 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  7255 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  7256 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  7258 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  7259 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7261 */           header16.setColspan(1);
/*  7262 */           header17.setColspan(1);
/*       */           
/*  7264 */           tbl2.setWidthPercentage(105.0F);
/*  7265 */           tbl2.addCell(header16);
/*  7266 */           tbl2.addCell(header17);
/*       */           
/*  7268 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  7270 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  7273 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  7274 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE GOLF CART "));
/*       */           
/*  7276 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7277 */           header7.setHorizontalAlignment(1);
/*       */           
/*  7279 */           header7.setColspan(1);
/*       */           
/*  7281 */           tbl3.setWidthPercentage(105.0F);
/*  7282 */           tbl3.addCell(header7);
/*       */           
/*  7284 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  7286 */           PdfPTable tbl4 = new PdfPTable(1);
/*  7287 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  7289 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  7291 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  7293 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  7295 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  7296 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do Golf Cart\n", myfont1));
/*  7297 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7298 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  7299 */           header46.setHorizontalAlignment(1);
/*  7300 */           header46.setColspan(1);
/*  7301 */           tbl10.setWidthPercentage(105.0F);
/*  7302 */           tbl10.addCell(header46);
/*  7303 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  7305 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  7306 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos Golf Carts nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  7307 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7308 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  7309 */           header47.setColspan(1);
/*  7310 */           tbl11.setWidthPercentage(105.0F);
/*  7311 */           tbl11.addCell(header47);
/*  7312 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  7314 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  7315 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O Golf Cart deverá ser devolvido nos estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  7316 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7317 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  7318 */           header48.setColspan(1);
/*  7319 */           tbl12.setWidthPercentage(105.0F);
/*  7320 */           tbl12.addCell(header48);
/*  7321 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  7323 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  7324 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do Golf Cart, inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do veículo.", myfont));
/*  7325 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7326 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  7327 */           header49.setColspan(1);
/*  7328 */           tbl13.setWidthPercentage(105.0F);
/*  7329 */           tbl13.addCell(header49);
/*  7330 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  7332 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  7335 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  7336 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do Golf Cart.", myfont));
/*  7337 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  7338 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  7340 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7341 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7342 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7343 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  7344 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  7345 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  7346 */           header50.setHorizontalAlignment(1);
/*  7347 */           header51.setHorizontalAlignment(1);
/*  7348 */           header52.setHorizontalAlignment(1);
/*  7349 */           header50.setColspan(1);
/*  7350 */           header51.setColspan(1);
/*  7351 */           header52.setColspan(1);
/*  7352 */           tbl14.setWidthPercentage(105.0F);
/*  7353 */           tbl14.addCell(header50);
/*  7354 */           tbl14.addCell(header51);
/*  7355 */           tbl14.addCell(header52);
/*  7356 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  7358 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  7361 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  7362 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + locador + "  -Nº Título : " + titulo + "   Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  7363 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7364 */           header53.setHorizontalAlignment(1);
/*  7365 */           header53.setColspan(1);
/*       */           
/*  7367 */           tbl15.setWidthPercentage(105.0F);
/*  7368 */           tbl15.addCell(header53);
/*       */           
/*  7370 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  7372 */           PdfPTable tbl6 = new PdfPTable(2);
/*  7373 */           tbl6.setWidthPercentage(105.0F);
/*  7374 */           imagem1.setAlignment(1);
/*       */           
/*  7376 */           documentoPDF.add((Element)imagem1);
/*  7377 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  7379 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  7380 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  7381 */           header30.setHorizontalAlignment(1);
/*  7382 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7383 */           header30.setColspan(1);
/*       */           
/*  7385 */           tbl20.setWidthPercentage(105.0F);
/*  7386 */           tbl20.addCell(header30);
/*       */           
/*  7388 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  7390 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  7391 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador + "    -  Nº Título :" + titulo, myfont));
/*  7392 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  7393 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  7394 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  7395 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7396 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7397 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  7398 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7400 */           header20.setColspan(1);
/*  7401 */           header21.setColspan(1);
/*  7402 */           header22.setColspan(1);
/*  7403 */           header23.setColspan(1);
/*       */           
/*  7405 */           tbl7.setWidthPercentage(105.0F);
/*  7406 */           tbl7.addCell(header20);
/*  7407 */           tbl7.addCell(header21);
/*  7408 */           tbl7.addCell(header22);
/*  7409 */           tbl7.addCell(header23);
/*       */           
/*  7411 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  7413 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  7414 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  7415 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  7417 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  7418 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7420 */           header24.setColspan(1);
/*  7421 */           header25.setColspan(1);
/*       */           
/*  7423 */           tbl8.setWidthPercentage(105.0F);
/*  7424 */           tbl8.addCell(header24);
/*  7425 */           tbl8.addCell(header25);
/*  7426 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  7428 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  7431 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  7432 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  7433 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  7435 */           header28.setHorizontalAlignment(1);
/*  7436 */           header29.setHorizontalAlignment(1);
/*  7437 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7438 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7440 */           header28.setColspan(1);
/*  7441 */           header29.setColspan(1);
/*       */           
/*  7443 */           tbl9.setWidthPercentage(105.0F);
/*  7444 */           tbl9.addCell(header28);
/*  7445 */           tbl9.addCell(header29);
/*  7446 */           documentoPDF.add((Element)tbl9);
/*  7447 */           documentoPDF.close();
/*       */           
/*  7449 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIO_CART4L9B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  7454 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  7457 */       } catch (SQLException e) {
/*       */         
/*  7459 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void cartSocio4L18B() throws SQLException, IOException, DocumentException {
/*  7469 */     String caminhoImagens = this.lblCamImg.getText();
/*  7470 */     String valorGF4L18B = this.lblGolfcart4L18b.getText();
/*       */     
/*  7472 */     ImageIcon icon = new ImageIcon(caminhoImagens + "cart4LugaresJoptinPane18Bsocio.jpg");
/*       */     
/*  7474 */     JTextField Valor = new JTextField(valorGF4L18B);
/*  7475 */     JTextField Socio = new JTextField("Associado");
/*  7476 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*  7477 */     JTextField Titulo = new JTextField("");
/*       */     
/*  7479 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO(A) ", Socio, "Nº TÍTULO ", Titulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  7483 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GOLF CART PARA 18 BURACOS", 2);
/*       */     
/*  7485 */     String[] optionsPag1 = { "LANÇAR NA MENSALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS " };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7491 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  7492 */     pg.setSelectedIndex(0);
/*  7493 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  7496 */     String formaDePagamento = selpg.toString();
/*  7497 */     String veiculo = "GOLF CART 04 LUGARES";
/*  7498 */     String percurso = "(DEZOITO) 18 BURACOS";
/*  7499 */     String observacao = Observacao.getText();
/*  7500 */     String titulo = Titulo.getText();
/*       */     
/*  7502 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  7504 */     Random N2 = new Random();
/*  7505 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  7507 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  7509 */     if (option == 0) {
/*       */       
/*  7511 */       String sql = "INSERT INTO veiculos_eletricos_socios (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACAO,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*  7513 */       if (Socio.getText().isEmpty()) {
/*  7514 */         JOptionPane.showMessageDialog(null, "Digite o nome do sócio", "Erro no lançamento", 0);
/*  7515 */         cartSocio4L18B();
/*  7516 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*  7518 */       if (Titulo.getText().isEmpty()) {
/*  7519 */         JOptionPane.showMessageDialog(null, "Digite o Título do sócio", "Erro no lançamento", 0);
/*  7520 */         cartSocio4L18B();
/*  7521 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       
/*       */       try {
/*  7525 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  7527 */         this.pst.setString(1, veiculo);
/*  7528 */         this.pst.setString(2, percurso);
/*  7529 */         this.pst.setString(3, Valor.getText());
/*  7530 */         this.pst.setString(4, formaDePagamento);
/*  7531 */         this.pst.setString(5, Socio.getText());
/*  7532 */         this.pst.setString(6, Titulo.getText());
/*  7533 */         this.pst.setString(7, this.jLabel21.getText());
/*  7534 */         this.pst.setString(8, this.jLabel22.getText());
/*  7535 */         this.pst.setString(9, Observacao.getText());
/*  7536 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/*  7538 */         int resultado = this.pst.executeUpdate();
/*  7539 */         if (resultado == 1)
/*       */         {
/*  7541 */           String dt = this.jLabel21.getText();
/*  7542 */           String hr = this.jLabel22.getText();
/*  7543 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  7544 */           JOptionPane.showMessageDialog(null, icon, "GOLF CART 4 LUGARES - (18 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  7547 */           Document documentoPDF = new Document();
/*       */           
/*  7549 */           Date dia = new Date();
/*  7550 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  7551 */           String dataDia = formatar1.format(dia);
/*       */           
/*  7553 */           Date mes = new Date();
/*  7554 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  7555 */           String dataMes = formatar2.format(mes);
/*       */           
/*  7557 */           Date ano = new Date();
/*  7558 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  7559 */           String dataAno = formatar3.format(ano);
/*       */           
/*  7561 */           Date hora = new Date();
/*  7562 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  7563 */           String horarioLoc = formata.format(hora);
/*       */           
/*  7565 */           String dT = this.jLabel21.getText();
/*  7566 */           String valor = Valor.getText();
/*  7567 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  7568 */           String locador = Socio.getText();
/*  7569 */           String Pontilhado = ".............................................................................";
/*       */           
/*  7571 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIO_CART4L18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  7576 */           documentoPDF.open();
/*       */           
/*  7578 */           Font myfont = new Font();
/*  7579 */           myfont.setStyle(0);
/*  7580 */           myfont.setSize(9.0F);
/*       */           
/*  7582 */           Font myfont1 = new Font();
/*  7583 */           myfont1.setStyle(1);
/*  7584 */           myfont1.setSize(11.0F);
/*       */           
/*  7586 */           Font myfont2 = new Font();
/*  7587 */           myfont2.setStyle(0);
/*  7588 */           myfont2.setSize(9.0F);
/*       */           
/*  7590 */           Font myfont3 = new Font();
/*  7591 */           myfont3.setStyle(1);
/*  7592 */           myfont3.setColor(204, 89, 51);
/*  7593 */           myfont3.setSize(9.0F);
/*       */           
/*  7595 */           Font myfont4 = new Font();
/*  7596 */           myfont4.setStyle(1);
/*  7597 */           myfont4.setSize(14.0F);
/*       */           
/*  7599 */           Font myfont5 = new Font();
/*  7600 */           myfont5.setStyle(0);
/*  7601 */           myfont5.setSize(11.0F);
/*       */           
/*  7603 */           Font myfont6 = new Font();
/*  7604 */           myfont6.setStyle(1);
/*  7605 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  7608 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  7612 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCart4L18B.png");
/*  7613 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "desenhoTecnicoGolfCart4L.png");
/*  7614 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  7618 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  7619 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  7620 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  7622 */           documentoPDF.newPage();
/*       */           
/*  7624 */           PdfPTable tbl = new PdfPTable(1);
/*  7625 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  7627 */           imagem1.setAlignment(1);
/*       */           
/*  7629 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  7631 */           documentoPDF.add((Element)tbl);
/*       */           
/*  7633 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  7634 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador, myfont));
/*  7635 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  7636 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  7637 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  7638 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7639 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7640 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  7641 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7643 */           header0.setColspan(1);
/*  7644 */           header1.setColspan(1);
/*  7645 */           header2.setColspan(1);
/*  7646 */           header3.setColspan(1);
/*       */           
/*  7648 */           tbl1.setWidthPercentage(105.0F);
/*  7649 */           tbl1.addCell(header0);
/*  7650 */           tbl1.addCell(header1);
/*  7651 */           tbl1.addCell(header2);
/*  7652 */           tbl1.addCell(header3);
/*       */           
/*  7654 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  7656 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  7657 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  7658 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  7660 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  7661 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7663 */           header16.setColspan(1);
/*  7664 */           header17.setColspan(1);
/*       */           
/*  7666 */           tbl2.setWidthPercentage(105.0F);
/*  7667 */           tbl2.addCell(header16);
/*  7668 */           tbl2.addCell(header17);
/*       */           
/*  7670 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  7672 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  7675 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  7676 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE GOLF CART "));
/*       */           
/*  7678 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7679 */           header7.setHorizontalAlignment(1);
/*       */           
/*  7681 */           header7.setColspan(1);
/*       */           
/*  7683 */           tbl3.setWidthPercentage(105.0F);
/*  7684 */           tbl3.addCell(header7);
/*       */           
/*  7686 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  7688 */           PdfPTable tbl4 = new PdfPTable(1);
/*  7689 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  7691 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  7693 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  7695 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  7697 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  7698 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do Golf Cart\n", myfont1));
/*  7699 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7700 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  7701 */           header46.setHorizontalAlignment(1);
/*  7702 */           header46.setColspan(1);
/*  7703 */           tbl10.setWidthPercentage(105.0F);
/*  7704 */           tbl10.addCell(header46);
/*  7705 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  7707 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  7708 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos Golf Carts nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  7709 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7710 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  7711 */           header47.setColspan(1);
/*  7712 */           tbl11.setWidthPercentage(105.0F);
/*  7713 */           tbl11.addCell(header47);
/*  7714 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  7716 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  7717 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O Golf Cart deverá ser devolvido nos estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  7718 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7719 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  7720 */           header48.setColspan(1);
/*  7721 */           tbl12.setWidthPercentage(105.0F);
/*  7722 */           tbl12.addCell(header48);
/*  7723 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  7725 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  7726 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do Golf Cart, inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do veículo.", myfont));
/*  7727 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7728 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  7729 */           header49.setColspan(1);
/*  7730 */           tbl13.setWidthPercentage(105.0F);
/*  7731 */           tbl13.addCell(header49);
/*  7732 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  7734 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  7737 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  7738 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do Golf Cart.", myfont));
/*  7739 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  7740 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  7742 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7743 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7744 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7745 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  7746 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  7747 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  7748 */           header50.setHorizontalAlignment(1);
/*  7749 */           header51.setHorizontalAlignment(1);
/*  7750 */           header52.setHorizontalAlignment(1);
/*  7751 */           header50.setColspan(1);
/*  7752 */           header51.setColspan(1);
/*  7753 */           header52.setColspan(1);
/*  7754 */           tbl14.setWidthPercentage(105.0F);
/*  7755 */           tbl14.addCell(header50);
/*  7756 */           tbl14.addCell(header51);
/*  7757 */           tbl14.addCell(header52);
/*  7758 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  7760 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  7763 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  7764 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + locador + "  -Nº Título : " + titulo + "   Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  7765 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7766 */           header53.setHorizontalAlignment(1);
/*  7767 */           header53.setColspan(1);
/*       */           
/*  7769 */           tbl15.setWidthPercentage(105.0F);
/*  7770 */           tbl15.addCell(header53);
/*       */           
/*  7772 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  7774 */           PdfPTable tbl6 = new PdfPTable(2);
/*  7775 */           tbl6.setWidthPercentage(105.0F);
/*  7776 */           imagem1.setAlignment(1);
/*       */           
/*  7778 */           documentoPDF.add((Element)imagem1);
/*  7779 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  7781 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  7782 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  7783 */           header30.setHorizontalAlignment(1);
/*  7784 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  7785 */           header30.setColspan(1);
/*       */           
/*  7787 */           tbl20.setWidthPercentage(105.0F);
/*  7788 */           tbl20.addCell(header30);
/*       */           
/*  7790 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  7792 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  7793 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador + "    -  Nº Título :" + titulo, myfont));
/*  7794 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  7795 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  7796 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  7797 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7798 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7799 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  7800 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7802 */           header20.setColspan(1);
/*  7803 */           header21.setColspan(1);
/*  7804 */           header22.setColspan(1);
/*  7805 */           header23.setColspan(1);
/*       */           
/*  7807 */           tbl7.setWidthPercentage(105.0F);
/*  7808 */           tbl7.addCell(header20);
/*  7809 */           tbl7.addCell(header21);
/*  7810 */           tbl7.addCell(header22);
/*  7811 */           tbl7.addCell(header23);
/*       */           
/*  7813 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  7815 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  7816 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  7817 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  7819 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  7820 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7822 */           header24.setColspan(1);
/*  7823 */           header25.setColspan(1);
/*       */           
/*  7825 */           tbl8.setWidthPercentage(105.0F);
/*  7826 */           tbl8.addCell(header24);
/*  7827 */           tbl8.addCell(header25);
/*  7828 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  7830 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  7833 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  7834 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  7835 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  7837 */           header28.setHorizontalAlignment(1);
/*  7838 */           header29.setHorizontalAlignment(1);
/*  7839 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  7840 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  7842 */           header28.setColspan(1);
/*  7843 */           header29.setColspan(1);
/*       */           
/*  7845 */           tbl9.setWidthPercentage(105.0F);
/*  7846 */           tbl9.addCell(header28);
/*  7847 */           tbl9.addCell(header29);
/*  7848 */           documentoPDF.add((Element)tbl9);
/*  7849 */           documentoPDF.close();
/*       */           
/*  7851 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIO_CART4L18B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  7856 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  7859 */       } catch (SQLException e) {
/*       */         
/*  7861 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void scooterSocio9B() throws SQLException, IOException, DocumentException {
/*  7870 */     String caminhoImagens = this.lblCamImg.getText();
/*  7871 */     String valorScooter9B = this.lblScooter9b.getText();
/*       */     
/*  7873 */     ImageIcon icon = new ImageIcon(caminhoImagens + "scooterJoptinPane9Bsocio.jpg");
/*       */     
/*  7875 */     JTextField Valor = new JTextField(valorScooter9B);
/*  7876 */     JTextField Socio = new JTextField("Associado");
/*  7877 */     JTextField Titulo = new JTextField("");
/*  7878 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  7880 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO ", Socio, "Nº TITULO", Titulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  7884 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "SCOOTER ELÉTRICA - (9 BURACOS)", 2);
/*       */     
/*  7886 */     String[] optionsPag1 = { "LANÇAR NA MENSALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS " };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  7892 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  7893 */     pg.setSelectedIndex(0);
/*  7894 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  7897 */     String formaDePagamento = selpg.toString();
/*  7898 */     String veiculo = "SCOOTER ELÉTRICA";
/*  7899 */     String percurso = "(NOVE) 9 BURACOS";
/*  7900 */     String observacao = Observacao.getText();
/*  7901 */     String titulo = Titulo.getText();
/*       */     
/*  7903 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  7905 */     Random N2 = new Random();
/*  7906 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  7908 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  7910 */     if (option == 0) {
/*       */       
/*  7912 */       String sql = "INSERT INTO veiculos_eletricos_socios (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACAO,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*  7914 */       if (Socio.getText().isEmpty()) {
/*  7915 */         JOptionPane.showMessageDialog(null, "Digite o nome do sócio", "Erro no lançamento", 0);
/*  7916 */         scooterSocio9B();
/*  7917 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*  7919 */       if (Titulo.getText().isEmpty()) {
/*  7920 */         JOptionPane.showMessageDialog(null, "Digite o Título do sócio", "Erro no lançamento", 0);
/*  7921 */         scooterSocio9B();
/*  7922 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       try {
/*  7925 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  7927 */         this.pst.setString(1, veiculo);
/*  7928 */         this.pst.setString(2, percurso);
/*  7929 */         this.pst.setString(3, Valor.getText());
/*  7930 */         this.pst.setString(4, formaDePagamento);
/*  7931 */         this.pst.setString(5, Socio.getText());
/*  7932 */         this.pst.setString(6, Titulo.getText());
/*  7933 */         this.pst.setString(7, this.jLabel21.getText());
/*  7934 */         this.pst.setString(8, this.jLabel22.getText());
/*  7935 */         this.pst.setString(9, Observacao.getText());
/*  7936 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/*  7938 */         int resultado = this.pst.executeUpdate();
/*  7939 */         if (resultado == 1)
/*       */         {
/*  7941 */           String dt = this.jLabel21.getText();
/*  7942 */           String hr = this.jLabel22.getText();
/*  7943 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  7944 */           JOptionPane.showMessageDialog(null, icon, "SCOOTER ELÉTRICA - (9 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  7947 */           Document documentoPDF = new Document();
/*       */           
/*  7949 */           Date dia = new Date();
/*  7950 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  7951 */           String dataDia = formatar1.format(dia);
/*       */           
/*  7953 */           Date mes = new Date();
/*  7954 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  7955 */           String dataMes = formatar2.format(mes);
/*       */           
/*  7957 */           Date ano = new Date();
/*  7958 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  7959 */           String dataAno = formatar3.format(ano);
/*       */           
/*  7961 */           Date hora = new Date();
/*  7962 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  7963 */           String horarioLoc = formata.format(hora);
/*       */           
/*  7965 */           String dT = this.jLabel21.getText();
/*  7966 */           String valor = Valor.getText();
/*  7967 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  7968 */           String locador = Socio.getText();
/*  7969 */           String Pontilhado = ".............................................................................";
/*       */           
/*  7971 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIO_SCOOTER9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  7976 */           documentoPDF.open();
/*       */           
/*  7978 */           Font myfont = new Font();
/*  7979 */           myfont.setStyle(0);
/*  7980 */           myfont.setSize(9.0F);
/*       */           
/*  7982 */           Font myfont1 = new Font();
/*  7983 */           myfont1.setStyle(1);
/*  7984 */           myfont1.setSize(11.0F);
/*       */           
/*  7986 */           Font myfont2 = new Font();
/*  7987 */           myfont2.setStyle(0);
/*  7988 */           myfont2.setSize(9.0F);
/*       */           
/*  7990 */           Font myfont3 = new Font();
/*  7991 */           myfont3.setStyle(1);
/*  7992 */           myfont3.setColor(204, 89, 51);
/*  7993 */           myfont3.setSize(9.0F);
/*       */           
/*  7995 */           Font myfont4 = new Font();
/*  7996 */           myfont4.setStyle(1);
/*  7997 */           myfont4.setSize(14.0F);
/*       */           
/*  7999 */           Font myfont5 = new Font();
/*  8000 */           myfont5.setStyle(0);
/*  8001 */           myfont5.setSize(11.0F);
/*       */           
/*  8003 */           Font myfont6 = new Font();
/*  8004 */           myfont6.setStyle(1);
/*  8005 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  8008 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  8012 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCartScooter9B.png");
/*  8013 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "scooterImgTermo.png");
/*  8014 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  8018 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  8019 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  8020 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  8022 */           documentoPDF.newPage();
/*       */           
/*  8024 */           PdfPTable tbl = new PdfPTable(1);
/*  8025 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  8027 */           imagem1.setAlignment(1);
/*       */           
/*  8029 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  8031 */           documentoPDF.add((Element)tbl);
/*       */           
/*  8033 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8034 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador, myfont));
/*  8035 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  8036 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  8037 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  8038 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8039 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8040 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  8041 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8043 */           header0.setColspan(1);
/*  8044 */           header1.setColspan(1);
/*  8045 */           header2.setColspan(1);
/*  8046 */           header3.setColspan(1);
/*       */           
/*  8048 */           tbl1.setWidthPercentage(105.0F);
/*  8049 */           tbl1.addCell(header0);
/*  8050 */           tbl1.addCell(header1);
/*  8051 */           tbl1.addCell(header2);
/*  8052 */           tbl1.addCell(header3);
/*       */           
/*  8054 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  8056 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8057 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  8058 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  8060 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  8061 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8063 */           header16.setColspan(1);
/*  8064 */           header17.setColspan(1);
/*       */           
/*  8066 */           tbl2.setWidthPercentage(105.0F);
/*  8067 */           tbl2.addCell(header16);
/*  8068 */           tbl2.addCell(header17);
/*       */           
/*  8070 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  8072 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  8075 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  8076 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE SCOOTER ELÉTRICA "));
/*       */           
/*  8078 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8079 */           header7.setHorizontalAlignment(1);
/*       */           
/*  8081 */           header7.setColspan(1);
/*       */           
/*  8083 */           tbl3.setWidthPercentage(105.0F);
/*  8084 */           tbl3.addCell(header7);
/*       */           
/*  8086 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  8088 */           PdfPTable tbl4 = new PdfPTable(1);
/*  8089 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  8091 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  8093 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  8095 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  8097 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  8098 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do véiculo \n", myfont1));
/*  8099 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8100 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  8101 */           header46.setHorizontalAlignment(1);
/*  8102 */           header46.setColspan(1);
/*  8103 */           tbl10.setWidthPercentage(105.0F);
/*  8104 */           tbl10.addCell(header46);
/*  8105 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  8107 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  8108 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos meios de transporte nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  8109 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8110 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  8111 */           header47.setColspan(1);
/*  8112 */           tbl11.setWidthPercentage(105.0F);
/*  8113 */           tbl11.addCell(header47);
/*  8114 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  8116 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  8117 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O meio de transporte (Scooter elétrica) deverá ser devolvido no estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  8118 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8119 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  8120 */           header48.setColspan(1);
/*  8121 */           tbl12.setWidthPercentage(105.0F);
/*  8122 */           tbl12.addCell(header48);
/*  8123 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  8125 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  8126 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do veículo de transporte (Scooter elétrica), inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do meio de trasnporte.", myfont));
/*  8127 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8128 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  8129 */           header49.setColspan(1);
/*  8130 */           tbl13.setWidthPercentage(105.0F);
/*  8131 */           tbl13.addCell(header49);
/*  8132 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  8134 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  8137 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  8138 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do meio de transporte.", myfont));
/*  8139 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  8140 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  8142 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8143 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8144 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8145 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  8146 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  8147 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  8148 */           header50.setHorizontalAlignment(1);
/*  8149 */           header51.setHorizontalAlignment(1);
/*  8150 */           header52.setHorizontalAlignment(1);
/*  8151 */           header50.setColspan(1);
/*  8152 */           header51.setColspan(1);
/*  8153 */           header52.setColspan(1);
/*  8154 */           tbl14.setWidthPercentage(105.0F);
/*  8155 */           tbl14.addCell(header50);
/*  8156 */           tbl14.addCell(header51);
/*  8157 */           tbl14.addCell(header52);
/*  8158 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  8160 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  8163 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  8164 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + locador + "  -Nº Título : " + titulo + "   Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  8165 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8166 */           header53.setHorizontalAlignment(1);
/*  8167 */           header53.setColspan(1);
/*       */           
/*  8169 */           tbl15.setWidthPercentage(105.0F);
/*  8170 */           tbl15.addCell(header53);
/*       */           
/*  8172 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  8174 */           PdfPTable tbl6 = new PdfPTable(2);
/*  8175 */           tbl6.setWidthPercentage(105.0F);
/*  8176 */           imagem1.setAlignment(1);
/*       */           
/*  8178 */           documentoPDF.add((Element)imagem1);
/*  8179 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  8181 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  8182 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  8183 */           header30.setHorizontalAlignment(1);
/*  8184 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8185 */           header30.setColspan(1);
/*       */           
/*  8187 */           tbl20.setWidthPercentage(105.0F);
/*  8188 */           tbl20.addCell(header30);
/*       */           
/*  8190 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  8192 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8193 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador + "    -  Nº Título :" + titulo, myfont));
/*  8194 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  8195 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  8196 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  8197 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8198 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8199 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  8200 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8202 */           header20.setColspan(1);
/*  8203 */           header21.setColspan(1);
/*  8204 */           header22.setColspan(1);
/*  8205 */           header23.setColspan(1);
/*       */           
/*  8207 */           tbl7.setWidthPercentage(105.0F);
/*  8208 */           tbl7.addCell(header20);
/*  8209 */           tbl7.addCell(header21);
/*  8210 */           tbl7.addCell(header22);
/*  8211 */           tbl7.addCell(header23);
/*       */           
/*  8213 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  8215 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8216 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  8217 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  8219 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  8220 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8222 */           header24.setColspan(1);
/*  8223 */           header25.setColspan(1);
/*       */           
/*  8225 */           tbl8.setWidthPercentage(105.0F);
/*  8226 */           tbl8.addCell(header24);
/*  8227 */           tbl8.addCell(header25);
/*  8228 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  8230 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  8233 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  8234 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  8235 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  8237 */           header28.setHorizontalAlignment(1);
/*  8238 */           header29.setHorizontalAlignment(1);
/*  8239 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8240 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8242 */           header28.setColspan(1);
/*  8243 */           header29.setColspan(1);
/*       */           
/*  8245 */           tbl9.setWidthPercentage(105.0F);
/*  8246 */           tbl9.addCell(header28);
/*  8247 */           tbl9.addCell(header29);
/*  8248 */           documentoPDF.add((Element)tbl9);
/*  8249 */           documentoPDF.close();
/*       */           
/*  8251 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIO_SCOOTER9B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  8256 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  8259 */       } catch (SQLException e) {
/*       */         
/*  8261 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void scooterSocio18B() throws SQLException, IOException, DocumentException {
/*  8270 */     String caminhoImagens = this.lblCamImg.getText();
/*  8271 */     String valorScooter18B = this.lblScooter18b.getText();
/*       */     
/*  8273 */     ImageIcon icon = new ImageIcon(caminhoImagens + "scooterJoptinPane18Bsocio.jpg");
/*       */     
/*  8275 */     JTextField Valor = new JTextField(valorScooter18B);
/*  8276 */     JTextField Socio = new JTextField("Associado");
/*  8277 */     JTextField Titulo = new JTextField("");
/*  8278 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  8280 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO ", Socio, "Nº TITULO", Titulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  8284 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "SCOOTER ELÉTRICA - (18 BURACOS)", 2);
/*       */     
/*  8286 */     String[] optionsPag1 = { "LANÇAR NA MENSALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS " };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8292 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  8293 */     pg.setSelectedIndex(0);
/*  8294 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  8297 */     String formaDePagamento = selpg.toString();
/*  8298 */     String veiculo = "SCOOTER ELÉTRICA";
/*  8299 */     String percurso = "(DEZOITO) 18 BURACOS";
/*  8300 */     String observacao = Observacao.getText();
/*  8301 */     String titulo = Titulo.getText();
/*       */     
/*  8303 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  8305 */     Random N2 = new Random();
/*  8306 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  8308 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  8310 */     if (option == 0) {
/*       */       
/*  8312 */       String sql = "INSERT INTO veiculos_eletricos_socios (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACAO,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*  8314 */       if (Socio.getText().isEmpty()) {
/*  8315 */         JOptionPane.showMessageDialog(null, "Digite o nome do sócio", "Erro no lançamento", 0);
/*  8316 */         scooterSocio18B();
/*  8317 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*  8319 */       if (Titulo.getText().isEmpty()) {
/*  8320 */         JOptionPane.showMessageDialog(null, "Digite o Título do sócio", "Erro no lançamento", 0);
/*  8321 */         scooterSocio18B();
/*  8322 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       try {
/*  8325 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  8327 */         this.pst.setString(1, veiculo);
/*  8328 */         this.pst.setString(2, percurso);
/*  8329 */         this.pst.setString(3, Valor.getText());
/*  8330 */         this.pst.setString(4, formaDePagamento);
/*  8331 */         this.pst.setString(5, Socio.getText());
/*  8332 */         this.pst.setString(6, Titulo.getText());
/*  8333 */         this.pst.setString(7, this.jLabel21.getText());
/*  8334 */         this.pst.setString(8, this.jLabel22.getText());
/*  8335 */         this.pst.setString(9, Observacao.getText());
/*  8336 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/*  8338 */         int resultado = this.pst.executeUpdate();
/*  8339 */         if (resultado == 1)
/*       */         {
/*  8341 */           String dt = this.jLabel21.getText();
/*  8342 */           String hr = this.jLabel22.getText();
/*  8343 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  8344 */           JOptionPane.showMessageDialog(null, icon, "SCOOTER ELÉTRICA - (18 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  8347 */           Document documentoPDF = new Document();
/*       */           
/*  8349 */           Date dia = new Date();
/*  8350 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  8351 */           String dataDia = formatar1.format(dia);
/*       */           
/*  8353 */           Date mes = new Date();
/*  8354 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  8355 */           String dataMes = formatar2.format(mes);
/*       */           
/*  8357 */           Date ano = new Date();
/*  8358 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  8359 */           String dataAno = formatar3.format(ano);
/*       */           
/*  8361 */           Date hora = new Date();
/*  8362 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  8363 */           String horarioLoc = formata.format(hora);
/*       */           
/*  8365 */           String dT = this.jLabel21.getText();
/*  8366 */           String valor = Valor.getText();
/*  8367 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  8368 */           String locador = Socio.getText();
/*  8369 */           String Pontilhado = ".............................................................................";
/*       */           
/*  8371 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIO_SCOOTER18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  8376 */           documentoPDF.open();
/*       */           
/*  8378 */           Font myfont = new Font();
/*  8379 */           myfont.setStyle(0);
/*  8380 */           myfont.setSize(9.0F);
/*       */           
/*  8382 */           Font myfont1 = new Font();
/*  8383 */           myfont1.setStyle(1);
/*  8384 */           myfont1.setSize(11.0F);
/*       */           
/*  8386 */           Font myfont2 = new Font();
/*  8387 */           myfont2.setStyle(0);
/*  8388 */           myfont2.setSize(9.0F);
/*       */           
/*  8390 */           Font myfont3 = new Font();
/*  8391 */           myfont3.setStyle(1);
/*  8392 */           myfont3.setColor(204, 89, 51);
/*  8393 */           myfont3.setSize(9.0F);
/*       */           
/*  8395 */           Font myfont4 = new Font();
/*  8396 */           myfont4.setStyle(1);
/*  8397 */           myfont4.setSize(14.0F);
/*       */           
/*  8399 */           Font myfont5 = new Font();
/*  8400 */           myfont5.setStyle(0);
/*  8401 */           myfont5.setSize(11.0F);
/*       */           
/*  8403 */           Font myfont6 = new Font();
/*  8404 */           myfont6.setStyle(1);
/*  8405 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  8408 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  8412 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCartScooter18B.png");
/*  8413 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "scooterImgTermo.png");
/*  8414 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  8418 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  8419 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  8420 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  8422 */           documentoPDF.newPage();
/*       */           
/*  8424 */           PdfPTable tbl = new PdfPTable(1);
/*  8425 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  8427 */           imagem1.setAlignment(1);
/*       */           
/*  8429 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  8431 */           documentoPDF.add((Element)tbl);
/*       */           
/*  8433 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8434 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador, myfont));
/*  8435 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  8436 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  8437 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  8438 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8439 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8440 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  8441 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8443 */           header0.setColspan(1);
/*  8444 */           header1.setColspan(1);
/*  8445 */           header2.setColspan(1);
/*  8446 */           header3.setColspan(1);
/*       */           
/*  8448 */           tbl1.setWidthPercentage(105.0F);
/*  8449 */           tbl1.addCell(header0);
/*  8450 */           tbl1.addCell(header1);
/*  8451 */           tbl1.addCell(header2);
/*  8452 */           tbl1.addCell(header3);
/*       */           
/*  8454 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  8456 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8457 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  8458 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  8460 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  8461 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8463 */           header16.setColspan(1);
/*  8464 */           header17.setColspan(1);
/*       */           
/*  8466 */           tbl2.setWidthPercentage(105.0F);
/*  8467 */           tbl2.addCell(header16);
/*  8468 */           tbl2.addCell(header17);
/*       */           
/*  8470 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  8472 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  8475 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  8476 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE SCOOTER ELÉTRICA "));
/*       */           
/*  8478 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8479 */           header7.setHorizontalAlignment(1);
/*       */           
/*  8481 */           header7.setColspan(1);
/*       */           
/*  8483 */           tbl3.setWidthPercentage(105.0F);
/*  8484 */           tbl3.addCell(header7);
/*       */           
/*  8486 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  8488 */           PdfPTable tbl4 = new PdfPTable(1);
/*  8489 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  8491 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  8493 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  8495 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  8497 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  8498 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do véiculo \n", myfont1));
/*  8499 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8500 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  8501 */           header46.setHorizontalAlignment(1);
/*  8502 */           header46.setColspan(1);
/*  8503 */           tbl10.setWidthPercentage(105.0F);
/*  8504 */           tbl10.addCell(header46);
/*  8505 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  8507 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  8508 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos meios de transporte nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  8509 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8510 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  8511 */           header47.setColspan(1);
/*  8512 */           tbl11.setWidthPercentage(105.0F);
/*  8513 */           tbl11.addCell(header47);
/*  8514 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  8516 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  8517 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O meio de transporte (Scooter elétrica) deverá ser devolvido no estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  8518 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8519 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  8520 */           header48.setColspan(1);
/*  8521 */           tbl12.setWidthPercentage(105.0F);
/*  8522 */           tbl12.addCell(header48);
/*  8523 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  8525 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  8526 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do veículo de transporte (Scooter elétrica), inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do meio de trasnporte.", myfont));
/*  8527 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8528 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  8529 */           header49.setColspan(1);
/*  8530 */           tbl13.setWidthPercentage(105.0F);
/*  8531 */           tbl13.addCell(header49);
/*  8532 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  8534 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  8537 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  8538 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do meio de transporte.", myfont));
/*  8539 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  8540 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  8542 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8543 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8544 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8545 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  8546 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  8547 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  8548 */           header50.setHorizontalAlignment(1);
/*  8549 */           header51.setHorizontalAlignment(1);
/*  8550 */           header52.setHorizontalAlignment(1);
/*  8551 */           header50.setColspan(1);
/*  8552 */           header51.setColspan(1);
/*  8553 */           header52.setColspan(1);
/*  8554 */           tbl14.setWidthPercentage(105.0F);
/*  8555 */           tbl14.addCell(header50);
/*  8556 */           tbl14.addCell(header51);
/*  8557 */           tbl14.addCell(header52);
/*  8558 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  8560 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  8563 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  8564 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + locador + "  -Nº Título : " + titulo + "   Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  8565 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8566 */           header53.setHorizontalAlignment(1);
/*  8567 */           header53.setColspan(1);
/*       */           
/*  8569 */           tbl15.setWidthPercentage(105.0F);
/*  8570 */           tbl15.addCell(header53);
/*       */           
/*  8572 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  8574 */           PdfPTable tbl6 = new PdfPTable(2);
/*  8575 */           tbl6.setWidthPercentage(105.0F);
/*  8576 */           imagem1.setAlignment(1);
/*       */           
/*  8578 */           documentoPDF.add((Element)imagem1);
/*  8579 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  8581 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  8582 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  8583 */           header30.setHorizontalAlignment(1);
/*  8584 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8585 */           header30.setColspan(1);
/*       */           
/*  8587 */           tbl20.setWidthPercentage(105.0F);
/*  8588 */           tbl20.addCell(header30);
/*       */           
/*  8590 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  8592 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8593 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador + "    -  Nº Título :" + titulo, myfont));
/*  8594 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  8595 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  8596 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  8597 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8598 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8599 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  8600 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8602 */           header20.setColspan(1);
/*  8603 */           header21.setColspan(1);
/*  8604 */           header22.setColspan(1);
/*  8605 */           header23.setColspan(1);
/*       */           
/*  8607 */           tbl7.setWidthPercentage(105.0F);
/*  8608 */           tbl7.addCell(header20);
/*  8609 */           tbl7.addCell(header21);
/*  8610 */           tbl7.addCell(header22);
/*  8611 */           tbl7.addCell(header23);
/*       */           
/*  8613 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  8615 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8616 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  8617 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  8619 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  8620 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8622 */           header24.setColspan(1);
/*  8623 */           header25.setColspan(1);
/*       */           
/*  8625 */           tbl8.setWidthPercentage(105.0F);
/*  8626 */           tbl8.addCell(header24);
/*  8627 */           tbl8.addCell(header25);
/*  8628 */           documentoPDF.add((Element)tbl8);
/*       */           
/*  8630 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  8633 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  8634 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  8635 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  8637 */           header28.setHorizontalAlignment(1);
/*  8638 */           header29.setHorizontalAlignment(1);
/*  8639 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8640 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8642 */           header28.setColspan(1);
/*  8643 */           header29.setColspan(1);
/*       */           
/*  8645 */           tbl9.setWidthPercentage(105.0F);
/*  8646 */           tbl9.addCell(header28);
/*  8647 */           tbl9.addCell(header29);
/*  8648 */           documentoPDF.add((Element)tbl9);
/*  8649 */           documentoPDF.close();
/*       */           
/*  8651 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIO_SCOOTER18B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  8656 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  8659 */       } catch (SQLException e) {
/*       */         
/*  8661 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void tricicloSocio9B() throws SQLException, IOException, DocumentException {
/*  8670 */     String caminhoImagens = this.lblCamImg.getText();
/*  8671 */     String valorTriciclo9B = this.lblTriciclo9b.getText();
/*       */     
/*  8673 */     ImageIcon icon = new ImageIcon(caminhoImagens + "tricicloJoptinPane9Bsocio.jpg");
/*       */     
/*  8675 */     JTextField Valor = new JTextField(valorTriciclo9B);
/*  8676 */     JTextField Socio = new JTextField("Associado");
/*  8677 */     JTextField Titulo = new JTextField("");
/*  8678 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  8680 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO ", Socio, "Nº TITULO", Titulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  8684 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "TRICICLO ELÉTRICO- (9 BURACOS)", 2);
/*       */     
/*  8686 */     String[] optionsPag1 = { "LANÇAR NA MENSALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS " };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  8692 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  8693 */     pg.setSelectedIndex(0);
/*  8694 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  8697 */     String formaDePagamento = selpg.toString();
/*  8698 */     String veiculo = "TRICICLO ELÉTRICO";
/*  8699 */     String percurso = "(NOVE) 9 BURACOS";
/*  8700 */     String observacao = Observacao.getText();
/*  8701 */     String titulo = Titulo.getText();
/*       */     
/*  8703 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  8705 */     Random N2 = new Random();
/*  8706 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  8708 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  8710 */     if (option == 0) {
/*       */       
/*  8712 */       String sql = "INSERT INTO veiculos_eletricos_socios (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACAO,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*  8714 */       if (Socio.getText().isEmpty()) {
/*  8715 */         JOptionPane.showMessageDialog(null, "Digite o nome do sócio", "Erro no lançamento", 0);
/*  8716 */         tricicloSocio9B();
/*  8717 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*  8719 */       if (Titulo.getText().isEmpty()) {
/*  8720 */         JOptionPane.showMessageDialog(null, "Digite o Título do sócio", "Erro no lançamento", 0);
/*  8721 */         tricicloSocio9B();
/*  8722 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       try {
/*  8725 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  8727 */         this.pst.setString(1, veiculo);
/*  8728 */         this.pst.setString(2, percurso);
/*  8729 */         this.pst.setString(3, Valor.getText());
/*  8730 */         this.pst.setString(4, formaDePagamento);
/*  8731 */         this.pst.setString(5, Socio.getText());
/*  8732 */         this.pst.setString(6, Titulo.getText());
/*  8733 */         this.pst.setString(7, this.jLabel21.getText());
/*  8734 */         this.pst.setString(8, this.jLabel22.getText());
/*  8735 */         this.pst.setString(9, Observacao.getText());
/*  8736 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/*  8738 */         int resultado = this.pst.executeUpdate();
/*  8739 */         if (resultado == 1)
/*       */         {
/*  8741 */           String dt = this.jLabel21.getText();
/*  8742 */           String hr = this.jLabel22.getText();
/*  8743 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  8744 */           JOptionPane.showMessageDialog(null, icon, "TRICICLO ELÉTRICO - (9 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  8747 */           Document documentoPDF = new Document();
/*       */           
/*  8749 */           Date dia = new Date();
/*  8750 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  8751 */           String dataDia = formatar1.format(dia);
/*       */           
/*  8753 */           Date mes = new Date();
/*  8754 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  8755 */           String dataMes = formatar2.format(mes);
/*       */           
/*  8757 */           Date ano = new Date();
/*  8758 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  8759 */           String dataAno = formatar3.format(ano);
/*       */           
/*  8761 */           Date hora = new Date();
/*  8762 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  8763 */           String horarioLoc = formata.format(hora);
/*       */           
/*  8765 */           String dT = this.jLabel21.getText();
/*  8766 */           String valor = Valor.getText();
/*  8767 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  8768 */           String locador = Socio.getText();
/*  8769 */           String Pontilhado = ".............................................................................";
/*       */           
/*  8771 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIO_TRICICLO9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  8776 */           documentoPDF.open();
/*       */           
/*  8778 */           Font myfont = new Font();
/*  8779 */           myfont.setStyle(0);
/*  8780 */           myfont.setSize(9.0F);
/*       */           
/*  8782 */           Font myfont1 = new Font();
/*  8783 */           myfont1.setStyle(1);
/*  8784 */           myfont1.setSize(11.0F);
/*       */           
/*  8786 */           Font myfont2 = new Font();
/*  8787 */           myfont2.setStyle(0);
/*  8788 */           myfont2.setSize(9.0F);
/*       */           
/*  8790 */           Font myfont3 = new Font();
/*  8791 */           myfont3.setStyle(1);
/*  8792 */           myfont3.setColor(204, 89, 51);
/*  8793 */           myfont3.setSize(9.0F);
/*       */           
/*  8795 */           Font myfont4 = new Font();
/*  8796 */           myfont4.setStyle(1);
/*  8797 */           myfont4.setSize(14.0F);
/*       */           
/*  8799 */           Font myfont5 = new Font();
/*  8800 */           myfont5.setStyle(0);
/*  8801 */           myfont5.setSize(11.0F);
/*       */           
/*  8803 */           Font myfont6 = new Font();
/*  8804 */           myfont6.setStyle(1);
/*  8805 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  8808 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  8812 */           Image imagem1 = Image.getInstance(caminhoImagens + "recibotriciclo9B.png");
/*  8813 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "tricicloTermo.png");
/*  8814 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  8818 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  8819 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  8820 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  8822 */           documentoPDF.newPage();
/*       */           
/*  8824 */           PdfPTable tbl = new PdfPTable(1);
/*  8825 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  8827 */           imagem1.setAlignment(1);
/*       */           
/*  8829 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  8831 */           documentoPDF.add((Element)tbl);
/*       */           
/*  8833 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8834 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador, myfont));
/*  8835 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  8836 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  8837 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  8838 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8839 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8840 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  8841 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8843 */           header0.setColspan(1);
/*  8844 */           header1.setColspan(1);
/*  8845 */           header2.setColspan(1);
/*  8846 */           header3.setColspan(1);
/*       */           
/*  8848 */           tbl1.setWidthPercentage(105.0F);
/*  8849 */           tbl1.addCell(header0);
/*  8850 */           tbl1.addCell(header1);
/*  8851 */           tbl1.addCell(header2);
/*  8852 */           tbl1.addCell(header3);
/*       */           
/*  8854 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  8856 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8857 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  8858 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  8860 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  8861 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  8863 */           header16.setColspan(1);
/*  8864 */           header17.setColspan(1);
/*       */           
/*  8866 */           tbl2.setWidthPercentage(105.0F);
/*  8867 */           tbl2.addCell(header16);
/*  8868 */           tbl2.addCell(header17);
/*       */           
/*  8870 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  8872 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  8875 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  8876 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE TRICICLO ELÉTRICO "));
/*       */           
/*  8878 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8879 */           header7.setHorizontalAlignment(1);
/*       */           
/*  8881 */           header7.setColspan(1);
/*       */           
/*  8883 */           tbl3.setWidthPercentage(105.0F);
/*  8884 */           tbl3.addCell(header7);
/*       */           
/*  8886 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  8888 */           PdfPTable tbl4 = new PdfPTable(1);
/*  8889 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  8891 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  8893 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  8895 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  8897 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  8898 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do véiculo \n", myfont1));
/*  8899 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8900 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  8901 */           header46.setHorizontalAlignment(1);
/*  8902 */           header46.setColspan(1);
/*  8903 */           tbl10.setWidthPercentage(105.0F);
/*  8904 */           tbl10.addCell(header46);
/*  8905 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  8907 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  8908 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos meios de transporte nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  8909 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8910 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  8911 */           header47.setColspan(1);
/*  8912 */           tbl11.setWidthPercentage(105.0F);
/*  8913 */           tbl11.addCell(header47);
/*  8914 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  8916 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  8917 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O meio de transporte (Triciclo elétrico) deverá ser devolvido no estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  8918 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8919 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  8920 */           header48.setColspan(1);
/*  8921 */           tbl12.setWidthPercentage(105.0F);
/*  8922 */           tbl12.addCell(header48);
/*  8923 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  8925 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  8926 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do veículo de transporte (Triciclo elétrico), inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do meio de trasnporte.", myfont));
/*  8927 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8928 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  8929 */           header49.setColspan(1);
/*  8930 */           tbl13.setWidthPercentage(105.0F);
/*  8931 */           tbl13.addCell(header49);
/*  8932 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  8934 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  8937 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  8938 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do meio de transporte.", myfont));
/*  8939 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  8940 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  8942 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8943 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8944 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8945 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  8946 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  8947 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  8948 */           header50.setHorizontalAlignment(1);
/*  8949 */           header51.setHorizontalAlignment(1);
/*  8950 */           header52.setHorizontalAlignment(1);
/*  8951 */           header50.setColspan(1);
/*  8952 */           header51.setColspan(1);
/*  8953 */           header52.setColspan(1);
/*  8954 */           tbl14.setWidthPercentage(105.0F);
/*  8955 */           tbl14.addCell(header50);
/*  8956 */           tbl14.addCell(header51);
/*  8957 */           tbl14.addCell(header52);
/*  8958 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  8960 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  8963 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  8964 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + locador + "  -Nº Título : " + titulo + "   Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  8965 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8966 */           header53.setHorizontalAlignment(1);
/*  8967 */           header53.setColspan(1);
/*       */           
/*  8969 */           tbl15.setWidthPercentage(105.0F);
/*  8970 */           tbl15.addCell(header53);
/*       */           
/*  8972 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  8974 */           PdfPTable tbl6 = new PdfPTable(2);
/*  8975 */           tbl6.setWidthPercentage(105.0F);
/*  8976 */           imagem1.setAlignment(1);
/*       */           
/*  8978 */           documentoPDF.add((Element)imagem1);
/*  8979 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  8981 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  8982 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  8983 */           header30.setHorizontalAlignment(1);
/*  8984 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  8985 */           header30.setColspan(1);
/*       */           
/*  8987 */           tbl20.setWidthPercentage(105.0F);
/*  8988 */           tbl20.addCell(header30);
/*       */           
/*  8990 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  8992 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  8993 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador + "    -  Nº Título :" + titulo, myfont));
/*  8994 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  8995 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  8996 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  8997 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8998 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  8999 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9000 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9002 */           header20.setColspan(1);
/*  9003 */           header21.setColspan(1);
/*  9004 */           header22.setColspan(1);
/*  9005 */           header23.setColspan(1);
/*       */           
/*  9007 */           tbl7.setWidthPercentage(105.0F);
/*  9008 */           tbl7.addCell(header20);
/*  9009 */           tbl7.addCell(header21);
/*  9010 */           tbl7.addCell(header22);
/*  9011 */           tbl7.addCell(header23);
/*       */           
/*  9013 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  9015 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  9016 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  9017 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  9019 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9020 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9022 */           header24.setColspan(1);
/*  9023 */           header25.setColspan(1);
/*       */           
/*  9025 */           tbl8.setWidthPercentage(105.0F);
/*  9026 */           tbl8.addCell(header24);
/*  9027 */           tbl8.addCell(header25);
/*  9028 */           documentoPDF.add((Element)tbl8);
/*  9029 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  9032 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  9033 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  9034 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  9036 */           header28.setHorizontalAlignment(1);
/*  9037 */           header29.setHorizontalAlignment(1);
/*  9038 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9039 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9041 */           header28.setColspan(1);
/*  9042 */           header29.setColspan(1);
/*       */           
/*  9044 */           tbl9.setWidthPercentage(105.0F);
/*  9045 */           tbl9.addCell(header28);
/*  9046 */           tbl9.addCell(header29);
/*  9047 */           documentoPDF.add((Element)tbl9);
/*  9048 */           documentoPDF.close();
/*       */           
/*  9050 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIO_TRICICLO9B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  9055 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  9058 */       } catch (SQLException e) {
/*       */         
/*  9060 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void tricicloSocio18B() throws SQLException, IOException, DocumentException {
/*  9069 */     String caminhoImagens = this.lblCamImg.getText();
/*  9070 */     String valorTriciclo18B = this.lblTriciclo18b.getText();
/*       */     
/*  9072 */     ImageIcon icon = new ImageIcon(caminhoImagens + "tricicloJoptinPane18Bsocio.jpg");
/*       */     
/*  9074 */     JTextField Valor = new JTextField(valorTriciclo18B);
/*  9075 */     JTextField Socio = new JTextField("Associado");
/*  9076 */     JTextField Titulo = new JTextField("");
/*  9077 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  9079 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO ", Socio, "Nº TITULO", Titulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  9083 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "TRICICLO ELÉTRICO- (18 BURACOS)", 2);
/*       */     
/*  9085 */     String[] optionsPag1 = { "LANÇAR NA MENSALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS " };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9091 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  9092 */     pg.setSelectedIndex(0);
/*  9093 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  9096 */     String formaDePagamento = selpg.toString();
/*  9097 */     String veiculo = "TRICICLO ELÉTRICO";
/*  9098 */     String percurso = "(DEZOITO) 18 BURACOS";
/*  9099 */     String observacao = Observacao.getText();
/*  9100 */     String titulo = Titulo.getText();
/*       */     
/*  9102 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  9104 */     Random N2 = new Random();
/*  9105 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  9107 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  9109 */     if (option == 0) {
/*       */       
/*  9111 */       String sql = "INSERT INTO veiculos_eletricos_socios (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACAO,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*  9113 */       if (Socio.getText().isEmpty()) {
/*  9114 */         JOptionPane.showMessageDialog(null, "Digite o nome do sócio", "Erro no lançamento", 0);
/*  9115 */         tricicloSocio18B();
/*  9116 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*  9118 */       if (Titulo.getText().isEmpty()) {
/*  9119 */         JOptionPane.showMessageDialog(null, "Digite o Título do sócio", "Erro no lançamento", 0);
/*  9120 */         tricicloSocio18B();
/*  9121 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       try {
/*  9124 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  9126 */         this.pst.setString(1, veiculo);
/*  9127 */         this.pst.setString(2, percurso);
/*  9128 */         this.pst.setString(3, Valor.getText());
/*  9129 */         this.pst.setString(4, formaDePagamento);
/*  9130 */         this.pst.setString(5, Socio.getText());
/*  9131 */         this.pst.setString(6, Titulo.getText());
/*  9132 */         this.pst.setString(7, this.jLabel21.getText());
/*  9133 */         this.pst.setString(8, this.jLabel22.getText());
/*  9134 */         this.pst.setString(9, Observacao.getText());
/*  9135 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/*  9137 */         int resultado = this.pst.executeUpdate();
/*  9138 */         if (resultado == 1)
/*       */         {
/*  9140 */           String dt = this.jLabel21.getText();
/*  9141 */           String hr = this.jLabel22.getText();
/*  9142 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  9143 */           JOptionPane.showMessageDialog(null, icon, "TRICICLO ELÉTRICO - (18 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/*  9146 */           Document documentoPDF = new Document();
/*       */           
/*  9148 */           Date dia = new Date();
/*  9149 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  9150 */           String dataDia = formatar1.format(dia);
/*       */           
/*  9152 */           Date mes = new Date();
/*  9153 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  9154 */           String dataMes = formatar2.format(mes);
/*       */           
/*  9156 */           Date ano = new Date();
/*  9157 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  9158 */           String dataAno = formatar3.format(ano);
/*       */           
/*  9160 */           Date hora = new Date();
/*  9161 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  9162 */           String horarioLoc = formata.format(hora);
/*       */           
/*  9164 */           String dT = this.jLabel21.getText();
/*  9165 */           String valor = Valor.getText();
/*  9166 */           String caminhoRecibo = this.lblGolfCarts.getText();
/*  9167 */           String locador = Socio.getText();
/*  9168 */           String Pontilhado = ".............................................................................";
/*       */           
/*  9170 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIO_TRICICLO18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/*  9175 */           documentoPDF.open();
/*       */           
/*  9177 */           Font myfont = new Font();
/*  9178 */           myfont.setStyle(0);
/*  9179 */           myfont.setSize(9.0F);
/*       */           
/*  9181 */           Font myfont1 = new Font();
/*  9182 */           myfont1.setStyle(1);
/*  9183 */           myfont1.setSize(11.0F);
/*       */           
/*  9185 */           Font myfont2 = new Font();
/*  9186 */           myfont2.setStyle(0);
/*  9187 */           myfont2.setSize(9.0F);
/*       */           
/*  9189 */           Font myfont3 = new Font();
/*  9190 */           myfont3.setStyle(1);
/*  9191 */           myfont3.setColor(204, 89, 51);
/*  9192 */           myfont3.setSize(9.0F);
/*       */           
/*  9194 */           Font myfont4 = new Font();
/*  9195 */           myfont4.setStyle(1);
/*  9196 */           myfont4.setSize(14.0F);
/*       */           
/*  9198 */           Font myfont5 = new Font();
/*  9199 */           myfont5.setStyle(0);
/*  9200 */           myfont5.setSize(11.0F);
/*       */           
/*  9202 */           Font myfont6 = new Font();
/*  9203 */           myfont6.setStyle(1);
/*  9204 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  9207 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  9211 */           Image imagem1 = Image.getInstance(caminhoImagens + "recibotriciclo18B.png");
/*  9212 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "tricicloTermo.png");
/*  9213 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  9217 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  9218 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/*  9219 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  9221 */           documentoPDF.newPage();
/*       */           
/*  9223 */           PdfPTable tbl = new PdfPTable(1);
/*  9224 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  9226 */           imagem1.setAlignment(1);
/*       */           
/*  9228 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  9230 */           documentoPDF.add((Element)tbl);
/*       */           
/*  9232 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  9233 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador, myfont));
/*  9234 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  9235 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  9236 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  9237 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9238 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9239 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9240 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9242 */           header0.setColspan(1);
/*  9243 */           header1.setColspan(1);
/*  9244 */           header2.setColspan(1);
/*  9245 */           header3.setColspan(1);
/*       */           
/*  9247 */           tbl1.setWidthPercentage(105.0F);
/*  9248 */           tbl1.addCell(header0);
/*  9249 */           tbl1.addCell(header1);
/*  9250 */           tbl1.addCell(header2);
/*  9251 */           tbl1.addCell(header3);
/*       */           
/*  9253 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  9255 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  9256 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  9257 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  9259 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9260 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9262 */           header16.setColspan(1);
/*  9263 */           header17.setColspan(1);
/*       */           
/*  9265 */           tbl2.setWidthPercentage(105.0F);
/*  9266 */           tbl2.addCell(header16);
/*  9267 */           tbl2.addCell(header17);
/*       */           
/*  9269 */           documentoPDF.add((Element)tbl2);
/*       */           
/*  9271 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/*  9274 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  9275 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE TRICICLO ELÉTRICO "));
/*       */           
/*  9277 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9278 */           header7.setHorizontalAlignment(1);
/*       */           
/*  9280 */           header7.setColspan(1);
/*       */           
/*  9282 */           tbl3.setWidthPercentage(105.0F);
/*  9283 */           tbl3.addCell(header7);
/*       */           
/*  9285 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  9287 */           PdfPTable tbl4 = new PdfPTable(1);
/*  9288 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  9290 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/*  9292 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/*  9294 */           documentoPDF.add((Element)tbl4);
/*       */           
/*  9296 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/*  9297 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do véiculo \n", myfont1));
/*  9298 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9299 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/*  9300 */           header46.setHorizontalAlignment(1);
/*  9301 */           header46.setColspan(1);
/*  9302 */           tbl10.setWidthPercentage(105.0F);
/*  9303 */           tbl10.addCell(header46);
/*  9304 */           documentoPDF.add((Element)tbl10);
/*       */           
/*  9306 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/*  9307 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos meios de transporte nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/*  9308 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9309 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/*  9310 */           header47.setColspan(1);
/*  9311 */           tbl11.setWidthPercentage(105.0F);
/*  9312 */           tbl11.addCell(header47);
/*  9313 */           documentoPDF.add((Element)tbl11);
/*       */           
/*  9315 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/*  9316 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O meio de transporte (Triciclo elétrico) deverá ser devolvido no estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/*  9317 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9318 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/*  9319 */           header48.setColspan(1);
/*  9320 */           tbl12.setWidthPercentage(105.0F);
/*  9321 */           tbl12.addCell(header48);
/*  9322 */           documentoPDF.add((Element)tbl12);
/*       */           
/*  9324 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/*  9325 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do veículo de transporte (Triciclo elétrico), inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do meio de trasnporte.", myfont));
/*  9326 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9327 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/*  9328 */           header49.setColspan(1);
/*  9329 */           tbl13.setWidthPercentage(105.0F);
/*  9330 */           tbl13.addCell(header49);
/*  9331 */           documentoPDF.add((Element)tbl13);
/*       */           
/*  9333 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  9336 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/*  9337 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do meio de transporte.", myfont));
/*  9338 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/*  9339 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/*  9341 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9342 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9343 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9344 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/*  9345 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/*  9346 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/*  9347 */           header50.setHorizontalAlignment(1);
/*  9348 */           header51.setHorizontalAlignment(1);
/*  9349 */           header52.setHorizontalAlignment(1);
/*  9350 */           header50.setColspan(1);
/*  9351 */           header51.setColspan(1);
/*  9352 */           header52.setColspan(1);
/*  9353 */           tbl14.setWidthPercentage(105.0F);
/*  9354 */           tbl14.addCell(header50);
/*  9355 */           tbl14.addCell(header51);
/*  9356 */           tbl14.addCell(header52);
/*  9357 */           documentoPDF.add((Element)tbl14);
/*       */           
/*  9359 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  9362 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  9363 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + locador + "  -Nº Título : " + titulo + "   Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  9364 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9365 */           header53.setHorizontalAlignment(1);
/*  9366 */           header53.setColspan(1);
/*       */           
/*  9368 */           tbl15.setWidthPercentage(105.0F);
/*  9369 */           tbl15.addCell(header53);
/*       */           
/*  9371 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  9373 */           PdfPTable tbl6 = new PdfPTable(2);
/*  9374 */           tbl6.setWidthPercentage(105.0F);
/*  9375 */           imagem1.setAlignment(1);
/*       */           
/*  9377 */           documentoPDF.add((Element)imagem1);
/*  9378 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  9380 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  9381 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/*  9382 */           header30.setHorizontalAlignment(1);
/*  9383 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9384 */           header30.setColspan(1);
/*       */           
/*  9386 */           tbl20.setWidthPercentage(105.0F);
/*  9387 */           tbl20.addCell(header30);
/*       */           
/*  9389 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  9391 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  9392 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + locador + "    -  Nº Título :" + titulo, myfont));
/*  9393 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/*  9394 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/*  9395 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/*  9396 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9397 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9398 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9399 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9401 */           header20.setColspan(1);
/*  9402 */           header21.setColspan(1);
/*  9403 */           header22.setColspan(1);
/*  9404 */           header23.setColspan(1);
/*       */           
/*  9406 */           tbl7.setWidthPercentage(105.0F);
/*  9407 */           tbl7.addCell(header20);
/*  9408 */           tbl7.addCell(header21);
/*  9409 */           tbl7.addCell(header22);
/*  9410 */           tbl7.addCell(header23);
/*       */           
/*  9412 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  9414 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  9415 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  9416 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  9418 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9419 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9421 */           header24.setColspan(1);
/*  9422 */           header25.setColspan(1);
/*       */           
/*  9424 */           tbl8.setWidthPercentage(105.0F);
/*  9425 */           tbl8.addCell(header24);
/*  9426 */           tbl8.addCell(header25);
/*  9427 */           documentoPDF.add((Element)tbl8);
/*  9428 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/*  9431 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  9432 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  9433 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/*  9435 */           header28.setHorizontalAlignment(1);
/*  9436 */           header29.setHorizontalAlignment(1);
/*  9437 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9438 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9440 */           header28.setColspan(1);
/*  9441 */           header29.setColspan(1);
/*       */           
/*  9443 */           tbl9.setWidthPercentage(105.0F);
/*  9444 */           tbl9.addCell(header28);
/*  9445 */           tbl9.addCell(header29);
/*  9446 */           documentoPDF.add((Element)tbl9);
/*  9447 */           documentoPDF.close();
/*       */           
/*  9449 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIO_TRICICLO18B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/*  9454 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  9457 */       } catch (SQLException e) {
/*       */         
/*  9459 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFee9BV1() throws SQLException, IOException, DocumentException {
/*  9469 */     String caminhoImagens = this.lblCamImg.getText();
/*  9470 */     String valorGreenFee9BV1 = this.lblGf9bs.getText();
/*       */     
/*  9472 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeJoptinPane9Bs.jpg");
/*       */     
/*  9474 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9480 */     JComboBox<String> doc = new JComboBox<>(documento);
/*  9481 */     doc.setSelectedIndex(0);
/*  9482 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/*  9484 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/*  9486 */     String Ndoc = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/*  9488 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/*  9490 */     JTextField Valor = new JTextField(valorGreenFee9BV1);
/*  9491 */     JTextField Visitante = new JTextField("Visitante");
/*  9492 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  9494 */     Object[] vlrEvisitante = { "\n(TERÇA A SEXTA)\n", "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, tipoDeDocumento + ":" + tipoDeDocumento, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/*  9498 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 09 BURACOS ", 2);
/*       */     
/*  9500 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9506 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  9507 */     pg.setSelectedIndex(0);
/*  9508 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  9511 */     String formaDePagamento = selpg.toString();
/*  9512 */     String GreenFee = "GREEN FEE 09 BURACOS (TERÇA A SEXTA)";
/*       */     
/*  9514 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  9516 */     Random N2 = new Random();
/*  9517 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  9519 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  9521 */     if (Visitante.getText().isEmpty()) {
/*  9522 */       JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/*  9523 */       GreenFee9BV1();
/*  9524 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/*  9527 */     if (Ndoc.isEmpty()) {
/*  9528 */       JOptionPane.showMessageDialog(null, "Informe o número de um documento de identificação\n(CPF ou RG ou PASSAPORTE)", "Erro no lançamento", 0);
/*  9529 */       GreenFee9BV1();
/*  9530 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*  9532 */     if (option == 0) {
/*       */       
/*  9534 */       String sql = "INSERT INTO green_fee_visitante(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/*  9537 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  9539 */         this.pst.setString(1, GreenFee);
/*  9540 */         this.pst.setString(2, Valor.getText());
/*  9541 */         this.pst.setString(3, formaDePagamento);
/*  9542 */         this.pst.setString(4, Visitante.getText());
/*  9543 */         this.pst.setString(5, tipoDeDocumento);
/*  9544 */         this.pst.setString(6, Ndoc);
/*  9545 */         this.pst.setString(7, this.jLabel21.getText());
/*  9546 */         this.pst.setString(8, this.jLabel22.getText());
/*  9547 */         this.pst.setString(9, Observacao.getText());
/*  9548 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/*  9550 */         int resultado = this.pst.executeUpdate();
/*  9551 */         if (resultado == 1) {
/*       */           
/*  9553 */           String dt = this.jLabel21.getText();
/*  9554 */           String hr = this.jLabel22.getText();
/*  9555 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  9556 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 09 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/*  9559 */           Document documentoPDF = new Document();
/*       */           
/*  9561 */           Date dia = new Date();
/*  9562 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  9563 */           String dataDia = formatar1.format(dia);
/*       */           
/*  9565 */           Date mes = new Date();
/*  9566 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/*  9567 */           String dataMes = formatar2.format(mes);
/*       */           
/*  9569 */           Date ano = new Date();
/*  9570 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/*  9571 */           String dataAno = formatar3.format(ano);
/*       */           
/*  9573 */           Date hora = new Date();
/*  9574 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/*  9575 */           String horarioLoc = formata.format(hora);
/*       */           
/*  9577 */           String dT = this.jLabel21.getText();
/*  9578 */           String valor = Valor.getText();
/*  9579 */           String caminhoRecibo = this.lblGreenFee.getText();
/*  9580 */           String visitante = Visitante.getText();
/*  9581 */           String observacoes = Observacao.getText();
/*  9582 */           String Pontilhado = ".............................................................................";
/*       */           
/*  9584 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_VISITANTE_GREEFEE_9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/*  9587 */           documentoPDF.open();
/*       */           
/*  9589 */           Font myfont = new Font();
/*  9590 */           myfont.setStyle(0);
/*  9591 */           myfont.setSize(9.0F);
/*       */           
/*  9593 */           Font myfont1 = new Font();
/*  9594 */           myfont1.setStyle(1);
/*  9595 */           myfont1.setSize(11.0F);
/*       */           
/*  9597 */           Font myfont2 = new Font();
/*  9598 */           myfont2.setStyle(0);
/*  9599 */           myfont2.setSize(9.0F);
/*       */           
/*  9601 */           Font myfont3 = new Font();
/*  9602 */           myfont3.setStyle(1);
/*  9603 */           myfont3.setColor(204, 89, 51);
/*  9604 */           myfont3.setSize(9.0F);
/*       */           
/*  9606 */           Font myfont4 = new Font();
/*  9607 */           myfont4.setStyle(1);
/*  9608 */           myfont4.setSize(14.0F);
/*       */           
/*  9610 */           Font myfont5 = new Font();
/*  9611 */           myfont5.setStyle(0);
/*  9612 */           myfont5.setSize(11.0F);
/*       */           
/*  9614 */           Font myfont6 = new Font();
/*  9615 */           myfont6.setStyle(1);
/*  9616 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/*  9619 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/*  9623 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSemana9B.png");
/*  9624 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regra.png");
/*  9625 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/*  9629 */           imagem1.scaleToFit(550.0F, 125.0F);
/*  9630 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/*  9631 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/*  9633 */           documentoPDF.newPage();
/*       */           
/*  9635 */           PdfPTable tbl = new PdfPTable(1);
/*  9636 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  9638 */           imagem1.setAlignment(1);
/*       */           
/*  9640 */           documentoPDF.add((Element)imagem1);
/*       */           
/*  9642 */           documentoPDF.add((Element)tbl);
/*       */           
/*  9644 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  9645 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante, myfont));
/*  9646 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/*  9647 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/*  9648 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/*  9649 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9650 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9651 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9652 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9654 */           header0.setColspan(1);
/*  9655 */           header1.setColspan(1);
/*  9656 */           header2.setColspan(1);
/*  9657 */           header3.setColspan(1);
/*       */           
/*  9659 */           tbl1.setWidthPercentage(105.0F);
/*  9660 */           tbl1.addCell(header0);
/*  9661 */           tbl1.addCell(header1);
/*  9662 */           tbl1.addCell(header2);
/*  9663 */           tbl1.addCell(header3);
/*       */           
/*  9665 */           documentoPDF.add((Element)tbl1);
/*       */           
/*  9667 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/*  9668 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Visitante\n" + observacoes + "\n", myfont));
/*  9669 */           header30.setHorizontalAlignment(1);
/*  9670 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9671 */           header30.setColspan(1);
/*       */           
/*  9673 */           tbl20.setWidthPercentage(105.0F);
/*  9674 */           tbl20.addCell(header30);
/*       */           
/*  9676 */           documentoPDF.add((Element)tbl20);
/*       */           
/*  9678 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/*  9679 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/*  9681 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9682 */           header7.setHorizontalAlignment(1);
/*       */           
/*  9684 */           header7.setColspan(1);
/*       */           
/*  9686 */           tbl3.setWidthPercentage(105.0F);
/*  9687 */           tbl3.addCell(header7);
/*       */           
/*  9689 */           documentoPDF.add((Element)tbl3);
/*       */           
/*  9691 */           PdfPTable tbl4 = new PdfPTable(1);
/*  9692 */           tbl.setWidthPercentage(100.0F);
/*       */           
/*  9694 */           regraGreenFee.setAlignment(1);
/*       */           
/*  9696 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/*  9698 */           documentoPDF.add((Element)tbl4);
/*  9699 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/*  9700 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  9701 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9702 */           header53.setHorizontalAlignment(1);
/*  9703 */           header53.setColspan(1);
/*  9704 */           tbl15.setWidthPercentage(105.0F);
/*  9705 */           tbl15.addCell(header53);
/*  9706 */           documentoPDF.add((Element)tbl15);
/*       */           
/*  9708 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  9711 */           PdfPTable tbl6 = new PdfPTable(1);
/*  9712 */           tbl6.setWidthPercentage(105.0F);
/*  9713 */           imagem1.setAlignment(1);
/*  9714 */           documentoPDF.add((Element)imagem1);
/*  9715 */           documentoPDF.add((Element)tbl6);
/*       */           
/*  9717 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/*  9718 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/*  9719 */           header33.setHorizontalAlignment(1);
/*  9720 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9721 */           header33.setColspan(1);
/*       */           
/*  9723 */           tbl23.setWidthPercentage(105.0F);
/*  9724 */           tbl23.addCell(header33);
/*       */           
/*  9726 */           documentoPDF.add((Element)tbl23);
/*       */           
/*  9728 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  9729 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/*  9730 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/*  9731 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/*  9732 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/*  9733 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9734 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9735 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9736 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9738 */           header20.setColspan(1);
/*  9739 */           header21.setColspan(1);
/*  9740 */           header22.setColspan(1);
/*  9741 */           header23.setColspan(1);
/*       */           
/*  9743 */           tbl7.setWidthPercentage(105.0F);
/*  9744 */           tbl7.addCell(header20);
/*  9745 */           tbl7.addCell(header21);
/*  9746 */           tbl7.addCell(header22);
/*  9747 */           tbl7.addCell(header23);
/*       */           
/*  9749 */           documentoPDF.add((Element)tbl7);
/*       */           
/*  9751 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  9752 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  9753 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  9755 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9756 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9758 */           header24.setColspan(1);
/*  9759 */           header25.setColspan(1);
/*       */           
/*  9761 */           tbl8.setWidthPercentage(105.0F);
/*  9762 */           tbl8.addCell(header24);
/*  9763 */           tbl8.addCell(header25);
/*  9764 */           documentoPDF.add((Element)tbl8);
/*  9765 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/*  9766 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  9767 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9768 */           header533.setHorizontalAlignment(1);
/*  9769 */           header533.setColspan(1);
/*       */           
/*  9771 */           tbl111.setWidthPercentage(105.0F);
/*  9772 */           tbl111.addCell(header533);
/*       */           
/*  9774 */           documentoPDF.add((Element)tbl111);
/*       */           
/*  9776 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/*  9777 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  9778 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/*  9780 */           header28.setHorizontalAlignment(1);
/*  9781 */           header29.setHorizontalAlignment(1);
/*  9782 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9783 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9785 */           header28.setColspan(1);
/*  9786 */           header29.setColspan(1);
/*       */           
/*  9788 */           tbl9.setWidthPercentage(105.0F);
/*  9789 */           tbl9.addCell(header28);
/*  9790 */           tbl9.addCell(header29);
/*  9791 */           documentoPDF.add((Element)tbl9);
/*       */           
/*  9793 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/*  9796 */           PdfPTable tbl66 = new PdfPTable(1);
/*  9797 */           tbl66.setWidthPercentage(105.0F);
/*  9798 */           imagem1.setAlignment(1);
/*  9799 */           documentoPDF.add((Element)imagem1);
/*  9800 */           documentoPDF.add((Element)tbl66);
/*       */           
/*  9802 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/*  9803 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/*  9804 */           header333.setHorizontalAlignment(1);
/*  9805 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/*  9806 */           header333.setColspan(1);
/*       */           
/*  9808 */           tbl233.setWidthPercentage(105.0F);
/*  9809 */           tbl233.addCell(header333);
/*       */           
/*  9811 */           documentoPDF.add((Element)tbl233);
/*       */           
/*  9813 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  9814 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/*  9815 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/*  9816 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/*  9817 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/*  9818 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9819 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9820 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9821 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9823 */           header200.setColspan(1);
/*  9824 */           header211.setColspan(1);
/*  9825 */           header222.setColspan(1);
/*  9826 */           header233.setColspan(1);
/*       */           
/*  9828 */           tbl77.setWidthPercentage(105.0F);
/*  9829 */           tbl77.addCell(header200);
/*  9830 */           tbl77.addCell(header211);
/*  9831 */           tbl77.addCell(header222);
/*  9832 */           tbl77.addCell(header233);
/*       */           
/*  9834 */           documentoPDF.add((Element)tbl77);
/*       */           
/*  9836 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/*  9837 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/*  9838 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/*  9840 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/*  9841 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9843 */           header244.setColspan(1);
/*  9844 */           header255.setColspan(1);
/*       */           
/*  9846 */           tbl88.setWidthPercentage(105.0F);
/*  9847 */           tbl88.addCell(header244);
/*  9848 */           tbl88.addCell(header255);
/*  9849 */           documentoPDF.add((Element)tbl88);
/*  9850 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/*  9851 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/*  9852 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9853 */           header5333.setHorizontalAlignment(1);
/*  9854 */           header5333.setColspan(1);
/*       */           
/*  9856 */           tbl1110.setWidthPercentage(105.0F);
/*  9857 */           tbl1110.addCell(header533);
/*       */           
/*  9859 */           documentoPDF.add((Element)tbl1110);
/*       */           
/*  9861 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/*  9862 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/*  9863 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/*  9865 */           header288.setHorizontalAlignment(1);
/*  9866 */           header299.setHorizontalAlignment(1);
/*  9867 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/*  9868 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/*  9870 */           header288.setColspan(1);
/*  9871 */           header299.setColspan(1);
/*       */           
/*  9873 */           tbl99.setWidthPercentage(105.0F);
/*  9874 */           tbl99.addCell(header288);
/*  9875 */           tbl99.addCell(header299);
/*  9876 */           documentoPDF.add((Element)tbl99);
/*       */           
/*  9878 */           documentoPDF.close();
/*       */           
/*  9880 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_VISITANTE_GREEFEE_9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/*  9884 */           if (resultado == 0) {
/*  9885 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/*  9888 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/*  9891 */       } catch (SQLException e) {
/*       */         
/*  9893 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFee18BV1() throws SQLException, IOException, DocumentException {
/*  9902 */     String caminhoImagens = this.lblCamImg.getText();
/*  9903 */     String valorGreenFee18BV1 = this.lblGf18bs.getText();
/*       */     
/*  9905 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeJoptinPane18Bs.jpg");
/*       */     
/*  9907 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9913 */     JComboBox<String> doc = new JComboBox<>(documento);
/*  9914 */     doc.setSelectedIndex(0);
/*  9915 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/*  9917 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/*  9919 */     String Ndoc = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/*  9921 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/*  9923 */     JTextField Valor = new JTextField(valorGreenFee18BV1);
/*  9924 */     JTextField Visitante = new JTextField("Visitante");
/*  9925 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/*  9927 */     Object[] vlrEvisitante = { "\n(TERÇA A SEXTA)\n", "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, tipoDeDocumento + ":" + tipoDeDocumento, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */     
/*  9930 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 18 BURACOS ", 2);
/*       */     
/*  9932 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/*  9938 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/*  9939 */     pg.setSelectedIndex(0);
/*  9940 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/*  9943 */     String formaDePagamento = selpg.toString();
/*  9944 */     String GreenFee = "GREEN FEE 18 BURACOS (TERÇA A SEXTA)";
/*       */     
/*  9946 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/*  9948 */     Random N2 = new Random();
/*  9949 */     int numero = 1 + N2.nextInt(10);
/*       */     
/*  9951 */     double Nrecibo = N2.nextExponential();
/*       */     
/*  9953 */     if (option == 0) {
/*       */       
/*  9955 */       if (Visitante.getText().isEmpty()) {
/*  9956 */         JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/*  9957 */         GreenFee18BV1();
/*  9958 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       
/*  9961 */       if (Ndoc.isEmpty()) {
/*  9962 */         JOptionPane.showMessageDialog(null, "Informe o número de um documento de identificação\n(CPF ou RG ou PASSAPORTE)", "Erro no lançamento", 0);
/*  9963 */         GreenFee18BV1();
/*  9964 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       
/*  9967 */       String sql = "INSERT INTO green_fee_visitante(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/*  9970 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/*  9972 */         this.pst.setString(1, GreenFee);
/*  9973 */         this.pst.setString(2, Valor.getText());
/*  9974 */         this.pst.setString(3, formaDePagamento);
/*  9975 */         this.pst.setString(4, Visitante.getText());
/*  9976 */         this.pst.setString(5, tipoDeDocumento);
/*  9977 */         this.pst.setString(6, Ndoc);
/*  9978 */         this.pst.setString(7, this.jLabel21.getText());
/*  9979 */         this.pst.setString(8, this.jLabel22.getText());
/*  9980 */         this.pst.setString(9, Observacao.getText());
/*  9981 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/*  9983 */         int resultado = this.pst.executeUpdate();
/*  9984 */         if (resultado == 1) {
/*       */           
/*  9986 */           String dt = this.jLabel21.getText();
/*  9987 */           String hr = this.jLabel22.getText();
/*  9988 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/*  9989 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 18 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/*  9992 */           Document documentoPDF = new Document();
/*       */           
/*  9994 */           Date dia = new Date();
/*  9995 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/*  9996 */           String dataDia = formatar1.format(dia);
/*       */           
/*  9998 */           Date mes = new Date();
/*  9999 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 10000 */           String dataMes = formatar2.format(mes);
/*       */           
/* 10002 */           Date ano = new Date();
/* 10003 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 10004 */           String dataAno = formatar3.format(ano);
/*       */           
/* 10006 */           Date hora = new Date();
/* 10007 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 10008 */           String horarioLoc = formata.format(hora);
/*       */           
/* 10010 */           String dT = this.jLabel21.getText();
/* 10011 */           String valor = Valor.getText();
/* 10012 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 10013 */           String visitante = Visitante.getText();
/* 10014 */           String observacoes = Observacao.getText();
/* 10015 */           String Pontilhado = ".............................................................................";
/*       */           
/* 10017 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_VISITANTE_GREEFEE_18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 10020 */           documentoPDF.open();
/*       */           
/* 10022 */           Font myfont = new Font();
/* 10023 */           myfont.setStyle(0);
/* 10024 */           myfont.setSize(9.0F);
/*       */           
/* 10026 */           Font myfont1 = new Font();
/* 10027 */           myfont1.setStyle(1);
/* 10028 */           myfont1.setSize(11.0F);
/*       */           
/* 10030 */           Font myfont2 = new Font();
/* 10031 */           myfont2.setStyle(0);
/* 10032 */           myfont2.setSize(9.0F);
/*       */           
/* 10034 */           Font myfont3 = new Font();
/* 10035 */           myfont3.setStyle(1);
/* 10036 */           myfont3.setColor(204, 89, 51);
/* 10037 */           myfont3.setSize(9.0F);
/*       */           
/* 10039 */           Font myfont4 = new Font();
/* 10040 */           myfont4.setStyle(1);
/* 10041 */           myfont4.setSize(14.0F);
/*       */           
/* 10043 */           Font myfont5 = new Font();
/* 10044 */           myfont5.setStyle(0);
/* 10045 */           myfont5.setSize(11.0F);
/*       */           
/* 10047 */           Font myfont6 = new Font();
/* 10048 */           myfont6.setStyle(1);
/* 10049 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 10052 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 10056 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSemana18B.png");
/* 10057 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regra.png");
/* 10058 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 10062 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 10063 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 10064 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 10066 */           documentoPDF.newPage();
/*       */           
/* 10068 */           PdfPTable tbl = new PdfPTable(1);
/* 10069 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 10071 */           imagem1.setAlignment(1);
/*       */           
/* 10073 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 10075 */           documentoPDF.add((Element)tbl);
/*       */           
/* 10077 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10078 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante, myfont));
/* 10079 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 10080 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 10081 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 10082 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10083 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10084 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10085 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10087 */           header0.setColspan(1);
/* 10088 */           header1.setColspan(1);
/* 10089 */           header2.setColspan(1);
/* 10090 */           header3.setColspan(1);
/*       */           
/* 10092 */           tbl1.setWidthPercentage(105.0F);
/* 10093 */           tbl1.addCell(header0);
/* 10094 */           tbl1.addCell(header1);
/* 10095 */           tbl1.addCell(header2);
/* 10096 */           tbl1.addCell(header3);
/*       */           
/* 10098 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 10100 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 10101 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Visitante\n" + observacoes + "\n", myfont));
/* 10102 */           header30.setHorizontalAlignment(1);
/* 10103 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 10104 */           header30.setColspan(1);
/*       */           
/* 10106 */           tbl20.setWidthPercentage(105.0F);
/* 10107 */           tbl20.addCell(header30);
/*       */           
/* 10109 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 10111 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 10112 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 10114 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10115 */           header7.setHorizontalAlignment(1);
/*       */           
/* 10117 */           header7.setColspan(1);
/*       */           
/* 10119 */           tbl3.setWidthPercentage(105.0F);
/* 10120 */           tbl3.addCell(header7);
/*       */           
/* 10122 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 10124 */           PdfPTable tbl4 = new PdfPTable(1);
/* 10125 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 10127 */           regraGreenFee.setAlignment(1);
/*       */           
/* 10129 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 10131 */           documentoPDF.add((Element)tbl4);
/* 10132 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 10133 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 10134 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10135 */           header53.setHorizontalAlignment(1);
/* 10136 */           header53.setColspan(1);
/* 10137 */           tbl15.setWidthPercentage(105.0F);
/* 10138 */           tbl15.addCell(header53);
/* 10139 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 10141 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 10144 */           PdfPTable tbl6 = new PdfPTable(1);
/* 10145 */           tbl6.setWidthPercentage(105.0F);
/* 10146 */           imagem1.setAlignment(1);
/* 10147 */           documentoPDF.add((Element)imagem1);
/* 10148 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 10150 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 10151 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 10152 */           header33.setHorizontalAlignment(1);
/* 10153 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 10154 */           header33.setColspan(1);
/*       */           
/* 10156 */           tbl23.setWidthPercentage(105.0F);
/* 10157 */           tbl23.addCell(header33);
/*       */           
/* 10159 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 10161 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10162 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 10163 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 10164 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 10165 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 10166 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10167 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10168 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10169 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10171 */           header20.setColspan(1);
/* 10172 */           header21.setColspan(1);
/* 10173 */           header22.setColspan(1);
/* 10174 */           header23.setColspan(1);
/*       */           
/* 10176 */           tbl7.setWidthPercentage(105.0F);
/* 10177 */           tbl7.addCell(header20);
/* 10178 */           tbl7.addCell(header21);
/* 10179 */           tbl7.addCell(header22);
/* 10180 */           tbl7.addCell(header23);
/*       */           
/* 10182 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 10184 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10185 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 10186 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 10188 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10189 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10191 */           header24.setColspan(1);
/* 10192 */           header25.setColspan(1);
/*       */           
/* 10194 */           tbl8.setWidthPercentage(105.0F);
/* 10195 */           tbl8.addCell(header24);
/* 10196 */           tbl8.addCell(header25);
/* 10197 */           documentoPDF.add((Element)tbl8);
/* 10198 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 10199 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 10200 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10201 */           header533.setHorizontalAlignment(1);
/* 10202 */           header533.setColspan(1);
/*       */           
/* 10204 */           tbl111.setWidthPercentage(105.0F);
/* 10205 */           tbl111.addCell(header533);
/*       */           
/* 10207 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 10209 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 10210 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 10211 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 10213 */           header28.setHorizontalAlignment(1);
/* 10214 */           header29.setHorizontalAlignment(1);
/* 10215 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10216 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10218 */           header28.setColspan(1);
/* 10219 */           header29.setColspan(1);
/*       */           
/* 10221 */           tbl9.setWidthPercentage(105.0F);
/* 10222 */           tbl9.addCell(header28);
/* 10223 */           tbl9.addCell(header29);
/* 10224 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 10226 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 10229 */           PdfPTable tbl66 = new PdfPTable(1);
/* 10230 */           tbl66.setWidthPercentage(105.0F);
/* 10231 */           imagem1.setAlignment(1);
/* 10232 */           documentoPDF.add((Element)imagem1);
/* 10233 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 10235 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 10236 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 10237 */           header333.setHorizontalAlignment(1);
/* 10238 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 10239 */           header333.setColspan(1);
/*       */           
/* 10241 */           tbl233.setWidthPercentage(105.0F);
/* 10242 */           tbl233.addCell(header333);
/*       */           
/* 10244 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 10246 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10247 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 10248 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 10249 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 10250 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 10251 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10252 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10253 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10254 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10256 */           header200.setColspan(1);
/* 10257 */           header211.setColspan(1);
/* 10258 */           header222.setColspan(1);
/* 10259 */           header233.setColspan(1);
/*       */           
/* 10261 */           tbl77.setWidthPercentage(105.0F);
/* 10262 */           tbl77.addCell(header200);
/* 10263 */           tbl77.addCell(header211);
/* 10264 */           tbl77.addCell(header222);
/* 10265 */           tbl77.addCell(header233);
/*       */           
/* 10267 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 10269 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10270 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 10271 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 10273 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10274 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10276 */           header244.setColspan(1);
/* 10277 */           header255.setColspan(1);
/*       */           
/* 10279 */           tbl88.setWidthPercentage(105.0F);
/* 10280 */           tbl88.addCell(header244);
/* 10281 */           tbl88.addCell(header255);
/* 10282 */           documentoPDF.add((Element)tbl88);
/* 10283 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 10284 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 10285 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10286 */           header5333.setHorizontalAlignment(1);
/* 10287 */           header5333.setColspan(1);
/*       */           
/* 10289 */           tbl1110.setWidthPercentage(105.0F);
/* 10290 */           tbl1110.addCell(header533);
/*       */           
/* 10292 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 10294 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 10295 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 10296 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 10298 */           header288.setHorizontalAlignment(1);
/* 10299 */           header299.setHorizontalAlignment(1);
/* 10300 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10301 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10303 */           header288.setColspan(1);
/* 10304 */           header299.setColspan(1);
/*       */           
/* 10306 */           tbl99.setWidthPercentage(105.0F);
/* 10307 */           tbl99.addCell(header288);
/* 10308 */           tbl99.addCell(header299);
/* 10309 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 10311 */           documentoPDF.close();
/*       */           
/* 10313 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_VISITANTE_GREEFEE_18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 10317 */           if (resultado == 0) {
/* 10318 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 10321 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 10324 */       } catch (SQLException e) {
/*       */         
/* 10326 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFee9BvFds() throws SQLException, IOException, DocumentException {
/* 10335 */     String caminhoImagens = this.lblCamImg.getText();
/* 10336 */     String valorGreenFee9BVFds = this.lblGf9bfds.getText();
/*       */     
/* 10338 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeJoptinPane9BFds.jpg");
/*       */     
/* 10340 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10346 */     JComboBox<String> doc = new JComboBox<>(documento);
/* 10347 */     doc.setSelectedIndex(0);
/* 10348 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/* 10350 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/* 10352 */     String Ndoc = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/* 10354 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/* 10356 */     JTextField Valor = new JTextField(valorGreenFee9BVFds);
/* 10357 */     JTextField Visitante = new JTextField("Visitante");
/* 10358 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 10360 */     Object[] vlrEvisitante = { "\n(SÁBADO/DOMINGO/FERIADO)\n", "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, tipoDeDocumento + ":" + tipoDeDocumento, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 10364 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 09 BURACOS", 2);
/*       */     
/* 10366 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10372 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 10373 */     pg.setSelectedIndex(0);
/* 10374 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 10377 */     String formaDePagamento = selpg.toString();
/* 10378 */     String GreenFee = "GREEN FEE 09 BURACOS (SÁBADO/DOMINGO/FERIADO)";
/*       */     
/* 10380 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 10382 */     Random N2 = new Random();
/* 10383 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 10385 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 10387 */     if (Visitante.getText().isEmpty()) {
/* 10388 */       JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/* 10389 */       GreenFee9BvFds();
/* 10390 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 10393 */     if (Ndoc.isEmpty()) {
/* 10394 */       JOptionPane.showMessageDialog(null, "Informe o número de um documento de identificação\n(CPF ou RG ou PASSAPORTE)", "Erro no lançamento", 0);
/* 10395 */       GreenFee9BvFds();
/* 10396 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/* 10398 */     if (option == 0) {
/*       */       
/* 10400 */       String sql = "INSERT INTO green_fee_visitante(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 10403 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 10405 */         this.pst.setString(1, GreenFee);
/* 10406 */         this.pst.setString(2, Valor.getText());
/* 10407 */         this.pst.setString(3, formaDePagamento);
/* 10408 */         this.pst.setString(4, Visitante.getText());
/* 10409 */         this.pst.setString(5, tipoDeDocumento);
/* 10410 */         this.pst.setString(6, Ndoc);
/* 10411 */         this.pst.setString(7, this.jLabel21.getText());
/* 10412 */         this.pst.setString(8, this.jLabel22.getText());
/* 10413 */         this.pst.setString(9, Observacao.getText());
/* 10414 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/* 10416 */         int resultado = this.pst.executeUpdate();
/* 10417 */         if (resultado == 1) {
/*       */           
/* 10419 */           String dt = this.jLabel21.getText();
/* 10420 */           String hr = this.jLabel22.getText();
/* 10421 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 10422 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 09 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/* 10425 */           Document documentoPDF = new Document();
/*       */           
/* 10427 */           Date dia = new Date();
/* 10428 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 10429 */           String dataDia = formatar1.format(dia);
/*       */           
/* 10431 */           Date mes = new Date();
/* 10432 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 10433 */           String dataMes = formatar2.format(mes);
/*       */           
/* 10435 */           Date ano = new Date();
/* 10436 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 10437 */           String dataAno = formatar3.format(ano);
/*       */           
/* 10439 */           Date hora = new Date();
/* 10440 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 10441 */           String horarioLoc = formata.format(hora);
/*       */           
/* 10443 */           String dT = this.jLabel21.getText();
/* 10444 */           String valor = Valor.getText();
/* 10445 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 10446 */           String visitante = Visitante.getText();
/* 10447 */           String observacoes = Observacao.getText();
/* 10448 */           String Pontilhado = ".............................................................................";
/*       */           
/* 10450 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_VISITANTE_GREEFEE_9BFDS_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 10453 */           documentoPDF.open();
/*       */           
/* 10455 */           Font myfont = new Font();
/* 10456 */           myfont.setStyle(0);
/* 10457 */           myfont.setSize(9.0F);
/*       */           
/* 10459 */           Font myfont1 = new Font();
/* 10460 */           myfont1.setStyle(1);
/* 10461 */           myfont1.setSize(11.0F);
/*       */           
/* 10463 */           Font myfont2 = new Font();
/* 10464 */           myfont2.setStyle(0);
/* 10465 */           myfont2.setSize(9.0F);
/*       */           
/* 10467 */           Font myfont3 = new Font();
/* 10468 */           myfont3.setStyle(1);
/* 10469 */           myfont3.setColor(204, 89, 51);
/* 10470 */           myfont3.setSize(9.0F);
/*       */           
/* 10472 */           Font myfont4 = new Font();
/* 10473 */           myfont4.setStyle(1);
/* 10474 */           myfont4.setSize(14.0F);
/*       */           
/* 10476 */           Font myfont5 = new Font();
/* 10477 */           myfont5.setStyle(0);
/* 10478 */           myfont5.setSize(11.0F);
/*       */           
/* 10480 */           Font myfont6 = new Font();
/* 10481 */           myfont6.setStyle(1);
/* 10482 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 10485 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 10489 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSabDomFer9B.png");
/* 10490 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regra.png");
/* 10491 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 10495 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 10496 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 10497 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 10499 */           documentoPDF.newPage();
/*       */           
/* 10501 */           PdfPTable tbl = new PdfPTable(1);
/* 10502 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 10504 */           imagem1.setAlignment(1);
/*       */           
/* 10506 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 10508 */           documentoPDF.add((Element)tbl);
/*       */           
/* 10510 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10511 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante, myfont));
/* 10512 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 10513 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 10514 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 10515 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10516 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10517 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10518 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10520 */           header0.setColspan(1);
/* 10521 */           header1.setColspan(1);
/* 10522 */           header2.setColspan(1);
/* 10523 */           header3.setColspan(1);
/*       */           
/* 10525 */           tbl1.setWidthPercentage(105.0F);
/* 10526 */           tbl1.addCell(header0);
/* 10527 */           tbl1.addCell(header1);
/* 10528 */           tbl1.addCell(header2);
/* 10529 */           tbl1.addCell(header3);
/*       */           
/* 10531 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 10533 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 10534 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Visitante\n" + observacoes + "\n", myfont));
/* 10535 */           header30.setHorizontalAlignment(1);
/* 10536 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 10537 */           header30.setColspan(1);
/*       */           
/* 10539 */           tbl20.setWidthPercentage(105.0F);
/* 10540 */           tbl20.addCell(header30);
/*       */           
/* 10542 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 10544 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 10545 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 10547 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10548 */           header7.setHorizontalAlignment(1);
/*       */           
/* 10550 */           header7.setColspan(1);
/*       */           
/* 10552 */           tbl3.setWidthPercentage(105.0F);
/* 10553 */           tbl3.addCell(header7);
/*       */           
/* 10555 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 10557 */           PdfPTable tbl4 = new PdfPTable(1);
/* 10558 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 10560 */           regraGreenFee.setAlignment(1);
/*       */           
/* 10562 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 10564 */           documentoPDF.add((Element)tbl4);
/* 10565 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 10566 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 10567 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10568 */           header53.setHorizontalAlignment(1);
/* 10569 */           header53.setColspan(1);
/* 10570 */           tbl15.setWidthPercentage(105.0F);
/* 10571 */           tbl15.addCell(header53);
/* 10572 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 10574 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 10577 */           PdfPTable tbl6 = new PdfPTable(1);
/* 10578 */           tbl6.setWidthPercentage(105.0F);
/* 10579 */           imagem1.setAlignment(1);
/* 10580 */           documentoPDF.add((Element)imagem1);
/* 10581 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 10583 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 10584 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 10585 */           header33.setHorizontalAlignment(1);
/* 10586 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 10587 */           header33.setColspan(1);
/*       */           
/* 10589 */           tbl23.setWidthPercentage(105.0F);
/* 10590 */           tbl23.addCell(header33);
/*       */           
/* 10592 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 10594 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10595 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 10596 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 10597 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 10598 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 10599 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10600 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10601 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10602 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10604 */           header20.setColspan(1);
/* 10605 */           header21.setColspan(1);
/* 10606 */           header22.setColspan(1);
/* 10607 */           header23.setColspan(1);
/*       */           
/* 10609 */           tbl7.setWidthPercentage(105.0F);
/* 10610 */           tbl7.addCell(header20);
/* 10611 */           tbl7.addCell(header21);
/* 10612 */           tbl7.addCell(header22);
/* 10613 */           tbl7.addCell(header23);
/*       */           
/* 10615 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 10617 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10618 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 10619 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 10621 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10622 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10624 */           header24.setColspan(1);
/* 10625 */           header25.setColspan(1);
/*       */           
/* 10627 */           tbl8.setWidthPercentage(105.0F);
/* 10628 */           tbl8.addCell(header24);
/* 10629 */           tbl8.addCell(header25);
/* 10630 */           documentoPDF.add((Element)tbl8);
/* 10631 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 10632 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 10633 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10634 */           header533.setHorizontalAlignment(1);
/* 10635 */           header533.setColspan(1);
/*       */           
/* 10637 */           tbl111.setWidthPercentage(105.0F);
/* 10638 */           tbl111.addCell(header533);
/*       */           
/* 10640 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 10642 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 10643 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 10644 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 10646 */           header28.setHorizontalAlignment(1);
/* 10647 */           header29.setHorizontalAlignment(1);
/* 10648 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10649 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10651 */           header28.setColspan(1);
/* 10652 */           header29.setColspan(1);
/*       */           
/* 10654 */           tbl9.setWidthPercentage(105.0F);
/* 10655 */           tbl9.addCell(header28);
/* 10656 */           tbl9.addCell(header29);
/* 10657 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 10659 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 10662 */           PdfPTable tbl66 = new PdfPTable(1);
/* 10663 */           tbl66.setWidthPercentage(105.0F);
/* 10664 */           imagem1.setAlignment(1);
/* 10665 */           documentoPDF.add((Element)imagem1);
/* 10666 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 10668 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 10669 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 10670 */           header333.setHorizontalAlignment(1);
/* 10671 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 10672 */           header333.setColspan(1);
/*       */           
/* 10674 */           tbl233.setWidthPercentage(105.0F);
/* 10675 */           tbl233.addCell(header333);
/*       */           
/* 10677 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 10679 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10680 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 10681 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 10682 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 10683 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 10684 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10685 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10686 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10687 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10689 */           header200.setColspan(1);
/* 10690 */           header211.setColspan(1);
/* 10691 */           header222.setColspan(1);
/* 10692 */           header233.setColspan(1);
/*       */           
/* 10694 */           tbl77.setWidthPercentage(105.0F);
/* 10695 */           tbl77.addCell(header200);
/* 10696 */           tbl77.addCell(header211);
/* 10697 */           tbl77.addCell(header222);
/* 10698 */           tbl77.addCell(header233);
/*       */           
/* 10700 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 10702 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10703 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 10704 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 10706 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10707 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10709 */           header244.setColspan(1);
/* 10710 */           header255.setColspan(1);
/*       */           
/* 10712 */           tbl88.setWidthPercentage(105.0F);
/* 10713 */           tbl88.addCell(header244);
/* 10714 */           tbl88.addCell(header255);
/* 10715 */           documentoPDF.add((Element)tbl88);
/* 10716 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 10717 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 10718 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10719 */           header5333.setHorizontalAlignment(1);
/* 10720 */           header5333.setColspan(1);
/*       */           
/* 10722 */           tbl1110.setWidthPercentage(105.0F);
/* 10723 */           tbl1110.addCell(header533);
/*       */           
/* 10725 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 10727 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 10728 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 10729 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 10731 */           header288.setHorizontalAlignment(1);
/* 10732 */           header299.setHorizontalAlignment(1);
/* 10733 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10734 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10736 */           header288.setColspan(1);
/* 10737 */           header299.setColspan(1);
/*       */           
/* 10739 */           tbl99.setWidthPercentage(105.0F);
/* 10740 */           tbl99.addCell(header288);
/* 10741 */           tbl99.addCell(header299);
/* 10742 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 10744 */           documentoPDF.close();
/*       */           
/* 10746 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_VISITANTE_GREEFEE_9BFDS_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 10750 */           if (resultado == 0) {
/* 10751 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 10754 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 10757 */       } catch (SQLException e) {
/*       */         
/* 10759 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFee18BvFds() throws SQLException, IOException, DocumentException {
/* 10768 */     String caminhoImagens = this.lblCamImg.getText();
/* 10769 */     String valorGreenFee18BVFds = this.lblGf18bfds.getText();
/*       */     
/* 10771 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeJoptinPane18BFds.jpg");
/*       */     
/* 10773 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10779 */     JComboBox<String> doc = new JComboBox<>(documento);
/* 10780 */     doc.setSelectedIndex(0);
/* 10781 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/* 10783 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/* 10785 */     String Ndoc = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/* 10787 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/* 10789 */     JTextField Valor = new JTextField(valorGreenFee18BVFds);
/* 10790 */     JTextField Visitante = new JTextField("Visitante");
/* 10791 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 10793 */     Object[] vlrEvisitante = { "\n(SÁBADO/DOMINGO/FERIADO)\n", "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, tipoDeDocumento + ":" + tipoDeDocumento, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 10797 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 18 BURACOS", 2);
/*       */     
/* 10799 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 10805 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 10806 */     pg.setSelectedIndex(0);
/* 10807 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 10810 */     String formaDePagamento = selpg.toString();
/* 10811 */     String GreenFee = "GREEN FEE 18 BURACOS (SÁBADO/DOMINGO/FERIADO)";
/*       */     
/* 10813 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 10815 */     Random N2 = new Random();
/* 10816 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 10818 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 10820 */     if (option == 0) {
/*       */       
/* 10822 */       if (Visitante.getText().isEmpty()) {
/* 10823 */         JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/* 10824 */         GreenFee18BvFds();
/* 10825 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       
/* 10828 */       if (Ndoc.isEmpty()) {
/* 10829 */         JOptionPane.showMessageDialog(null, "Informe o número de um documento de identificação\n(CPF ou RG ou PASSAPORTE)", "Erro no lançamento", 0);
/* 10830 */         GreenFee18BvFds();
/* 10831 */         this.pst = this.conexao.prepareStatement(null);
/*       */       } 
/*       */       
/* 10834 */       String sql = "INSERT INTO green_fee_visitante(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 10837 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 10839 */         this.pst.setString(1, GreenFee);
/* 10840 */         this.pst.setString(2, Valor.getText());
/* 10841 */         this.pst.setString(3, formaDePagamento);
/* 10842 */         this.pst.setString(4, Visitante.getText());
/* 10843 */         this.pst.setString(5, tipoDeDocumento);
/* 10844 */         this.pst.setString(6, Ndoc);
/* 10845 */         this.pst.setString(7, this.jLabel21.getText());
/* 10846 */         this.pst.setString(8, this.jLabel22.getText());
/* 10847 */         this.pst.setString(9, Observacao.getText());
/* 10848 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/* 10850 */         int resultado = this.pst.executeUpdate();
/* 10851 */         if (resultado == 1) {
/*       */           
/* 10853 */           String dt = this.jLabel21.getText();
/* 10854 */           String hr = this.jLabel22.getText();
/* 10855 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 10856 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 18 BURACOS" + DTHR, -1);
/*       */ 
/*       */           
/* 10859 */           Document documentoPDF = new Document();
/*       */           
/* 10861 */           Date dia = new Date();
/* 10862 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 10863 */           String dataDia = formatar1.format(dia);
/*       */           
/* 10865 */           Date mes = new Date();
/* 10866 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 10867 */           String dataMes = formatar2.format(mes);
/*       */           
/* 10869 */           Date ano = new Date();
/* 10870 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 10871 */           String dataAno = formatar3.format(ano);
/*       */           
/* 10873 */           Date hora = new Date();
/* 10874 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 10875 */           String horarioLoc = formata.format(hora);
/*       */           
/* 10877 */           String dT = this.jLabel21.getText();
/* 10878 */           String valor = Valor.getText();
/* 10879 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 10880 */           String visitante = Visitante.getText();
/* 10881 */           String observacoes = Observacao.getText();
/* 10882 */           String Pontilhado = ".............................................................................";
/*       */           
/* 10884 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_VISITANTE_GREEFEE_18BFDS_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 10887 */           documentoPDF.open();
/*       */           
/* 10889 */           Font myfont = new Font();
/* 10890 */           myfont.setStyle(0);
/* 10891 */           myfont.setSize(9.0F);
/*       */           
/* 10893 */           Font myfont1 = new Font();
/* 10894 */           myfont1.setStyle(1);
/* 10895 */           myfont1.setSize(11.0F);
/*       */           
/* 10897 */           Font myfont2 = new Font();
/* 10898 */           myfont2.setStyle(0);
/* 10899 */           myfont2.setSize(9.0F);
/*       */           
/* 10901 */           Font myfont3 = new Font();
/* 10902 */           myfont3.setStyle(1);
/* 10903 */           myfont3.setColor(204, 89, 51);
/* 10904 */           myfont3.setSize(9.0F);
/*       */           
/* 10906 */           Font myfont4 = new Font();
/* 10907 */           myfont4.setStyle(1);
/* 10908 */           myfont4.setSize(14.0F);
/*       */           
/* 10910 */           Font myfont5 = new Font();
/* 10911 */           myfont5.setStyle(0);
/* 10912 */           myfont5.setSize(11.0F);
/*       */           
/* 10914 */           Font myfont6 = new Font();
/* 10915 */           myfont6.setStyle(1);
/* 10916 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 10919 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 10923 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSabDomFer18B.png");
/* 10924 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regra.png");
/* 10925 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 10929 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 10930 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 10931 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 10933 */           documentoPDF.newPage();
/*       */           
/* 10935 */           PdfPTable tbl = new PdfPTable(1);
/* 10936 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 10938 */           imagem1.setAlignment(1);
/*       */           
/* 10940 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 10942 */           documentoPDF.add((Element)tbl);
/*       */           
/* 10944 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 10945 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante, myfont));
/* 10946 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 10947 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 10948 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 10949 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10950 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10951 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 10952 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 10954 */           header0.setColspan(1);
/* 10955 */           header1.setColspan(1);
/* 10956 */           header2.setColspan(1);
/* 10957 */           header3.setColspan(1);
/*       */           
/* 10959 */           tbl1.setWidthPercentage(105.0F);
/* 10960 */           tbl1.addCell(header0);
/* 10961 */           tbl1.addCell(header1);
/* 10962 */           tbl1.addCell(header2);
/* 10963 */           tbl1.addCell(header3);
/*       */           
/* 10965 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 10967 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 10968 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Visitante\n" + observacoes + "\n", myfont));
/* 10969 */           header30.setHorizontalAlignment(1);
/* 10970 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 10971 */           header30.setColspan(1);
/*       */           
/* 10973 */           tbl20.setWidthPercentage(105.0F);
/* 10974 */           tbl20.addCell(header30);
/*       */           
/* 10976 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 10978 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 10979 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 10981 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 10982 */           header7.setHorizontalAlignment(1);
/*       */           
/* 10984 */           header7.setColspan(1);
/*       */           
/* 10986 */           tbl3.setWidthPercentage(105.0F);
/* 10987 */           tbl3.addCell(header7);
/*       */           
/* 10989 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 10991 */           PdfPTable tbl4 = new PdfPTable(1);
/* 10992 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 10994 */           regraGreenFee.setAlignment(1);
/*       */           
/* 10996 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 10998 */           documentoPDF.add((Element)tbl4);
/* 10999 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 11000 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 11001 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11002 */           header53.setHorizontalAlignment(1);
/* 11003 */           header53.setColspan(1);
/* 11004 */           tbl15.setWidthPercentage(105.0F);
/* 11005 */           tbl15.addCell(header53);
/* 11006 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 11008 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 11011 */           PdfPTable tbl6 = new PdfPTable(1);
/* 11012 */           tbl6.setWidthPercentage(105.0F);
/* 11013 */           imagem1.setAlignment(1);
/* 11014 */           documentoPDF.add((Element)imagem1);
/* 11015 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 11017 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 11018 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 11019 */           header33.setHorizontalAlignment(1);
/* 11020 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 11021 */           header33.setColspan(1);
/*       */           
/* 11023 */           tbl23.setWidthPercentage(105.0F);
/* 11024 */           tbl23.addCell(header33);
/*       */           
/* 11026 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 11028 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11029 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 11030 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 11031 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 11032 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 11033 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11034 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11035 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11036 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11038 */           header20.setColspan(1);
/* 11039 */           header21.setColspan(1);
/* 11040 */           header22.setColspan(1);
/* 11041 */           header23.setColspan(1);
/*       */           
/* 11043 */           tbl7.setWidthPercentage(105.0F);
/* 11044 */           tbl7.addCell(header20);
/* 11045 */           tbl7.addCell(header21);
/* 11046 */           tbl7.addCell(header22);
/* 11047 */           tbl7.addCell(header23);
/*       */           
/* 11049 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 11051 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11052 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 11053 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 11055 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11056 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11058 */           header24.setColspan(1);
/* 11059 */           header25.setColspan(1);
/*       */           
/* 11061 */           tbl8.setWidthPercentage(105.0F);
/* 11062 */           tbl8.addCell(header24);
/* 11063 */           tbl8.addCell(header25);
/* 11064 */           documentoPDF.add((Element)tbl8);
/* 11065 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 11066 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 11067 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11068 */           header533.setHorizontalAlignment(1);
/* 11069 */           header533.setColspan(1);
/*       */           
/* 11071 */           tbl111.setWidthPercentage(105.0F);
/* 11072 */           tbl111.addCell(header533);
/*       */           
/* 11074 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 11076 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 11077 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 11078 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 11080 */           header28.setHorizontalAlignment(1);
/* 11081 */           header29.setHorizontalAlignment(1);
/* 11082 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11083 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11085 */           header28.setColspan(1);
/* 11086 */           header29.setColspan(1);
/*       */           
/* 11088 */           tbl9.setWidthPercentage(105.0F);
/* 11089 */           tbl9.addCell(header28);
/* 11090 */           tbl9.addCell(header29);
/* 11091 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 11093 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 11096 */           PdfPTable tbl66 = new PdfPTable(1);
/* 11097 */           tbl66.setWidthPercentage(105.0F);
/* 11098 */           imagem1.setAlignment(1);
/* 11099 */           documentoPDF.add((Element)imagem1);
/* 11100 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 11102 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 11103 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 11104 */           header333.setHorizontalAlignment(1);
/* 11105 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 11106 */           header333.setColspan(1);
/*       */           
/* 11108 */           tbl233.setWidthPercentage(105.0F);
/* 11109 */           tbl233.addCell(header333);
/*       */           
/* 11111 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 11113 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11114 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 11115 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 11116 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 11117 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 11118 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11119 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11120 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11121 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11123 */           header200.setColspan(1);
/* 11124 */           header211.setColspan(1);
/* 11125 */           header222.setColspan(1);
/* 11126 */           header233.setColspan(1);
/*       */           
/* 11128 */           tbl77.setWidthPercentage(105.0F);
/* 11129 */           tbl77.addCell(header200);
/* 11130 */           tbl77.addCell(header211);
/* 11131 */           tbl77.addCell(header222);
/* 11132 */           tbl77.addCell(header233);
/*       */           
/* 11134 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 11136 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11137 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 11138 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 11140 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11141 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11143 */           header244.setColspan(1);
/* 11144 */           header255.setColspan(1);
/*       */           
/* 11146 */           tbl88.setWidthPercentage(105.0F);
/* 11147 */           tbl88.addCell(header244);
/* 11148 */           tbl88.addCell(header255);
/* 11149 */           documentoPDF.add((Element)tbl88);
/* 11150 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 11151 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Visitante : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 11152 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11153 */           header5333.setHorizontalAlignment(1);
/* 11154 */           header5333.setColspan(1);
/*       */           
/* 11156 */           tbl1110.setWidthPercentage(105.0F);
/* 11157 */           tbl1110.addCell(header533);
/*       */           
/* 11159 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 11161 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 11162 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 11163 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 11165 */           header288.setHorizontalAlignment(1);
/* 11166 */           header299.setHorizontalAlignment(1);
/* 11167 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11168 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11170 */           header288.setColspan(1);
/* 11171 */           header299.setColspan(1);
/*       */           
/* 11173 */           tbl99.setWidthPercentage(105.0F);
/* 11174 */           tbl99.addCell(header288);
/* 11175 */           tbl99.addCell(header299);
/* 11176 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 11178 */           documentoPDF.close();
/*       */           
/* 11180 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_VISITANTE_GREEFEE_18BFDS_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 11184 */           if (resultado == 0) {
/* 11185 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 11188 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 11191 */       } catch (SQLException e) {
/*       */         
/* 11193 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFeeSocio9Bs() throws SQLException, IOException, DocumentException {
/* 11202 */     String caminhoImagens = this.lblCamImg.getText();
/* 11203 */     String valorGreenFee9BV1 = this.lblGf9bs.getText();
/*       */     
/* 11205 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeSocioJoptinPane9Bs.jpg");
/*       */     
/* 11207 */     JTextField Valor = new JTextField(valorGreenFee9BV1);
/* 11208 */     JTextField Socio = new JTextField("");
/* 11209 */     JTextField Ndoc = new JTextField("");
/* 11210 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 11212 */     Object[] vlrEvisitante = { "ASSOCIADO\n(TERÇA A SEXTA)\n", "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO ", Socio, "Nº Título", Ndoc, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 11216 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 09 BURACOS ", 2);
/*       */     
/* 11218 */     String[] optionsPag1 = { "LANÇAR NA MENALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 11224 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 11225 */     pg.setSelectedIndex(0);
/* 11226 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 11229 */     String formaDePagamento = selpg.toString();
/* 11230 */     String GreenFee = "GREEN FEE 09 BURACOS (TERÇA A SEXTA)";
/*       */     
/* 11232 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 11234 */     Random N2 = new Random();
/* 11235 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 11237 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 11239 */     if (Socio.getText().isEmpty()) {
/* 11240 */       JOptionPane.showMessageDialog(null, "Digite o nome do associado", "Erro no lançamento", 0);
/* 11241 */       GreenFeeSocio9Bs();
/* 11242 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 11245 */     if (Ndoc.getText().isEmpty()) {
/* 11246 */       JOptionPane.showMessageDialog(null, "Informe o número do título do associado.", "Erro no lançamento", 0);
/* 11247 */       GreenFeeSocio9Bs();
/* 11248 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/* 11250 */     if (option == 0) {
/*       */       
/* 11252 */       String sql = "INSERT INTO green_fee_visitante_socio(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 11255 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 11257 */         this.pst.setString(1, GreenFee);
/* 11258 */         this.pst.setString(2, Valor.getText());
/* 11259 */         this.pst.setString(3, formaDePagamento);
/* 11260 */         this.pst.setString(4, Socio.getText());
/* 11261 */         this.pst.setString(5, Ndoc.getText());
/* 11262 */         this.pst.setString(6, this.jLabel21.getText());
/* 11263 */         this.pst.setString(7, this.jLabel22.getText());
/* 11264 */         this.pst.setString(8, Observacao.getText());
/* 11265 */         this.pst.setString(9, "" + Nrecibo);
/*       */         
/* 11267 */         int resultado = this.pst.executeUpdate();
/* 11268 */         if (resultado == 1) {
/*       */           
/* 11270 */           String dt = this.jLabel21.getText();
/* 11271 */           String hr = this.jLabel22.getText();
/* 11272 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 11273 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 09 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/* 11276 */           Document documentoPDF = new Document();
/*       */           
/* 11278 */           Date dia = new Date();
/* 11279 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 11280 */           String dataDia = formatar1.format(dia);
/*       */           
/* 11282 */           Date mes = new Date();
/* 11283 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 11284 */           String dataMes = formatar2.format(mes);
/*       */           
/* 11286 */           Date ano = new Date();
/* 11287 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 11288 */           String dataAno = formatar3.format(ano);
/*       */           
/* 11290 */           Date hora = new Date();
/* 11291 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 11292 */           String horarioLoc = formata.format(hora);
/*       */           
/* 11294 */           String dT = this.jLabel21.getText();
/* 11295 */           String valor = Valor.getText();
/* 11296 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 11297 */           String visitante = Socio.getText();
/* 11298 */           String ndoc = Ndoc.getText();
/* 11299 */           String observacoes = Observacao.getText();
/*       */           
/* 11301 */           String Pontilhado = ".............................................................................";
/*       */           
/* 11303 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIO_GREENFEE_9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 11306 */           documentoPDF.open();
/*       */           
/* 11308 */           Font myfont = new Font();
/* 11309 */           myfont.setStyle(0);
/* 11310 */           myfont.setSize(9.0F);
/*       */           
/* 11312 */           Font myfont1 = new Font();
/* 11313 */           myfont1.setStyle(1);
/* 11314 */           myfont1.setSize(11.0F);
/*       */           
/* 11316 */           Font myfont2 = new Font();
/* 11317 */           myfont2.setStyle(0);
/* 11318 */           myfont2.setSize(9.0F);
/*       */           
/* 11320 */           Font myfont3 = new Font();
/* 11321 */           myfont3.setStyle(1);
/* 11322 */           myfont3.setColor(204, 89, 51);
/* 11323 */           myfont3.setSize(9.0F);
/*       */           
/* 11325 */           Font myfont4 = new Font();
/* 11326 */           myfont4.setStyle(1);
/* 11327 */           myfont4.setSize(14.0F);
/*       */           
/* 11329 */           Font myfont5 = new Font();
/* 11330 */           myfont5.setStyle(0);
/* 11331 */           myfont5.setSize(11.0F);
/*       */           
/* 11333 */           Font myfont6 = new Font();
/* 11334 */           myfont6.setStyle(1);
/* 11335 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 11338 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 11342 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSemana9B.png");
/* 11343 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regraSocio.png");
/* 11344 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 11348 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 11349 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 11350 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 11352 */           documentoPDF.newPage();
/*       */           
/* 11354 */           PdfPTable tbl = new PdfPTable(1);
/* 11355 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 11357 */           imagem1.setAlignment(1);
/*       */           
/* 11359 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 11361 */           documentoPDF.add((Element)tbl);
/*       */           
/* 11363 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11364 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante, myfont));
/* 11365 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 11366 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 11367 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 11368 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11369 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11370 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11371 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11373 */           header0.setColspan(1);
/* 11374 */           header1.setColspan(1);
/* 11375 */           header2.setColspan(1);
/* 11376 */           header3.setColspan(1);
/*       */           
/* 11378 */           tbl1.setWidthPercentage(105.0F);
/* 11379 */           tbl1.addCell(header0);
/* 11380 */           tbl1.addCell(header1);
/* 11381 */           tbl1.addCell(header2);
/* 11382 */           tbl1.addCell(header3);
/*       */           
/* 11384 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 11386 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 11387 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Sócio\n" + observacoes + "\n", myfont));
/* 11388 */           header30.setHorizontalAlignment(1);
/* 11389 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 11390 */           header30.setColspan(1);
/*       */           
/* 11392 */           tbl20.setWidthPercentage(105.0F);
/* 11393 */           tbl20.addCell(header30);
/*       */           
/* 11395 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 11397 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 11398 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 11400 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11401 */           header7.setHorizontalAlignment(1);
/*       */           
/* 11403 */           header7.setColspan(1);
/*       */           
/* 11405 */           tbl3.setWidthPercentage(105.0F);
/* 11406 */           tbl3.addCell(header7);
/*       */           
/* 11408 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 11410 */           PdfPTable tbl4 = new PdfPTable(1);
/* 11411 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 11413 */           regraGreenFee.setAlignment(1);
/*       */           
/* 11415 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 11417 */           documentoPDF.add((Element)tbl4);
/* 11418 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 11419 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 11420 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11421 */           header53.setHorizontalAlignment(1);
/* 11422 */           header53.setColspan(1);
/* 11423 */           tbl15.setWidthPercentage(105.0F);
/* 11424 */           tbl15.addCell(header53);
/* 11425 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 11427 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 11430 */           PdfPTable tbl6 = new PdfPTable(1);
/* 11431 */           tbl6.setWidthPercentage(105.0F);
/* 11432 */           imagem1.setAlignment(1);
/* 11433 */           documentoPDF.add((Element)imagem1);
/* 11434 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 11436 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 11437 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 11438 */           header33.setHorizontalAlignment(1);
/* 11439 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 11440 */           header33.setColspan(1);
/*       */           
/* 11442 */           tbl23.setWidthPercentage(105.0F);
/* 11443 */           tbl23.addCell(header33);
/*       */           
/* 11445 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 11447 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11448 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante + " - Nº Título : " + ndoc, myfont));
/* 11449 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 11450 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 11451 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 11452 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11453 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11454 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11455 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11457 */           header20.setColspan(1);
/* 11458 */           header21.setColspan(1);
/* 11459 */           header22.setColspan(1);
/* 11460 */           header23.setColspan(1);
/*       */           
/* 11462 */           tbl7.setWidthPercentage(105.0F);
/* 11463 */           tbl7.addCell(header20);
/* 11464 */           tbl7.addCell(header21);
/* 11465 */           tbl7.addCell(header22);
/* 11466 */           tbl7.addCell(header23);
/*       */           
/* 11468 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 11470 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11471 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 11472 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 11474 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11475 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11477 */           header24.setColspan(1);
/* 11478 */           header25.setColspan(1);
/*       */           
/* 11480 */           tbl8.setWidthPercentage(105.0F);
/* 11481 */           tbl8.addCell(header24);
/* 11482 */           tbl8.addCell(header25);
/* 11483 */           documentoPDF.add((Element)tbl8);
/* 11484 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 11485 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 11486 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11487 */           header533.setHorizontalAlignment(1);
/* 11488 */           header533.setColspan(1);
/*       */           
/* 11490 */           tbl111.setWidthPercentage(105.0F);
/* 11491 */           tbl111.addCell(header533);
/*       */           
/* 11493 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 11495 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 11496 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 11497 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 11499 */           header28.setHorizontalAlignment(1);
/* 11500 */           header29.setHorizontalAlignment(1);
/* 11501 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11502 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11504 */           header28.setColspan(1);
/* 11505 */           header29.setColspan(1);
/*       */           
/* 11507 */           tbl9.setWidthPercentage(105.0F);
/* 11508 */           tbl9.addCell(header28);
/* 11509 */           tbl9.addCell(header29);
/* 11510 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 11512 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 11515 */           PdfPTable tbl66 = new PdfPTable(1);
/* 11516 */           tbl66.setWidthPercentage(105.0F);
/* 11517 */           imagem1.setAlignment(1);
/* 11518 */           documentoPDF.add((Element)imagem1);
/* 11519 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 11521 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 11522 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 11523 */           header333.setHorizontalAlignment(1);
/* 11524 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 11525 */           header333.setColspan(1);
/*       */           
/* 11527 */           tbl233.setWidthPercentage(105.0F);
/* 11528 */           tbl233.addCell(header333);
/*       */           
/* 11530 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 11532 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11533 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante + " - Nº Título : " + ndoc, myfont));
/* 11534 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 11535 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 11536 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 11537 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11538 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11539 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11540 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11542 */           header200.setColspan(1);
/* 11543 */           header211.setColspan(1);
/* 11544 */           header222.setColspan(1);
/* 11545 */           header233.setColspan(1);
/*       */           
/* 11547 */           tbl77.setWidthPercentage(105.0F);
/* 11548 */           tbl77.addCell(header200);
/* 11549 */           tbl77.addCell(header211);
/* 11550 */           tbl77.addCell(header222);
/* 11551 */           tbl77.addCell(header233);
/*       */           
/* 11553 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 11555 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11556 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 11557 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 11559 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11560 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11562 */           header244.setColspan(1);
/* 11563 */           header255.setColspan(1);
/*       */           
/* 11565 */           tbl88.setWidthPercentage(105.0F);
/* 11566 */           tbl88.addCell(header244);
/* 11567 */           tbl88.addCell(header255);
/* 11568 */           documentoPDF.add((Element)tbl88);
/* 11569 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 11570 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 11571 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11572 */           header5333.setHorizontalAlignment(1);
/* 11573 */           header5333.setColspan(1);
/*       */           
/* 11575 */           tbl1110.setWidthPercentage(105.0F);
/* 11576 */           tbl1110.addCell(header533);
/*       */           
/* 11578 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 11580 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 11581 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 11582 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 11584 */           header288.setHorizontalAlignment(1);
/* 11585 */           header299.setHorizontalAlignment(1);
/* 11586 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11587 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11589 */           header288.setColspan(1);
/* 11590 */           header299.setColspan(1);
/*       */           
/* 11592 */           tbl99.setWidthPercentage(105.0F);
/* 11593 */           tbl99.addCell(header288);
/* 11594 */           tbl99.addCell(header299);
/* 11595 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 11597 */           documentoPDF.close();
/*       */           
/* 11599 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIO_GREENFEE_9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 11603 */           if (resultado == 0) {
/* 11604 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 11607 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 11610 */       } catch (SQLException e) {
/*       */         
/* 11612 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFeeSocio18Bs() throws SQLException, IOException, DocumentException {
/* 11621 */     String caminhoImagens = this.lblCamImg.getText();
/* 11622 */     String valorGreenFee18BV1 = this.lblGf18bs.getText();
/*       */     
/* 11624 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeSocioJoptinPane18Bs.jpg");
/*       */     
/* 11626 */     JTextField Valor = new JTextField(valorGreenFee18BV1);
/* 11627 */     JTextField Socio = new JTextField("");
/* 11628 */     JTextField Ntitulo = new JTextField("");
/* 11629 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 11631 */     Object[] vlrEvisitante = { "ASSOCIADO\n(TERÇA A SEXTA)\n", "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO ", Socio, "Nº Título", Ntitulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 11635 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 18 BURACOS ", 2);
/*       */     
/* 11637 */     String[] optionsPag1 = { "LANÇAR NA MENALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 11643 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 11644 */     pg.setSelectedIndex(0);
/* 11645 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 11648 */     String formaDePagamento = selpg.toString();
/* 11649 */     String GreenFee = "GREEN FEE 18 BURACOS (TERÇA A SEXTA)";
/*       */     
/* 11651 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 11653 */     Random N2 = new Random();
/* 11654 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 11656 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 11658 */     if (Socio.getText().isEmpty()) {
/* 11659 */       JOptionPane.showMessageDialog(null, "Digite o nome do associado", "Erro no lançamento", 0);
/* 11660 */       GreenFeeSocio18Bs();
/* 11661 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 11664 */     if (Ntitulo.getText().isEmpty()) {
/* 11665 */       JOptionPane.showMessageDialog(null, "Informe o número do título do associado.", "Erro no lançamento", 0);
/* 11666 */       GreenFeeSocio18Bs();
/* 11667 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/* 11669 */     if (option == 0) {
/*       */       
/* 11671 */       String sql = "INSERT INTO green_fee_visitante_socio(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 11674 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 11676 */         this.pst.setString(1, GreenFee);
/* 11677 */         this.pst.setString(2, Valor.getText());
/* 11678 */         this.pst.setString(3, formaDePagamento);
/* 11679 */         this.pst.setString(4, Socio.getText());
/* 11680 */         this.pst.setString(5, Ntitulo.getText());
/* 11681 */         this.pst.setString(6, this.jLabel21.getText());
/* 11682 */         this.pst.setString(7, this.jLabel22.getText());
/* 11683 */         this.pst.setString(8, Observacao.getText());
/* 11684 */         this.pst.setString(9, "" + Nrecibo);
/*       */         
/* 11686 */         int resultado = this.pst.executeUpdate();
/* 11687 */         if (resultado == 1) {
/*       */           
/* 11689 */           String dt = this.jLabel21.getText();
/* 11690 */           String hr = this.jLabel22.getText();
/* 11691 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 11692 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 18 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/* 11695 */           Document documentoPDF = new Document();
/*       */           
/* 11697 */           Date dia = new Date();
/* 11698 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 11699 */           String dataDia = formatar1.format(dia);
/*       */           
/* 11701 */           Date mes = new Date();
/* 11702 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 11703 */           String dataMes = formatar2.format(mes);
/*       */           
/* 11705 */           Date ano = new Date();
/* 11706 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 11707 */           String dataAno = formatar3.format(ano);
/*       */           
/* 11709 */           Date hora = new Date();
/* 11710 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 11711 */           String horarioLoc = formata.format(hora);
/*       */           
/* 11713 */           String dT = this.jLabel21.getText();
/* 11714 */           String valor = Valor.getText();
/* 11715 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 11716 */           String visitante = Socio.getText();
/* 11717 */           String ndoc = Ntitulo.getText();
/* 11718 */           String observacoes = Observacao.getText();
/*       */           
/* 11720 */           String Pontilhado = ".............................................................................";
/*       */           
/* 11722 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIO_GREENFEE_18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 11725 */           documentoPDF.open();
/*       */           
/* 11727 */           Font myfont = new Font();
/* 11728 */           myfont.setStyle(0);
/* 11729 */           myfont.setSize(9.0F);
/*       */           
/* 11731 */           Font myfont1 = new Font();
/* 11732 */           myfont1.setStyle(1);
/* 11733 */           myfont1.setSize(11.0F);
/*       */           
/* 11735 */           Font myfont2 = new Font();
/* 11736 */           myfont2.setStyle(0);
/* 11737 */           myfont2.setSize(9.0F);
/*       */           
/* 11739 */           Font myfont3 = new Font();
/* 11740 */           myfont3.setStyle(1);
/* 11741 */           myfont3.setColor(204, 89, 51);
/* 11742 */           myfont3.setSize(9.0F);
/*       */           
/* 11744 */           Font myfont4 = new Font();
/* 11745 */           myfont4.setStyle(1);
/* 11746 */           myfont4.setSize(14.0F);
/*       */           
/* 11748 */           Font myfont5 = new Font();
/* 11749 */           myfont5.setStyle(0);
/* 11750 */           myfont5.setSize(11.0F);
/*       */           
/* 11752 */           Font myfont6 = new Font();
/* 11753 */           myfont6.setStyle(1);
/* 11754 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 11757 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 11761 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSemana18B.png");
/* 11762 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regraSocio.png");
/* 11763 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 11767 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 11768 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 11769 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 11771 */           documentoPDF.newPage();
/*       */           
/* 11773 */           PdfPTable tbl = new PdfPTable(1);
/* 11774 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 11776 */           imagem1.setAlignment(1);
/*       */           
/* 11778 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 11780 */           documentoPDF.add((Element)tbl);
/*       */           
/* 11782 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11783 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante, myfont));
/* 11784 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 11785 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 11786 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 11787 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11788 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11789 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11790 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11792 */           header0.setColspan(1);
/* 11793 */           header1.setColspan(1);
/* 11794 */           header2.setColspan(1);
/* 11795 */           header3.setColspan(1);
/*       */           
/* 11797 */           tbl1.setWidthPercentage(105.0F);
/* 11798 */           tbl1.addCell(header0);
/* 11799 */           tbl1.addCell(header1);
/* 11800 */           tbl1.addCell(header2);
/* 11801 */           tbl1.addCell(header3);
/*       */           
/* 11803 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 11805 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 11806 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Sócio\n" + observacoes + "\n", myfont));
/* 11807 */           header30.setHorizontalAlignment(1);
/* 11808 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 11809 */           header30.setColspan(1);
/*       */           
/* 11811 */           tbl20.setWidthPercentage(105.0F);
/* 11812 */           tbl20.addCell(header30);
/*       */           
/* 11814 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 11816 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 11817 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 11819 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11820 */           header7.setHorizontalAlignment(1);
/*       */           
/* 11822 */           header7.setColspan(1);
/*       */           
/* 11824 */           tbl3.setWidthPercentage(105.0F);
/* 11825 */           tbl3.addCell(header7);
/*       */           
/* 11827 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 11829 */           PdfPTable tbl4 = new PdfPTable(1);
/* 11830 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 11832 */           regraGreenFee.setAlignment(1);
/*       */           
/* 11834 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 11836 */           documentoPDF.add((Element)tbl4);
/* 11837 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 11838 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 11839 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11840 */           header53.setHorizontalAlignment(1);
/* 11841 */           header53.setColspan(1);
/* 11842 */           tbl15.setWidthPercentage(105.0F);
/* 11843 */           tbl15.addCell(header53);
/* 11844 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 11846 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 11849 */           PdfPTable tbl6 = new PdfPTable(1);
/* 11850 */           tbl6.setWidthPercentage(105.0F);
/* 11851 */           imagem1.setAlignment(1);
/* 11852 */           documentoPDF.add((Element)imagem1);
/* 11853 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 11855 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 11856 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 11857 */           header33.setHorizontalAlignment(1);
/* 11858 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 11859 */           header33.setColspan(1);
/*       */           
/* 11861 */           tbl23.setWidthPercentage(105.0F);
/* 11862 */           tbl23.addCell(header33);
/*       */           
/* 11864 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 11866 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11867 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante + " - Nº Título : " + ndoc, myfont));
/* 11868 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 11869 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 11870 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 11871 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11872 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11873 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11874 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11876 */           header20.setColspan(1);
/* 11877 */           header21.setColspan(1);
/* 11878 */           header22.setColspan(1);
/* 11879 */           header23.setColspan(1);
/*       */           
/* 11881 */           tbl7.setWidthPercentage(105.0F);
/* 11882 */           tbl7.addCell(header20);
/* 11883 */           tbl7.addCell(header21);
/* 11884 */           tbl7.addCell(header22);
/* 11885 */           tbl7.addCell(header23);
/*       */           
/* 11887 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 11889 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11890 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 11891 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 11893 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11894 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11896 */           header24.setColspan(1);
/* 11897 */           header25.setColspan(1);
/*       */           
/* 11899 */           tbl8.setWidthPercentage(105.0F);
/* 11900 */           tbl8.addCell(header24);
/* 11901 */           tbl8.addCell(header25);
/* 11902 */           documentoPDF.add((Element)tbl8);
/* 11903 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 11904 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 11905 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11906 */           header533.setHorizontalAlignment(1);
/* 11907 */           header533.setColspan(1);
/*       */           
/* 11909 */           tbl111.setWidthPercentage(105.0F);
/* 11910 */           tbl111.addCell(header533);
/*       */           
/* 11912 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 11914 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 11915 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 11916 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 11918 */           header28.setHorizontalAlignment(1);
/* 11919 */           header29.setHorizontalAlignment(1);
/* 11920 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11921 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11923 */           header28.setColspan(1);
/* 11924 */           header29.setColspan(1);
/*       */           
/* 11926 */           tbl9.setWidthPercentage(105.0F);
/* 11927 */           tbl9.addCell(header28);
/* 11928 */           tbl9.addCell(header29);
/* 11929 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 11931 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 11934 */           PdfPTable tbl66 = new PdfPTable(1);
/* 11935 */           tbl66.setWidthPercentage(105.0F);
/* 11936 */           imagem1.setAlignment(1);
/* 11937 */           documentoPDF.add((Element)imagem1);
/* 11938 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 11940 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 11941 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 11942 */           header333.setHorizontalAlignment(1);
/* 11943 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 11944 */           header333.setColspan(1);
/*       */           
/* 11946 */           tbl233.setWidthPercentage(105.0F);
/* 11947 */           tbl233.addCell(header333);
/*       */           
/* 11949 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 11951 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11952 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante + " - Nº Título : " + ndoc, myfont));
/* 11953 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 11954 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 11955 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 11956 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11957 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11958 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11959 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11961 */           header200.setColspan(1);
/* 11962 */           header211.setColspan(1);
/* 11963 */           header222.setColspan(1);
/* 11964 */           header233.setColspan(1);
/*       */           
/* 11966 */           tbl77.setWidthPercentage(105.0F);
/* 11967 */           tbl77.addCell(header200);
/* 11968 */           tbl77.addCell(header211);
/* 11969 */           tbl77.addCell(header222);
/* 11970 */           tbl77.addCell(header233);
/*       */           
/* 11972 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 11974 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 11975 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 11976 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 11978 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 11979 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 11981 */           header244.setColspan(1);
/* 11982 */           header255.setColspan(1);
/*       */           
/* 11984 */           tbl88.setWidthPercentage(105.0F);
/* 11985 */           tbl88.addCell(header244);
/* 11986 */           tbl88.addCell(header255);
/* 11987 */           documentoPDF.add((Element)tbl88);
/* 11988 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 11989 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 11990 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 11991 */           header5333.setHorizontalAlignment(1);
/* 11992 */           header5333.setColspan(1);
/*       */           
/* 11994 */           tbl1110.setWidthPercentage(105.0F);
/* 11995 */           tbl1110.addCell(header533);
/*       */           
/* 11997 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 11999 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 12000 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 12001 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 12003 */           header288.setHorizontalAlignment(1);
/* 12004 */           header299.setHorizontalAlignment(1);
/* 12005 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12006 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12008 */           header288.setColspan(1);
/* 12009 */           header299.setColspan(1);
/*       */           
/* 12011 */           tbl99.setWidthPercentage(105.0F);
/* 12012 */           tbl99.addCell(header288);
/* 12013 */           tbl99.addCell(header299);
/* 12014 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 12016 */           documentoPDF.close();
/*       */           
/* 12018 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIO_GREENFEE_18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 12022 */           if (resultado == 0) {
/* 12023 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 12026 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 12029 */       } catch (SQLException e) {
/*       */         
/* 12031 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFeeSocio9BFds() throws SQLException, IOException, DocumentException {
/* 12040 */     String caminhoImagens = this.lblCamImg.getText();
/* 12041 */     String valorGreenFee9BFds = this.lblGf9bfds.getText();
/*       */     
/* 12043 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeSocioJoptinPane9BFds.jpg");
/*       */     
/* 12045 */     JTextField Valor = new JTextField(valorGreenFee9BFds);
/* 12046 */     JTextField Socio = new JTextField("");
/* 12047 */     JTextField Ntitulo = new JTextField("");
/* 12048 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 12050 */     Object[] vlrEvisitante = { "ASSOCIADO\n(SÁBADO/DOMINGO/FERIADO)\n", "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO ", Socio, "Nº Título", Ntitulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 12054 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 09 BURACOS ", 2);
/*       */     
/* 12056 */     String[] optionsPag1 = { "LANÇAR NA MENALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 12062 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 12063 */     pg.setSelectedIndex(0);
/* 12064 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 12067 */     String formaDePagamento = selpg.toString();
/* 12068 */     String GreenFee = "GREEN FEE 09 BURACOS (SÁBADO/DOMINGO/FERIADO)";
/*       */     
/* 12070 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 12072 */     Random N2 = new Random();
/* 12073 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 12075 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 12077 */     if (Socio.getText().isEmpty()) {
/* 12078 */       JOptionPane.showMessageDialog(null, "Digite o nome do associado", "Erro no lançamento", 0);
/* 12079 */       GreenFeeSocio9BFds();
/* 12080 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 12083 */     if (Ntitulo.getText().isEmpty()) {
/* 12084 */       JOptionPane.showMessageDialog(null, "Informe o número do título do associado.", "Erro no lançamento", 0);
/* 12085 */       GreenFeeSocio9BFds();
/* 12086 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/* 12088 */     if (option == 0) {
/*       */       
/* 12090 */       String sql = "INSERT INTO green_fee_visitante_socio(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 12093 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 12095 */         this.pst.setString(1, GreenFee);
/* 12096 */         this.pst.setString(2, Valor.getText());
/* 12097 */         this.pst.setString(3, formaDePagamento);
/* 12098 */         this.pst.setString(4, Socio.getText());
/* 12099 */         this.pst.setString(5, Ntitulo.getText());
/* 12100 */         this.pst.setString(6, this.jLabel21.getText());
/* 12101 */         this.pst.setString(7, this.jLabel22.getText());
/* 12102 */         this.pst.setString(8, Observacao.getText());
/* 12103 */         this.pst.setString(9, "" + Nrecibo);
/*       */         
/* 12105 */         int resultado = this.pst.executeUpdate();
/* 12106 */         if (resultado == 1) {
/*       */           
/* 12108 */           String dt = this.jLabel21.getText();
/* 12109 */           String hr = this.jLabel22.getText();
/* 12110 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 12111 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 09 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/* 12114 */           Document documentoPDF = new Document();
/*       */           
/* 12116 */           Date dia = new Date();
/* 12117 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 12118 */           String dataDia = formatar1.format(dia);
/*       */           
/* 12120 */           Date mes = new Date();
/* 12121 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 12122 */           String dataMes = formatar2.format(mes);
/*       */           
/* 12124 */           Date ano = new Date();
/* 12125 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 12126 */           String dataAno = formatar3.format(ano);
/*       */           
/* 12128 */           Date hora = new Date();
/* 12129 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 12130 */           String horarioLoc = formata.format(hora);
/*       */           
/* 12132 */           String dT = this.jLabel21.getText();
/* 12133 */           String valor = Valor.getText();
/* 12134 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 12135 */           String visitante = Socio.getText();
/* 12136 */           String ndoc = Ntitulo.getText();
/* 12137 */           String observacoes = Observacao.getText();
/*       */           
/* 12139 */           String Pontilhado = ".............................................................................";
/*       */           
/* 12141 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIOFDS_GREENFEE_9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 12144 */           documentoPDF.open();
/*       */           
/* 12146 */           Font myfont = new Font();
/* 12147 */           myfont.setStyle(0);
/* 12148 */           myfont.setSize(9.0F);
/*       */           
/* 12150 */           Font myfont1 = new Font();
/* 12151 */           myfont1.setStyle(1);
/* 12152 */           myfont1.setSize(11.0F);
/*       */           
/* 12154 */           Font myfont2 = new Font();
/* 12155 */           myfont2.setStyle(0);
/* 12156 */           myfont2.setSize(9.0F);
/*       */           
/* 12158 */           Font myfont3 = new Font();
/* 12159 */           myfont3.setStyle(1);
/* 12160 */           myfont3.setColor(204, 89, 51);
/* 12161 */           myfont3.setSize(9.0F);
/*       */           
/* 12163 */           Font myfont4 = new Font();
/* 12164 */           myfont4.setStyle(1);
/* 12165 */           myfont4.setSize(14.0F);
/*       */           
/* 12167 */           Font myfont5 = new Font();
/* 12168 */           myfont5.setStyle(0);
/* 12169 */           myfont5.setSize(11.0F);
/*       */           
/* 12171 */           Font myfont6 = new Font();
/* 12172 */           myfont6.setStyle(1);
/* 12173 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 12176 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 12180 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSabDomFer9B.png");
/* 12181 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regraSocio.png");
/* 12182 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 12186 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 12187 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 12188 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 12190 */           documentoPDF.newPage();
/*       */           
/* 12192 */           PdfPTable tbl = new PdfPTable(1);
/* 12193 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 12195 */           imagem1.setAlignment(1);
/*       */           
/* 12197 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 12199 */           documentoPDF.add((Element)tbl);
/*       */           
/* 12201 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 12202 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante, myfont));
/* 12203 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 12204 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 12205 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 12206 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12207 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12208 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 12209 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12211 */           header0.setColspan(1);
/* 12212 */           header1.setColspan(1);
/* 12213 */           header2.setColspan(1);
/* 12214 */           header3.setColspan(1);
/*       */           
/* 12216 */           tbl1.setWidthPercentage(105.0F);
/* 12217 */           tbl1.addCell(header0);
/* 12218 */           tbl1.addCell(header1);
/* 12219 */           tbl1.addCell(header2);
/* 12220 */           tbl1.addCell(header3);
/*       */           
/* 12222 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 12224 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 12225 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Sócio\n" + observacoes + "\n", myfont));
/* 12226 */           header30.setHorizontalAlignment(1);
/* 12227 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 12228 */           header30.setColspan(1);
/*       */           
/* 12230 */           tbl20.setWidthPercentage(105.0F);
/* 12231 */           tbl20.addCell(header30);
/*       */           
/* 12233 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 12235 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 12236 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 12238 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12239 */           header7.setHorizontalAlignment(1);
/*       */           
/* 12241 */           header7.setColspan(1);
/*       */           
/* 12243 */           tbl3.setWidthPercentage(105.0F);
/* 12244 */           tbl3.addCell(header7);
/*       */           
/* 12246 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 12248 */           PdfPTable tbl4 = new PdfPTable(1);
/* 12249 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 12251 */           regraGreenFee.setAlignment(1);
/*       */           
/* 12253 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 12255 */           documentoPDF.add((Element)tbl4);
/* 12256 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 12257 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 12258 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12259 */           header53.setHorizontalAlignment(1);
/* 12260 */           header53.setColspan(1);
/* 12261 */           tbl15.setWidthPercentage(105.0F);
/* 12262 */           tbl15.addCell(header53);
/* 12263 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 12265 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 12268 */           PdfPTable tbl6 = new PdfPTable(1);
/* 12269 */           tbl6.setWidthPercentage(105.0F);
/* 12270 */           imagem1.setAlignment(1);
/* 12271 */           documentoPDF.add((Element)imagem1);
/* 12272 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 12274 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 12275 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 12276 */           header33.setHorizontalAlignment(1);
/* 12277 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 12278 */           header33.setColspan(1);
/*       */           
/* 12280 */           tbl23.setWidthPercentage(105.0F);
/* 12281 */           tbl23.addCell(header33);
/*       */           
/* 12283 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 12285 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 12286 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante + " - Nº Título : " + ndoc, myfont));
/* 12287 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 12288 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 12289 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 12290 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12291 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12292 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 12293 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12295 */           header20.setColspan(1);
/* 12296 */           header21.setColspan(1);
/* 12297 */           header22.setColspan(1);
/* 12298 */           header23.setColspan(1);
/*       */           
/* 12300 */           tbl7.setWidthPercentage(105.0F);
/* 12301 */           tbl7.addCell(header20);
/* 12302 */           tbl7.addCell(header21);
/* 12303 */           tbl7.addCell(header22);
/* 12304 */           tbl7.addCell(header23);
/*       */           
/* 12306 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 12308 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 12309 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 12310 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 12312 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 12313 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12315 */           header24.setColspan(1);
/* 12316 */           header25.setColspan(1);
/*       */           
/* 12318 */           tbl8.setWidthPercentage(105.0F);
/* 12319 */           tbl8.addCell(header24);
/* 12320 */           tbl8.addCell(header25);
/* 12321 */           documentoPDF.add((Element)tbl8);
/* 12322 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 12323 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 12324 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12325 */           header533.setHorizontalAlignment(1);
/* 12326 */           header533.setColspan(1);
/*       */           
/* 12328 */           tbl111.setWidthPercentage(105.0F);
/* 12329 */           tbl111.addCell(header533);
/*       */           
/* 12331 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 12333 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 12334 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 12335 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 12337 */           header28.setHorizontalAlignment(1);
/* 12338 */           header29.setHorizontalAlignment(1);
/* 12339 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12340 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12342 */           header28.setColspan(1);
/* 12343 */           header29.setColspan(1);
/*       */           
/* 12345 */           tbl9.setWidthPercentage(105.0F);
/* 12346 */           tbl9.addCell(header28);
/* 12347 */           tbl9.addCell(header29);
/* 12348 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 12350 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 12353 */           PdfPTable tbl66 = new PdfPTable(1);
/* 12354 */           tbl66.setWidthPercentage(105.0F);
/* 12355 */           imagem1.setAlignment(1);
/* 12356 */           documentoPDF.add((Element)imagem1);
/* 12357 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 12359 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 12360 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 12361 */           header333.setHorizontalAlignment(1);
/* 12362 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 12363 */           header333.setColspan(1);
/*       */           
/* 12365 */           tbl233.setWidthPercentage(105.0F);
/* 12366 */           tbl233.addCell(header333);
/*       */           
/* 12368 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 12370 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 12371 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante + " - Nº Título : " + ndoc, myfont));
/* 12372 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 12373 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 12374 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 12375 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12376 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12377 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 12378 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12380 */           header200.setColspan(1);
/* 12381 */           header211.setColspan(1);
/* 12382 */           header222.setColspan(1);
/* 12383 */           header233.setColspan(1);
/*       */           
/* 12385 */           tbl77.setWidthPercentage(105.0F);
/* 12386 */           tbl77.addCell(header200);
/* 12387 */           tbl77.addCell(header211);
/* 12388 */           tbl77.addCell(header222);
/* 12389 */           tbl77.addCell(header233);
/*       */           
/* 12391 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 12393 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 12394 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 12395 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 12397 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 12398 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12400 */           header244.setColspan(1);
/* 12401 */           header255.setColspan(1);
/*       */           
/* 12403 */           tbl88.setWidthPercentage(105.0F);
/* 12404 */           tbl88.addCell(header244);
/* 12405 */           tbl88.addCell(header255);
/* 12406 */           documentoPDF.add((Element)tbl88);
/* 12407 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 12408 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 12409 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12410 */           header5333.setHorizontalAlignment(1);
/* 12411 */           header5333.setColspan(1);
/*       */           
/* 12413 */           tbl1110.setWidthPercentage(105.0F);
/* 12414 */           tbl1110.addCell(header533);
/*       */           
/* 12416 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 12418 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 12419 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 12420 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 12422 */           header288.setHorizontalAlignment(1);
/* 12423 */           header299.setHorizontalAlignment(1);
/* 12424 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12425 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12427 */           header288.setColspan(1);
/* 12428 */           header299.setColspan(1);
/*       */           
/* 12430 */           tbl99.setWidthPercentage(105.0F);
/* 12431 */           tbl99.addCell(header288);
/* 12432 */           tbl99.addCell(header299);
/* 12433 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 12435 */           documentoPDF.close();
/*       */           
/* 12437 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIOFDS_GREENFEE_9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 12441 */           if (resultado == 0) {
/* 12442 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 12445 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 12448 */       } catch (SQLException e) {
/*       */         
/* 12450 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFeeSocio18BFds() throws SQLException, IOException, DocumentException {
/* 12460 */     String caminhoImagens = this.lblCamImg.getText();
/* 12461 */     String valorGreenFee18BFds = this.lblGf18bfds.getText();
/* 12462 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeSocioJoptinPane18BFds.jpg");
/*       */     
/* 12464 */     JTextField Valor = new JTextField(valorGreenFee18BFds);
/* 12465 */     JTextField Socio = new JTextField("");
/* 12466 */     JTextField Ntitulo = new JTextField("");
/* 12467 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 12469 */     Object[] vlrEvisitante = { "ASSOCIADO\n(SÁBADO/DOMINGO/FERIADO)\n", "CONFIRME O VALOR R$ ", Valor, "NOME DO SÓCIO ", Socio, "Nº Título", Ntitulo, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 12473 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 18 BURACOS ", 2);
/*       */     
/* 12475 */     String[] optionsPag1 = { "LANÇAR NA MENALIDADE", "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 12481 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 12482 */     pg.setSelectedIndex(0);
/* 12483 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 12486 */     String formaDePagamento = selpg.toString();
/* 12487 */     String GreenFee = "GREEN FEE 18 BURACOS (SÁBADO/DOMINGO/FERIADO)";
/*       */     
/* 12489 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 12491 */     Random N2 = new Random();
/* 12492 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 12494 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 12496 */     if (Socio.getText().isEmpty()) {
/* 12497 */       JOptionPane.showMessageDialog(null, "Digite o nome do associado", "Erro no lançamento", 0);
/* 12498 */       GreenFeeSocio18BFds();
/* 12499 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 12502 */     if (Ntitulo.getText().isEmpty()) {
/* 12503 */       JOptionPane.showMessageDialog(null, "Informe o número do título do associado.", "Erro no lançamento", 0);
/* 12504 */       GreenFeeSocio18BFds();
/* 12505 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/* 12507 */     if (option == 0) {
/*       */       
/* 12509 */       String sql = "INSERT INTO green_fee_visitante_socio(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,SOCIO,N_TITULO,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 12512 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 12514 */         this.pst.setString(1, GreenFee);
/* 12515 */         this.pst.setString(2, Valor.getText());
/* 12516 */         this.pst.setString(3, formaDePagamento);
/* 12517 */         this.pst.setString(4, Socio.getText());
/* 12518 */         this.pst.setString(5, Ntitulo.getText());
/* 12519 */         this.pst.setString(6, this.jLabel21.getText());
/* 12520 */         this.pst.setString(7, this.jLabel22.getText());
/* 12521 */         this.pst.setString(8, Observacao.getText());
/* 12522 */         this.pst.setString(9, "" + Nrecibo);
/*       */         
/* 12524 */         int resultado = this.pst.executeUpdate();
/* 12525 */         if (resultado == 1) {
/*       */           
/* 12527 */           String dt = this.jLabel21.getText();
/* 12528 */           String hr = this.jLabel22.getText();
/* 12529 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 12530 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 18 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/* 12533 */           Document documentoPDF = new Document();
/*       */           
/* 12535 */           Date dia = new Date();
/* 12536 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 12537 */           String dataDia = formatar1.format(dia);
/*       */           
/* 12539 */           Date mes = new Date();
/* 12540 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 12541 */           String dataMes = formatar2.format(mes);
/*       */           
/* 12543 */           Date ano = new Date();
/* 12544 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 12545 */           String dataAno = formatar3.format(ano);
/*       */           
/* 12547 */           Date hora = new Date();
/* 12548 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 12549 */           String horarioLoc = formata.format(hora);
/*       */           
/* 12551 */           String dT = this.jLabel21.getText();
/* 12552 */           String valor = Valor.getText();
/* 12553 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 12554 */           String visitante = Socio.getText();
/* 12555 */           String ndoc = Ntitulo.getText();
/* 12556 */           String observacoes = Observacao.getText();
/*       */           
/* 12558 */           String Pontilhado = ".............................................................................";
/*       */           
/* 12560 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_SOCIOFDS_GREENFEE_18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 12563 */           documentoPDF.open();
/*       */           
/* 12565 */           Font myfont = new Font();
/* 12566 */           myfont.setStyle(0);
/* 12567 */           myfont.setSize(9.0F);
/*       */           
/* 12569 */           Font myfont1 = new Font();
/* 12570 */           myfont1.setStyle(1);
/* 12571 */           myfont1.setSize(11.0F);
/*       */           
/* 12573 */           Font myfont2 = new Font();
/* 12574 */           myfont2.setStyle(0);
/* 12575 */           myfont2.setSize(9.0F);
/*       */           
/* 12577 */           Font myfont3 = new Font();
/* 12578 */           myfont3.setStyle(1);
/* 12579 */           myfont3.setColor(204, 89, 51);
/* 12580 */           myfont3.setSize(9.0F);
/*       */           
/* 12582 */           Font myfont4 = new Font();
/* 12583 */           myfont4.setStyle(1);
/* 12584 */           myfont4.setSize(14.0F);
/*       */           
/* 12586 */           Font myfont5 = new Font();
/* 12587 */           myfont5.setStyle(0);
/* 12588 */           myfont5.setSize(11.0F);
/*       */           
/* 12590 */           Font myfont6 = new Font();
/* 12591 */           myfont6.setStyle(1);
/* 12592 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 12595 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 12599 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSabDomFer18B.png");
/* 12600 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regraSocio.png");
/* 12601 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 12605 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 12606 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 12607 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 12609 */           documentoPDF.newPage();
/*       */           
/* 12611 */           PdfPTable tbl = new PdfPTable(1);
/* 12612 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 12614 */           imagem1.setAlignment(1);
/*       */           
/* 12616 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 12618 */           documentoPDF.add((Element)tbl);
/*       */           
/* 12620 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 12621 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante, myfont));
/* 12622 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 12623 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 12624 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 12625 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12626 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12627 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 12628 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12630 */           header0.setColspan(1);
/* 12631 */           header1.setColspan(1);
/* 12632 */           header2.setColspan(1);
/* 12633 */           header3.setColspan(1);
/*       */           
/* 12635 */           tbl1.setWidthPercentage(105.0F);
/* 12636 */           tbl1.addCell(header0);
/* 12637 */           tbl1.addCell(header1);
/* 12638 */           tbl1.addCell(header2);
/* 12639 */           tbl1.addCell(header3);
/*       */           
/* 12641 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 12643 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 12644 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Sócio\n" + observacoes + "\n", myfont));
/* 12645 */           header30.setHorizontalAlignment(1);
/* 12646 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 12647 */           header30.setColspan(1);
/*       */           
/* 12649 */           tbl20.setWidthPercentage(105.0F);
/* 12650 */           tbl20.addCell(header30);
/*       */           
/* 12652 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 12654 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 12655 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 12657 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12658 */           header7.setHorizontalAlignment(1);
/*       */           
/* 12660 */           header7.setColspan(1);
/*       */           
/* 12662 */           tbl3.setWidthPercentage(105.0F);
/* 12663 */           tbl3.addCell(header7);
/*       */           
/* 12665 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 12667 */           PdfPTable tbl4 = new PdfPTable(1);
/* 12668 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 12670 */           regraGreenFee.setAlignment(1);
/*       */           
/* 12672 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 12674 */           documentoPDF.add((Element)tbl4);
/* 12675 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 12676 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 12677 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12678 */           header53.setHorizontalAlignment(1);
/* 12679 */           header53.setColspan(1);
/* 12680 */           tbl15.setWidthPercentage(105.0F);
/* 12681 */           tbl15.addCell(header53);
/* 12682 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 12684 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 12687 */           PdfPTable tbl6 = new PdfPTable(1);
/* 12688 */           tbl6.setWidthPercentage(105.0F);
/* 12689 */           imagem1.setAlignment(1);
/* 12690 */           documentoPDF.add((Element)imagem1);
/* 12691 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 12693 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 12694 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 12695 */           header33.setHorizontalAlignment(1);
/* 12696 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 12697 */           header33.setColspan(1);
/*       */           
/* 12699 */           tbl23.setWidthPercentage(105.0F);
/* 12700 */           tbl23.addCell(header33);
/*       */           
/* 12702 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 12704 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 12705 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante + " - Nº Título : " + ndoc, myfont));
/* 12706 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 12707 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 12708 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 12709 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12710 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12711 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 12712 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12714 */           header20.setColspan(1);
/* 12715 */           header21.setColspan(1);
/* 12716 */           header22.setColspan(1);
/* 12717 */           header23.setColspan(1);
/*       */           
/* 12719 */           tbl7.setWidthPercentage(105.0F);
/* 12720 */           tbl7.addCell(header20);
/* 12721 */           tbl7.addCell(header21);
/* 12722 */           tbl7.addCell(header22);
/* 12723 */           tbl7.addCell(header23);
/*       */           
/* 12725 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 12727 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 12728 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 12729 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 12731 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 12732 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12734 */           header24.setColspan(1);
/* 12735 */           header25.setColspan(1);
/*       */           
/* 12737 */           tbl8.setWidthPercentage(105.0F);
/* 12738 */           tbl8.addCell(header24);
/* 12739 */           tbl8.addCell(header25);
/* 12740 */           documentoPDF.add((Element)tbl8);
/* 12741 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 12742 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 12743 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12744 */           header533.setHorizontalAlignment(1);
/* 12745 */           header533.setColspan(1);
/*       */           
/* 12747 */           tbl111.setWidthPercentage(105.0F);
/* 12748 */           tbl111.addCell(header533);
/*       */           
/* 12750 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 12752 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 12753 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 12754 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 12756 */           header28.setHorizontalAlignment(1);
/* 12757 */           header29.setHorizontalAlignment(1);
/* 12758 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12759 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12761 */           header28.setColspan(1);
/* 12762 */           header29.setColspan(1);
/*       */           
/* 12764 */           tbl9.setWidthPercentage(105.0F);
/* 12765 */           tbl9.addCell(header28);
/* 12766 */           tbl9.addCell(header29);
/* 12767 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 12769 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 12772 */           PdfPTable tbl66 = new PdfPTable(1);
/* 12773 */           tbl66.setWidthPercentage(105.0F);
/* 12774 */           imagem1.setAlignment(1);
/* 12775 */           documentoPDF.add((Element)imagem1);
/* 12776 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 12778 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 12779 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 12780 */           header333.setHorizontalAlignment(1);
/* 12781 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 12782 */           header333.setColspan(1);
/*       */           
/* 12784 */           tbl233.setWidthPercentage(105.0F);
/* 12785 */           tbl233.addCell(header333);
/*       */           
/* 12787 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 12789 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 12790 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Sócio : " + visitante + " - Nº Título : " + ndoc, myfont));
/* 12791 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 12792 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 12793 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 12794 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12795 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12796 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 12797 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12799 */           header200.setColspan(1);
/* 12800 */           header211.setColspan(1);
/* 12801 */           header222.setColspan(1);
/* 12802 */           header233.setColspan(1);
/*       */           
/* 12804 */           tbl77.setWidthPercentage(105.0F);
/* 12805 */           tbl77.addCell(header200);
/* 12806 */           tbl77.addCell(header211);
/* 12807 */           tbl77.addCell(header222);
/* 12808 */           tbl77.addCell(header233);
/*       */           
/* 12810 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 12812 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 12813 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 12814 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 12816 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 12817 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12819 */           header244.setColspan(1);
/* 12820 */           header255.setColspan(1);
/*       */           
/* 12822 */           tbl88.setWidthPercentage(105.0F);
/* 12823 */           tbl88.addCell(header244);
/* 12824 */           tbl88.addCell(header255);
/* 12825 */           documentoPDF.add((Element)tbl88);
/* 12826 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 12827 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Sócio : " + visitante + " - Nº Título : " + ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 12828 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12829 */           header5333.setHorizontalAlignment(1);
/* 12830 */           header5333.setColspan(1);
/*       */           
/* 12832 */           tbl1110.setWidthPercentage(105.0F);
/* 12833 */           tbl1110.addCell(header533);
/*       */           
/* 12835 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 12837 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 12838 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 12839 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 12841 */           header288.setHorizontalAlignment(1);
/* 12842 */           header299.setHorizontalAlignment(1);
/* 12843 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 12844 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 12846 */           header288.setColspan(1);
/* 12847 */           header299.setColspan(1);
/*       */           
/* 12849 */           tbl99.setWidthPercentage(105.0F);
/* 12850 */           tbl99.addCell(header288);
/* 12851 */           tbl99.addCell(header299);
/* 12852 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 12854 */           documentoPDF.close();
/*       */           
/* 12856 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_SOCIOFDS_GREENFEE_18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 12860 */           if (resultado == 0) {
/* 12861 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 12864 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 12867 */       } catch (SQLException e) {
/*       */         
/* 12869 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFeeConvidado9Bs() throws SQLException, IOException, DocumentException {
/* 12879 */     String caminhoImagens = this.lblCamImg.getText();
/* 12880 */     String valorGreenFee9BCvs = this.lblGf9bsConvidado.getText();
/*       */     
/* 12882 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeConviteJoptinPane9Bs.jpg");
/*       */     
/* 12884 */     JTextField Valor = new JTextField(valorGreenFee9BCvs);
/* 12885 */     JTextField Convidado = new JTextField("");
/*       */     
/* 12887 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 12889 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 12895 */     JComboBox<String> doc = new JComboBox<>(documento);
/* 12896 */     doc.setSelectedIndex(0);
/* 12897 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/* 12899 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/* 12901 */     String Ndoc = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/* 12903 */     Object[] vlrEvisitante = { "\n(TERÇA A SEXTA)\n", "CONFIRME O VALOR R$ ", Valor, "CONVIDADO ", Convidado, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 12907 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 09 BURACOS ", 2);
/*       */     
/* 12909 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 12915 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 12916 */     pg.setSelectedIndex(0);
/* 12917 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 12920 */     String formaDePagamento = selpg.toString();
/* 12921 */     String GreenFee = "GREEN FEE 09 BURACOS (TERÇA A SEXTA)";
/*       */     
/* 12923 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 12925 */     Random N2 = new Random();
/* 12926 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 12928 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 12930 */     if (Convidado.getText().isEmpty()) {
/* 12931 */       JOptionPane.showMessageDialog(null, "Informe o nome do convidado", "Erro no lançamento", 0);
/* 12932 */       GreenFeeConvidado9Bs();
/* 12933 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 12936 */     if (Ndoc.isEmpty()) {
/* 12937 */       JOptionPane.showMessageDialog(null, "Informe o número do" + tipoDeDocumento, "Erro no lançamento", 0);
/* 12938 */       GreenFeeConvidado9Bs();
/* 12939 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 12942 */     if (option == 0) {
/*       */       
/* 12944 */       String sql = "INSERT INTO green_fee_visitante_convidado(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,CONVIDADO,DOCUMENTO,N_DOC,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 12947 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 12949 */         this.pst.setString(1, GreenFee);
/* 12950 */         this.pst.setString(2, Valor.getText());
/* 12951 */         this.pst.setString(3, formaDePagamento);
/* 12952 */         this.pst.setString(4, Convidado.getText());
/* 12953 */         this.pst.setString(5, tipoDeDocumento);
/* 12954 */         this.pst.setString(6, Ndoc);
/* 12955 */         this.pst.setString(7, this.jLabel21.getText());
/* 12956 */         this.pst.setString(8, this.jLabel22.getText());
/* 12957 */         this.pst.setString(9, Observacao.getText());
/* 12958 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/* 12960 */         int resultado = this.pst.executeUpdate();
/* 12961 */         if (resultado == 1) {
/*       */           
/* 12963 */           String dt = this.jLabel21.getText();
/* 12964 */           String hr = this.jLabel22.getText();
/* 12965 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 12966 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 09 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/* 12969 */           Document documentoPDF = new Document();
/*       */           
/* 12971 */           Date dia = new Date();
/* 12972 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 12973 */           String dataDia = formatar1.format(dia);
/*       */           
/* 12975 */           Date mes = new Date();
/* 12976 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 12977 */           String dataMes = formatar2.format(mes);
/*       */           
/* 12979 */           Date ano = new Date();
/* 12980 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 12981 */           String dataAno = formatar3.format(ano);
/*       */           
/* 12983 */           Date hora = new Date();
/* 12984 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 12985 */           String horarioLoc = formata.format(hora);
/*       */           
/* 12987 */           String dT = this.jLabel21.getText();
/* 12988 */           String valor = Valor.getText();
/* 12989 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 12990 */           String visitante = Convidado.getText();
/* 12991 */           String observacoes = Observacao.getText();
/* 12992 */           String Pontilhado = ".............................................................................";
/*       */           
/* 12994 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_CONVIDADO_GREENFEE_9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 12997 */           documentoPDF.open();
/*       */           
/* 12999 */           Font myfont = new Font();
/* 13000 */           myfont.setStyle(0);
/* 13001 */           myfont.setSize(9.0F);
/*       */           
/* 13003 */           Font myfont1 = new Font();
/* 13004 */           myfont1.setStyle(1);
/* 13005 */           myfont1.setSize(11.0F);
/*       */           
/* 13007 */           Font myfont2 = new Font();
/* 13008 */           myfont2.setStyle(0);
/* 13009 */           myfont2.setSize(9.0F);
/*       */           
/* 13011 */           Font myfont3 = new Font();
/* 13012 */           myfont3.setStyle(1);
/* 13013 */           myfont3.setColor(204, 89, 51);
/* 13014 */           myfont3.setSize(9.0F);
/*       */           
/* 13016 */           Font myfont4 = new Font();
/* 13017 */           myfont4.setStyle(1);
/* 13018 */           myfont4.setSize(14.0F);
/*       */           
/* 13020 */           Font myfont5 = new Font();
/* 13021 */           myfont5.setStyle(0);
/* 13022 */           myfont5.setSize(11.0F);
/*       */           
/* 13024 */           Font myfont6 = new Font();
/* 13025 */           myfont6.setStyle(1);
/* 13026 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 13029 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 13033 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSemana9B.png");
/* 13034 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regraConvite.png");
/* 13035 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 13039 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 13040 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 13041 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 13043 */           documentoPDF.newPage();
/*       */           
/* 13045 */           PdfPTable tbl = new PdfPTable(1);
/* 13046 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 13048 */           imagem1.setAlignment(1);
/*       */           
/* 13050 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 13052 */           documentoPDF.add((Element)tbl);
/*       */           
/* 13054 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13055 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante, myfont));
/* 13056 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 13057 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 13058 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 13059 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13060 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13061 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13062 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13064 */           header0.setColspan(1);
/* 13065 */           header1.setColspan(1);
/* 13066 */           header2.setColspan(1);
/* 13067 */           header3.setColspan(1);
/*       */           
/* 13069 */           tbl1.setWidthPercentage(105.0F);
/* 13070 */           tbl1.addCell(header0);
/* 13071 */           tbl1.addCell(header1);
/* 13072 */           tbl1.addCell(header2);
/* 13073 */           tbl1.addCell(header3);
/*       */           
/* 13075 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 13077 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 13078 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Convidado\n" + observacoes + "\n", myfont));
/* 13079 */           header30.setHorizontalAlignment(1);
/* 13080 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 13081 */           header30.setColspan(1);
/*       */           
/* 13083 */           tbl20.setWidthPercentage(105.0F);
/* 13084 */           tbl20.addCell(header30);
/*       */           
/* 13086 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 13088 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 13089 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 13091 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13092 */           header7.setHorizontalAlignment(1);
/*       */           
/* 13094 */           header7.setColspan(1);
/*       */           
/* 13096 */           tbl3.setWidthPercentage(105.0F);
/* 13097 */           tbl3.addCell(header7);
/*       */           
/* 13099 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 13101 */           PdfPTable tbl4 = new PdfPTable(1);
/* 13102 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 13104 */           regraGreenFee.setAlignment(1);
/*       */           
/* 13106 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 13108 */           documentoPDF.add((Element)tbl4);
/* 13109 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 13110 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 13111 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13112 */           header53.setHorizontalAlignment(1);
/* 13113 */           header53.setColspan(1);
/* 13114 */           tbl15.setWidthPercentage(105.0F);
/* 13115 */           tbl15.addCell(header53);
/* 13116 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 13118 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 13121 */           PdfPTable tbl6 = new PdfPTable(1);
/* 13122 */           tbl6.setWidthPercentage(105.0F);
/* 13123 */           imagem1.setAlignment(1);
/* 13124 */           documentoPDF.add((Element)imagem1);
/* 13125 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 13127 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 13128 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 13129 */           header33.setHorizontalAlignment(1);
/* 13130 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 13131 */           header33.setColspan(1);
/*       */           
/* 13133 */           tbl23.setWidthPercentage(105.0F);
/* 13134 */           tbl23.addCell(header33);
/*       */           
/* 13136 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 13138 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13139 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 13140 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 13141 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 13142 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 13143 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13144 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13145 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13146 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13148 */           header20.setColspan(1);
/* 13149 */           header21.setColspan(1);
/* 13150 */           header22.setColspan(1);
/* 13151 */           header23.setColspan(1);
/*       */           
/* 13153 */           tbl7.setWidthPercentage(105.0F);
/* 13154 */           tbl7.addCell(header20);
/* 13155 */           tbl7.addCell(header21);
/* 13156 */           tbl7.addCell(header22);
/* 13157 */           tbl7.addCell(header23);
/*       */           
/* 13159 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 13161 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13162 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 13163 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 13165 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13166 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13168 */           header24.setColspan(1);
/* 13169 */           header25.setColspan(1);
/*       */           
/* 13171 */           tbl8.setWidthPercentage(105.0F);
/* 13172 */           tbl8.addCell(header24);
/* 13173 */           tbl8.addCell(header25);
/* 13174 */           documentoPDF.add((Element)tbl8);
/* 13175 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 13176 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 13177 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13178 */           header533.setHorizontalAlignment(1);
/* 13179 */           header533.setColspan(1);
/*       */           
/* 13181 */           tbl111.setWidthPercentage(105.0F);
/* 13182 */           tbl111.addCell(header533);
/*       */           
/* 13184 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 13186 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 13187 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 13188 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 13190 */           header28.setHorizontalAlignment(1);
/* 13191 */           header29.setHorizontalAlignment(1);
/* 13192 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13193 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13195 */           header28.setColspan(1);
/* 13196 */           header29.setColspan(1);
/*       */           
/* 13198 */           tbl9.setWidthPercentage(105.0F);
/* 13199 */           tbl9.addCell(header28);
/* 13200 */           tbl9.addCell(header29);
/* 13201 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 13203 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 13206 */           PdfPTable tbl66 = new PdfPTable(1);
/* 13207 */           tbl66.setWidthPercentage(105.0F);
/* 13208 */           imagem1.setAlignment(1);
/* 13209 */           documentoPDF.add((Element)imagem1);
/* 13210 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 13212 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 13213 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 13214 */           header333.setHorizontalAlignment(1);
/* 13215 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 13216 */           header333.setColspan(1);
/*       */           
/* 13218 */           tbl233.setWidthPercentage(105.0F);
/* 13219 */           tbl233.addCell(header333);
/*       */           
/* 13221 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 13223 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13224 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 13225 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 13226 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 13227 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 13228 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13229 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13230 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13231 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13233 */           header200.setColspan(1);
/* 13234 */           header211.setColspan(1);
/* 13235 */           header222.setColspan(1);
/* 13236 */           header233.setColspan(1);
/*       */           
/* 13238 */           tbl77.setWidthPercentage(105.0F);
/* 13239 */           tbl77.addCell(header200);
/* 13240 */           tbl77.addCell(header211);
/* 13241 */           tbl77.addCell(header222);
/* 13242 */           tbl77.addCell(header233);
/*       */           
/* 13244 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 13246 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13247 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 13248 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 13250 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13251 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13253 */           header244.setColspan(1);
/* 13254 */           header255.setColspan(1);
/*       */           
/* 13256 */           tbl88.setWidthPercentage(105.0F);
/* 13257 */           tbl88.addCell(header244);
/* 13258 */           tbl88.addCell(header255);
/* 13259 */           documentoPDF.add((Element)tbl88);
/* 13260 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 13261 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 13262 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13263 */           header5333.setHorizontalAlignment(1);
/* 13264 */           header5333.setColspan(1);
/*       */           
/* 13266 */           tbl1110.setWidthPercentage(105.0F);
/* 13267 */           tbl1110.addCell(header533);
/*       */           
/* 13269 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 13271 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 13272 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 13273 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 13275 */           header288.setHorizontalAlignment(1);
/* 13276 */           header299.setHorizontalAlignment(1);
/* 13277 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13278 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13280 */           header288.setColspan(1);
/* 13281 */           header299.setColspan(1);
/*       */           
/* 13283 */           tbl99.setWidthPercentage(105.0F);
/* 13284 */           tbl99.addCell(header288);
/* 13285 */           tbl99.addCell(header299);
/* 13286 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 13288 */           documentoPDF.close();
/*       */           
/* 13290 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_CONVIDADO_GREENFEE_9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 13294 */           if (resultado == 0) {
/* 13295 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 13298 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 13301 */       } catch (SQLException e) {
/*       */         
/* 13303 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFeeConvidado18Bs() throws SQLException, IOException, DocumentException {
/* 13312 */     String caminhoImagens = this.lblCamImg.getText();
/* 13313 */     String valorGreenFee18BCvs = this.lblGf18bsConvidado.getText();
/*       */     
/* 13315 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeConviteJoptinPane18Bs.jpg");
/*       */     
/* 13317 */     JTextField Valor = new JTextField(valorGreenFee18BCvs);
/* 13318 */     JTextField Convidado = new JTextField("");
/*       */     
/* 13320 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 13322 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 13328 */     JComboBox<String> doc = new JComboBox<>(documento);
/* 13329 */     doc.setSelectedIndex(0);
/* 13330 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/* 13332 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/* 13334 */     String Ndoc = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/* 13336 */     Object[] vlrEvisitante = { "\n(TERÇA A SEXTA)\n", "CONFIRME O VALOR R$ ", Valor, "CONVIDADO ", Convidado, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 13340 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 18 BURACOS ", 2);
/*       */     
/* 13342 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 13348 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 13349 */     pg.setSelectedIndex(0);
/* 13350 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 13353 */     String formaDePagamento = selpg.toString();
/* 13354 */     String GreenFee = "GREEN FEE 18 BURACOS (TERÇA A SEXTA)";
/*       */     
/* 13356 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 13358 */     Random N2 = new Random();
/* 13359 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 13361 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 13363 */     if (Convidado.getText().isEmpty()) {
/* 13364 */       JOptionPane.showMessageDialog(null, "Informe o nome do convidado", "Erro no lançamento", 0);
/* 13365 */       GreenFeeConvidado18Bs();
/* 13366 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 13369 */     if (Ndoc.isEmpty()) {
/* 13370 */       JOptionPane.showMessageDialog(null, "Informe o número do" + tipoDeDocumento, "Erro no lançamento", 0);
/* 13371 */       GreenFeeConvidado18Bs();
/* 13372 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/* 13374 */     if (option == 0) {
/*       */       
/* 13376 */       String sql = "INSERT INTO green_fee_visitante_convidado(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,CONVIDADO,DOCUMENTO,N_DOC,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 13379 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 13381 */         this.pst.setString(1, GreenFee);
/* 13382 */         this.pst.setString(2, Valor.getText());
/* 13383 */         this.pst.setString(3, formaDePagamento);
/* 13384 */         this.pst.setString(4, Convidado.getText());
/* 13385 */         this.pst.setString(5, tipoDeDocumento);
/* 13386 */         this.pst.setString(6, Ndoc);
/* 13387 */         this.pst.setString(7, this.jLabel21.getText());
/* 13388 */         this.pst.setString(8, this.jLabel22.getText());
/* 13389 */         this.pst.setString(9, Observacao.getText());
/* 13390 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/* 13392 */         int resultado = this.pst.executeUpdate();
/* 13393 */         if (resultado == 1) {
/*       */           
/* 13395 */           String dt = this.jLabel21.getText();
/* 13396 */           String hr = this.jLabel22.getText();
/* 13397 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 13398 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 18 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/* 13401 */           Document documentoPDF = new Document();
/*       */           
/* 13403 */           Date dia = new Date();
/* 13404 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 13405 */           String dataDia = formatar1.format(dia);
/*       */           
/* 13407 */           Date mes = new Date();
/* 13408 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 13409 */           String dataMes = formatar2.format(mes);
/*       */           
/* 13411 */           Date ano = new Date();
/* 13412 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 13413 */           String dataAno = formatar3.format(ano);
/*       */           
/* 13415 */           Date hora = new Date();
/* 13416 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 13417 */           String horarioLoc = formata.format(hora);
/*       */           
/* 13419 */           String dT = this.jLabel21.getText();
/* 13420 */           String valor = Valor.getText();
/* 13421 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 13422 */           String visitante = Convidado.getText();
/* 13423 */           String observacoes = Observacao.getText();
/* 13424 */           String Pontilhado = ".............................................................................";
/*       */           
/* 13426 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_CONVIDADO_GREENFEE_18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 13429 */           documentoPDF.open();
/*       */           
/* 13431 */           Font myfont = new Font();
/* 13432 */           myfont.setStyle(0);
/* 13433 */           myfont.setSize(9.0F);
/*       */           
/* 13435 */           Font myfont1 = new Font();
/* 13436 */           myfont1.setStyle(1);
/* 13437 */           myfont1.setSize(11.0F);
/*       */           
/* 13439 */           Font myfont2 = new Font();
/* 13440 */           myfont2.setStyle(0);
/* 13441 */           myfont2.setSize(9.0F);
/*       */           
/* 13443 */           Font myfont3 = new Font();
/* 13444 */           myfont3.setStyle(1);
/* 13445 */           myfont3.setColor(204, 89, 51);
/* 13446 */           myfont3.setSize(9.0F);
/*       */           
/* 13448 */           Font myfont4 = new Font();
/* 13449 */           myfont4.setStyle(1);
/* 13450 */           myfont4.setSize(14.0F);
/*       */           
/* 13452 */           Font myfont5 = new Font();
/* 13453 */           myfont5.setStyle(0);
/* 13454 */           myfont5.setSize(11.0F);
/*       */           
/* 13456 */           Font myfont6 = new Font();
/* 13457 */           myfont6.setStyle(1);
/* 13458 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 13461 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 13465 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSemana18B.png");
/* 13466 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regraConvite.png");
/* 13467 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 13471 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 13472 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 13473 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 13475 */           documentoPDF.newPage();
/*       */           
/* 13477 */           PdfPTable tbl = new PdfPTable(1);
/* 13478 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 13480 */           imagem1.setAlignment(1);
/*       */           
/* 13482 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 13484 */           documentoPDF.add((Element)tbl);
/*       */           
/* 13486 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13487 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante, myfont));
/* 13488 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 13489 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 13490 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 13491 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13492 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13493 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13494 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13496 */           header0.setColspan(1);
/* 13497 */           header1.setColspan(1);
/* 13498 */           header2.setColspan(1);
/* 13499 */           header3.setColspan(1);
/*       */           
/* 13501 */           tbl1.setWidthPercentage(105.0F);
/* 13502 */           tbl1.addCell(header0);
/* 13503 */           tbl1.addCell(header1);
/* 13504 */           tbl1.addCell(header2);
/* 13505 */           tbl1.addCell(header3);
/*       */           
/* 13507 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 13509 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 13510 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Convidado\n" + observacoes + "\n", myfont));
/* 13511 */           header30.setHorizontalAlignment(1);
/* 13512 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 13513 */           header30.setColspan(1);
/*       */           
/* 13515 */           tbl20.setWidthPercentage(105.0F);
/* 13516 */           tbl20.addCell(header30);
/*       */           
/* 13518 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 13520 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 13521 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 13523 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13524 */           header7.setHorizontalAlignment(1);
/*       */           
/* 13526 */           header7.setColspan(1);
/*       */           
/* 13528 */           tbl3.setWidthPercentage(105.0F);
/* 13529 */           tbl3.addCell(header7);
/*       */           
/* 13531 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 13533 */           PdfPTable tbl4 = new PdfPTable(1);
/* 13534 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 13536 */           regraGreenFee.setAlignment(1);
/*       */           
/* 13538 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 13540 */           documentoPDF.add((Element)tbl4);
/* 13541 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 13542 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 13543 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13544 */           header53.setHorizontalAlignment(1);
/* 13545 */           header53.setColspan(1);
/* 13546 */           tbl15.setWidthPercentage(105.0F);
/* 13547 */           tbl15.addCell(header53);
/* 13548 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 13550 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 13553 */           PdfPTable tbl6 = new PdfPTable(1);
/* 13554 */           tbl6.setWidthPercentage(105.0F);
/* 13555 */           imagem1.setAlignment(1);
/* 13556 */           documentoPDF.add((Element)imagem1);
/* 13557 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 13559 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 13560 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 13561 */           header33.setHorizontalAlignment(1);
/* 13562 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 13563 */           header33.setColspan(1);
/*       */           
/* 13565 */           tbl23.setWidthPercentage(105.0F);
/* 13566 */           tbl23.addCell(header33);
/*       */           
/* 13568 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 13570 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13571 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 13572 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 13573 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 13574 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 13575 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13576 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13577 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13578 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13580 */           header20.setColspan(1);
/* 13581 */           header21.setColspan(1);
/* 13582 */           header22.setColspan(1);
/* 13583 */           header23.setColspan(1);
/*       */           
/* 13585 */           tbl7.setWidthPercentage(105.0F);
/* 13586 */           tbl7.addCell(header20);
/* 13587 */           tbl7.addCell(header21);
/* 13588 */           tbl7.addCell(header22);
/* 13589 */           tbl7.addCell(header23);
/*       */           
/* 13591 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 13593 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13594 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 13595 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 13597 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13598 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13600 */           header24.setColspan(1);
/* 13601 */           header25.setColspan(1);
/*       */           
/* 13603 */           tbl8.setWidthPercentage(105.0F);
/* 13604 */           tbl8.addCell(header24);
/* 13605 */           tbl8.addCell(header25);
/* 13606 */           documentoPDF.add((Element)tbl8);
/* 13607 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 13608 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 13609 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13610 */           header533.setHorizontalAlignment(1);
/* 13611 */           header533.setColspan(1);
/*       */           
/* 13613 */           tbl111.setWidthPercentage(105.0F);
/* 13614 */           tbl111.addCell(header533);
/*       */           
/* 13616 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 13618 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 13619 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 13620 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 13622 */           header28.setHorizontalAlignment(1);
/* 13623 */           header29.setHorizontalAlignment(1);
/* 13624 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13625 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13627 */           header28.setColspan(1);
/* 13628 */           header29.setColspan(1);
/*       */           
/* 13630 */           tbl9.setWidthPercentage(105.0F);
/* 13631 */           tbl9.addCell(header28);
/* 13632 */           tbl9.addCell(header29);
/* 13633 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 13635 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 13638 */           PdfPTable tbl66 = new PdfPTable(1);
/* 13639 */           tbl66.setWidthPercentage(105.0F);
/* 13640 */           imagem1.setAlignment(1);
/* 13641 */           documentoPDF.add((Element)imagem1);
/* 13642 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 13644 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 13645 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 13646 */           header333.setHorizontalAlignment(1);
/* 13647 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 13648 */           header333.setColspan(1);
/*       */           
/* 13650 */           tbl233.setWidthPercentage(105.0F);
/* 13651 */           tbl233.addCell(header333);
/*       */           
/* 13653 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 13655 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13656 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 13657 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 13658 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 13659 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 13660 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13661 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13662 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13663 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13665 */           header200.setColspan(1);
/* 13666 */           header211.setColspan(1);
/* 13667 */           header222.setColspan(1);
/* 13668 */           header233.setColspan(1);
/*       */           
/* 13670 */           tbl77.setWidthPercentage(105.0F);
/* 13671 */           tbl77.addCell(header200);
/* 13672 */           tbl77.addCell(header211);
/* 13673 */           tbl77.addCell(header222);
/* 13674 */           tbl77.addCell(header233);
/*       */           
/* 13676 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 13678 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13679 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 13680 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 13682 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13683 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13685 */           header244.setColspan(1);
/* 13686 */           header255.setColspan(1);
/*       */           
/* 13688 */           tbl88.setWidthPercentage(105.0F);
/* 13689 */           tbl88.addCell(header244);
/* 13690 */           tbl88.addCell(header255);
/* 13691 */           documentoPDF.add((Element)tbl88);
/* 13692 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 13693 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 13694 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13695 */           header5333.setHorizontalAlignment(1);
/* 13696 */           header5333.setColspan(1);
/*       */           
/* 13698 */           tbl1110.setWidthPercentage(105.0F);
/* 13699 */           tbl1110.addCell(header533);
/*       */           
/* 13701 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 13703 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 13704 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 13705 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 13707 */           header288.setHorizontalAlignment(1);
/* 13708 */           header299.setHorizontalAlignment(1);
/* 13709 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13710 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13712 */           header288.setColspan(1);
/* 13713 */           header299.setColspan(1);
/*       */           
/* 13715 */           tbl99.setWidthPercentage(105.0F);
/* 13716 */           tbl99.addCell(header288);
/* 13717 */           tbl99.addCell(header299);
/* 13718 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 13720 */           documentoPDF.close();
/*       */           
/* 13722 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_CONVIDADO_GREENFEE_18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 13726 */           if (resultado == 0) {
/* 13727 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 13730 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 13733 */       } catch (SQLException e) {
/*       */         
/* 13735 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFeeConvidado9BFds() throws SQLException, IOException, DocumentException {
/* 13744 */     String caminhoImagens = this.lblCamImg.getText();
/* 13745 */     String valorGreenFeeConvidado9BVFds = this.lblGf9bfdsConvidado.getText();
/*       */     
/* 13747 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeConvidadoJoptinPane9BFds.jpg");
/*       */     
/* 13749 */     JTextField Valor = new JTextField(valorGreenFeeConvidado9BVFds);
/* 13750 */     JTextField Convidado = new JTextField("");
/*       */     
/* 13752 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 13754 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 13760 */     JComboBox<String> doc = new JComboBox<>(documento);
/* 13761 */     doc.setSelectedIndex(0);
/* 13762 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/* 13764 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/* 13766 */     String Ndoc = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/* 13768 */     Object[] vlrEvisitante = { "\n(SÁBADO/DOMINGO/FERIADO)\n", "CONFIRME O VALOR R$ ", Valor, "CONVIDADO ", Convidado, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 13772 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 09 BURACOS", 2);
/*       */     
/* 13774 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 13780 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 13781 */     pg.setSelectedIndex(0);
/* 13782 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 13785 */     String formaDePagamento = selpg.toString();
/* 13786 */     String GreenFee = "GREEN FEE 09 BURACOS (SÁBADO/DOMINGO/FERIADO)";
/*       */     
/* 13788 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 13790 */     Random N2 = new Random();
/* 13791 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 13793 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 13795 */     if (Convidado.getText().isEmpty()) {
/* 13796 */       JOptionPane.showMessageDialog(null, "Informe o nome do convidado", "Erro no lançamento", 0);
/* 13797 */       GreenFeeConvidado9BFds();
/* 13798 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 13801 */     if (Ndoc.isEmpty()) {
/* 13802 */       JOptionPane.showMessageDialog(null, "Informe o número do" + tipoDeDocumento, "Erro no lançamento", 0);
/* 13803 */       GreenFeeConvidado9BFds();
/* 13804 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/* 13806 */     if (option == 0) {
/*       */       
/* 13808 */       String sql = "INSERT INTO green_fee_visitante_convidado(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,CONVIDADO,DOCUMENTO,N_DOC,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 13811 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 13813 */         this.pst.setString(1, GreenFee);
/* 13814 */         this.pst.setString(2, Valor.getText());
/* 13815 */         this.pst.setString(3, formaDePagamento);
/* 13816 */         this.pst.setString(4, Convidado.getText());
/* 13817 */         this.pst.setString(5, tipoDeDocumento);
/* 13818 */         this.pst.setString(6, Ndoc);
/* 13819 */         this.pst.setString(7, this.jLabel21.getText());
/* 13820 */         this.pst.setString(8, this.jLabel22.getText());
/* 13821 */         this.pst.setString(9, Observacao.getText());
/* 13822 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/* 13824 */         int resultado = this.pst.executeUpdate();
/* 13825 */         if (resultado == 1) {
/*       */           
/* 13827 */           String dt = this.jLabel21.getText();
/* 13828 */           String hr = this.jLabel22.getText();
/* 13829 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 13830 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 09 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/* 13833 */           Document documentoPDF = new Document();
/*       */           
/* 13835 */           Date dia = new Date();
/* 13836 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 13837 */           String dataDia = formatar1.format(dia);
/*       */           
/* 13839 */           Date mes = new Date();
/* 13840 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 13841 */           String dataMes = formatar2.format(mes);
/*       */           
/* 13843 */           Date ano = new Date();
/* 13844 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 13845 */           String dataAno = formatar3.format(ano);
/*       */           
/* 13847 */           Date hora = new Date();
/* 13848 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 13849 */           String horarioLoc = formata.format(hora);
/*       */           
/* 13851 */           String dT = this.jLabel21.getText();
/* 13852 */           String valor = Valor.getText();
/* 13853 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 13854 */           String visitante = Convidado.getText();
/* 13855 */           String observacoes = Observacao.getText();
/* 13856 */           String Pontilhado = ".............................................................................";
/*       */           
/* 13858 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_CONVIDADOFDS_GREENFEE_9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 13861 */           documentoPDF.open();
/*       */           
/* 13863 */           Font myfont = new Font();
/* 13864 */           myfont.setStyle(0);
/* 13865 */           myfont.setSize(9.0F);
/*       */           
/* 13867 */           Font myfont1 = new Font();
/* 13868 */           myfont1.setStyle(1);
/* 13869 */           myfont1.setSize(11.0F);
/*       */           
/* 13871 */           Font myfont2 = new Font();
/* 13872 */           myfont2.setStyle(0);
/* 13873 */           myfont2.setSize(9.0F);
/*       */           
/* 13875 */           Font myfont3 = new Font();
/* 13876 */           myfont3.setStyle(1);
/* 13877 */           myfont3.setColor(204, 89, 51);
/* 13878 */           myfont3.setSize(9.0F);
/*       */           
/* 13880 */           Font myfont4 = new Font();
/* 13881 */           myfont4.setStyle(1);
/* 13882 */           myfont4.setSize(14.0F);
/*       */           
/* 13884 */           Font myfont5 = new Font();
/* 13885 */           myfont5.setStyle(0);
/* 13886 */           myfont5.setSize(11.0F);
/*       */           
/* 13888 */           Font myfont6 = new Font();
/* 13889 */           myfont6.setStyle(1);
/* 13890 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 13893 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 13897 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSabDomFer9B.png");
/* 13898 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regraConvite.png");
/* 13899 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 13903 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 13904 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 13905 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 13907 */           documentoPDF.newPage();
/*       */           
/* 13909 */           PdfPTable tbl = new PdfPTable(1);
/* 13910 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 13912 */           imagem1.setAlignment(1);
/*       */           
/* 13914 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 13916 */           documentoPDF.add((Element)tbl);
/*       */           
/* 13918 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 13919 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante, myfont));
/* 13920 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 13921 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 13922 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 13923 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13924 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13925 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 13926 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 13928 */           header0.setColspan(1);
/* 13929 */           header1.setColspan(1);
/* 13930 */           header2.setColspan(1);
/* 13931 */           header3.setColspan(1);
/*       */           
/* 13933 */           tbl1.setWidthPercentage(105.0F);
/* 13934 */           tbl1.addCell(header0);
/* 13935 */           tbl1.addCell(header1);
/* 13936 */           tbl1.addCell(header2);
/* 13937 */           tbl1.addCell(header3);
/*       */           
/* 13939 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 13941 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 13942 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Convidado\n" + observacoes + "\n", myfont));
/* 13943 */           header30.setHorizontalAlignment(1);
/* 13944 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 13945 */           header30.setColspan(1);
/*       */           
/* 13947 */           tbl20.setWidthPercentage(105.0F);
/* 13948 */           tbl20.addCell(header30);
/*       */           
/* 13950 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 13952 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 13953 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 13955 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13956 */           header7.setHorizontalAlignment(1);
/*       */           
/* 13958 */           header7.setColspan(1);
/*       */           
/* 13960 */           tbl3.setWidthPercentage(105.0F);
/* 13961 */           tbl3.addCell(header7);
/*       */           
/* 13963 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 13965 */           PdfPTable tbl4 = new PdfPTable(1);
/* 13966 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 13968 */           regraGreenFee.setAlignment(1);
/*       */           
/* 13970 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 13972 */           documentoPDF.add((Element)tbl4);
/* 13973 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 13974 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 13975 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 13976 */           header53.setHorizontalAlignment(1);
/* 13977 */           header53.setColspan(1);
/* 13978 */           tbl15.setWidthPercentage(105.0F);
/* 13979 */           tbl15.addCell(header53);
/* 13980 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 13982 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 13985 */           PdfPTable tbl6 = new PdfPTable(1);
/* 13986 */           tbl6.setWidthPercentage(105.0F);
/* 13987 */           imagem1.setAlignment(1);
/* 13988 */           documentoPDF.add((Element)imagem1);
/* 13989 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 13991 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 13992 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 13993 */           header33.setHorizontalAlignment(1);
/* 13994 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 13995 */           header33.setColspan(1);
/*       */           
/* 13997 */           tbl23.setWidthPercentage(105.0F);
/* 13998 */           tbl23.addCell(header33);
/*       */           
/* 14000 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 14002 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14003 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 14004 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 14005 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 14006 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 14007 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14008 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14009 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14010 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14012 */           header20.setColspan(1);
/* 14013 */           header21.setColspan(1);
/* 14014 */           header22.setColspan(1);
/* 14015 */           header23.setColspan(1);
/*       */           
/* 14017 */           tbl7.setWidthPercentage(105.0F);
/* 14018 */           tbl7.addCell(header20);
/* 14019 */           tbl7.addCell(header21);
/* 14020 */           tbl7.addCell(header22);
/* 14021 */           tbl7.addCell(header23);
/*       */           
/* 14023 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 14025 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14026 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 14027 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 14029 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14030 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14032 */           header24.setColspan(1);
/* 14033 */           header25.setColspan(1);
/*       */           
/* 14035 */           tbl8.setWidthPercentage(105.0F);
/* 14036 */           tbl8.addCell(header24);
/* 14037 */           tbl8.addCell(header25);
/* 14038 */           documentoPDF.add((Element)tbl8);
/* 14039 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 14040 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 14041 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14042 */           header533.setHorizontalAlignment(1);
/* 14043 */           header533.setColspan(1);
/*       */           
/* 14045 */           tbl111.setWidthPercentage(105.0F);
/* 14046 */           tbl111.addCell(header533);
/*       */           
/* 14048 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 14050 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 14051 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 14052 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 14054 */           header28.setHorizontalAlignment(1);
/* 14055 */           header29.setHorizontalAlignment(1);
/* 14056 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14057 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14059 */           header28.setColspan(1);
/* 14060 */           header29.setColspan(1);
/*       */           
/* 14062 */           tbl9.setWidthPercentage(105.0F);
/* 14063 */           tbl9.addCell(header28);
/* 14064 */           tbl9.addCell(header29);
/* 14065 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 14067 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 14070 */           PdfPTable tbl66 = new PdfPTable(1);
/* 14071 */           tbl66.setWidthPercentage(105.0F);
/* 14072 */           imagem1.setAlignment(1);
/* 14073 */           documentoPDF.add((Element)imagem1);
/* 14074 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 14076 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 14077 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 14078 */           header333.setHorizontalAlignment(1);
/* 14079 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14080 */           header333.setColspan(1);
/*       */           
/* 14082 */           tbl233.setWidthPercentage(105.0F);
/* 14083 */           tbl233.addCell(header333);
/*       */           
/* 14085 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 14087 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14088 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 14089 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 14090 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 14091 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 14092 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14093 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14094 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14095 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14097 */           header200.setColspan(1);
/* 14098 */           header211.setColspan(1);
/* 14099 */           header222.setColspan(1);
/* 14100 */           header233.setColspan(1);
/*       */           
/* 14102 */           tbl77.setWidthPercentage(105.0F);
/* 14103 */           tbl77.addCell(header200);
/* 14104 */           tbl77.addCell(header211);
/* 14105 */           tbl77.addCell(header222);
/* 14106 */           tbl77.addCell(header233);
/*       */           
/* 14108 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 14110 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14111 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 14112 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 14114 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14115 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14117 */           header244.setColspan(1);
/* 14118 */           header255.setColspan(1);
/*       */           
/* 14120 */           tbl88.setWidthPercentage(105.0F);
/* 14121 */           tbl88.addCell(header244);
/* 14122 */           tbl88.addCell(header255);
/* 14123 */           documentoPDF.add((Element)tbl88);
/* 14124 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 14125 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 14126 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14127 */           header5333.setHorizontalAlignment(1);
/* 14128 */           header5333.setColspan(1);
/*       */           
/* 14130 */           tbl1110.setWidthPercentage(105.0F);
/* 14131 */           tbl1110.addCell(header533);
/*       */           
/* 14133 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 14135 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 14136 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 14137 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 14139 */           header288.setHorizontalAlignment(1);
/* 14140 */           header299.setHorizontalAlignment(1);
/* 14141 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14142 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14144 */           header288.setColspan(1);
/* 14145 */           header299.setColspan(1);
/*       */           
/* 14147 */           tbl99.setWidthPercentage(105.0F);
/* 14148 */           tbl99.addCell(header288);
/* 14149 */           tbl99.addCell(header299);
/* 14150 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 14152 */           documentoPDF.close();
/*       */           
/* 14154 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_CONVIDADOFDS_GREENFEE_9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 14158 */           if (resultado == 0) {
/* 14159 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 14162 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 14165 */       } catch (SQLException e) {
/*       */         
/* 14167 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void GreenFeeConvidado18BFds() throws SQLException, IOException, DocumentException {
/* 14176 */     String caminhoImagens = this.lblCamImg.getText();
/* 14177 */     String valorGreenFeeConvidado18BVFds = this.lblGf18bfdsConvidado.getText();
/*       */     
/* 14179 */     ImageIcon icon = new ImageIcon(caminhoImagens + "greenFeeConvidadoJoptinPane18BFds.jpg");
/*       */     
/* 14181 */     JTextField Valor = new JTextField(valorGreenFeeConvidado18BVFds);
/* 14182 */     JTextField Convidado = new JTextField("");
/*       */     
/* 14184 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 14186 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 14192 */     JComboBox<String> doc = new JComboBox<>(documento);
/* 14193 */     doc.setSelectedIndex(0);
/* 14194 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/* 14196 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/* 14198 */     String Ndoc = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/* 14200 */     Object[] vlrEvisitante = { "\n(SÁBADO/DOMINGO/FERIADO)\n", "CONFIRME O VALOR R$ ", Valor, "CONVIDADO ", Convidado, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 14204 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GREEN FEE 18 BURACOS", 2);
/*       */     
/* 14206 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 14212 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 14213 */     pg.setSelectedIndex(0);
/* 14214 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 14217 */     String formaDePagamento = selpg.toString();
/* 14218 */     String GreenFee = "GREEN FEE 18 BURACOS (SÁBADO/DOMINGO/FERIADO)";
/*       */     
/* 14220 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 14222 */     Random N2 = new Random();
/* 14223 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 14225 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 14227 */     if (Convidado.getText().isEmpty()) {
/* 14228 */       JOptionPane.showMessageDialog(null, "Informe o nome do convidado", "Erro no lançamento", 0);
/* 14229 */       GreenFeeConvidado18BFds();
/* 14230 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 14233 */     if (Ndoc.isEmpty()) {
/* 14234 */       JOptionPane.showMessageDialog(null, "Informe o número do" + tipoDeDocumento, "Erro no lançamento", 0);
/* 14235 */       GreenFeeConvidado18BFds();
/* 14236 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/* 14238 */     if (option == 0) {
/*       */       
/* 14240 */       String sql = "INSERT INTO green_fee_visitante_convidado(GREEN_FEE,VALOR,FORMA_DE_PAGAMENTO,CONVIDADO,DOCUMENTO,N_DOC,DATA,HORA,OBSERVACOES,NR) VALUES (?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 14243 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 14245 */         this.pst.setString(1, GreenFee);
/* 14246 */         this.pst.setString(2, Valor.getText());
/* 14247 */         this.pst.setString(3, formaDePagamento);
/* 14248 */         this.pst.setString(4, Convidado.getText());
/* 14249 */         this.pst.setString(5, tipoDeDocumento);
/* 14250 */         this.pst.setString(6, Ndoc);
/* 14251 */         this.pst.setString(7, this.jLabel21.getText());
/* 14252 */         this.pst.setString(8, this.jLabel22.getText());
/* 14253 */         this.pst.setString(9, Observacao.getText());
/* 14254 */         this.pst.setString(10, "" + Nrecibo);
/*       */         
/* 14256 */         int resultado = this.pst.executeUpdate();
/* 14257 */         if (resultado == 1) {
/*       */           
/* 14259 */           String dt = this.jLabel21.getText();
/* 14260 */           String hr = this.jLabel22.getText();
/* 14261 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 14262 */           JOptionPane.showMessageDialog(null, icon, "GREEN FEE 18 BURACOS " + DTHR, -1);
/*       */ 
/*       */           
/* 14265 */           Document documentoPDF = new Document();
/*       */           
/* 14267 */           Date dia = new Date();
/* 14268 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 14269 */           String dataDia = formatar1.format(dia);
/*       */           
/* 14271 */           Date mes = new Date();
/* 14272 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 14273 */           String dataMes = formatar2.format(mes);
/*       */           
/* 14275 */           Date ano = new Date();
/* 14276 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 14277 */           String dataAno = formatar3.format(ano);
/*       */           
/* 14279 */           Date hora = new Date();
/* 14280 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 14281 */           String horarioLoc = formata.format(hora);
/*       */           
/* 14283 */           String dT = this.jLabel21.getText();
/* 14284 */           String valor = Valor.getText();
/* 14285 */           String caminhoRecibo = this.lblGreenFee.getText();
/* 14286 */           String visitante = Convidado.getText();
/* 14287 */           String observacoes = Observacao.getText();
/* 14288 */           String Pontilhado = ".............................................................................";
/*       */           
/* 14290 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_CONVIDADOFDS_GREENFEE_18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */           
/* 14293 */           documentoPDF.open();
/*       */           
/* 14295 */           Font myfont = new Font();
/* 14296 */           myfont.setStyle(0);
/* 14297 */           myfont.setSize(9.0F);
/*       */           
/* 14299 */           Font myfont1 = new Font();
/* 14300 */           myfont1.setStyle(1);
/* 14301 */           myfont1.setSize(11.0F);
/*       */           
/* 14303 */           Font myfont2 = new Font();
/* 14304 */           myfont2.setStyle(0);
/* 14305 */           myfont2.setSize(9.0F);
/*       */           
/* 14307 */           Font myfont3 = new Font();
/* 14308 */           myfont3.setStyle(1);
/* 14309 */           myfont3.setColor(204, 89, 51);
/* 14310 */           myfont3.setSize(9.0F);
/*       */           
/* 14312 */           Font myfont4 = new Font();
/* 14313 */           myfont4.setStyle(1);
/* 14314 */           myfont4.setSize(14.0F);
/*       */           
/* 14316 */           Font myfont5 = new Font();
/* 14317 */           myfont5.setStyle(0);
/* 14318 */           myfont5.setSize(11.0F);
/*       */           
/* 14320 */           Font myfont6 = new Font();
/* 14321 */           myfont6.setStyle(1);
/* 14322 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 14325 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 14329 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboGreenFeeVisitanteSabDomFer18B.png");
/* 14330 */           Image regraGreenFee = Image.getInstance(caminhoImagens + "green-fee-regraConvite.png");
/* 14331 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 14335 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 14336 */           regraGreenFee.scaleToFit(550.0F, 125.0F);
/* 14337 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 14339 */           documentoPDF.newPage();
/*       */           
/* 14341 */           PdfPTable tbl = new PdfPTable(1);
/* 14342 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 14344 */           imagem1.setAlignment(1);
/*       */           
/* 14346 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 14348 */           documentoPDF.add((Element)tbl);
/*       */           
/* 14350 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14351 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante, myfont));
/* 14352 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 14353 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 14354 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 14355 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14356 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14357 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14358 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14360 */           header0.setColspan(1);
/* 14361 */           header1.setColspan(1);
/* 14362 */           header2.setColspan(1);
/* 14363 */           header3.setColspan(1);
/*       */           
/* 14365 */           tbl1.setWidthPercentage(105.0F);
/* 14366 */           tbl1.addCell(header0);
/* 14367 */           tbl1.addCell(header1);
/* 14368 */           tbl1.addCell(header2);
/* 14369 */           tbl1.addCell(header3);
/*       */           
/* 14371 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 14373 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 14374 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("1º VIA - Convidado\n" + observacoes + "\n", myfont));
/* 14375 */           header30.setHorizontalAlignment(1);
/* 14376 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14377 */           header30.setColspan(1);
/*       */           
/* 14379 */           tbl20.setWidthPercentage(105.0F);
/* 14380 */           tbl20.addCell(header30);
/*       */           
/* 14382 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 14384 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 14385 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("Nº Recibo :" + Nrecibo));
/*       */           
/* 14387 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14388 */           header7.setHorizontalAlignment(1);
/*       */           
/* 14390 */           header7.setColspan(1);
/*       */           
/* 14392 */           tbl3.setWidthPercentage(105.0F);
/* 14393 */           tbl3.addCell(header7);
/*       */           
/* 14395 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 14397 */           PdfPTable tbl4 = new PdfPTable(1);
/* 14398 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 14400 */           regraGreenFee.setAlignment(1);
/*       */           
/* 14402 */           documentoPDF.add((Element)regraGreenFee);
/*       */           
/* 14404 */           documentoPDF.add((Element)tbl4);
/* 14405 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 14406 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 14407 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14408 */           header53.setHorizontalAlignment(1);
/* 14409 */           header53.setColspan(1);
/* 14410 */           tbl15.setWidthPercentage(105.0F);
/* 14411 */           tbl15.addCell(header53);
/* 14412 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 14414 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 14417 */           PdfPTable tbl6 = new PdfPTable(1);
/* 14418 */           tbl6.setWidthPercentage(105.0F);
/* 14419 */           imagem1.setAlignment(1);
/* 14420 */           documentoPDF.add((Element)imagem1);
/* 14421 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 14423 */           PdfPTable tbl23 = new PdfPTable(new float[] { 100.0F });
/* 14424 */           PdfPCell header33 = new PdfPCell((Phrase)new Paragraph("2º VIA - Financeiro", myfont));
/* 14425 */           header33.setHorizontalAlignment(1);
/* 14426 */           header33.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14427 */           header33.setColspan(1);
/*       */           
/* 14429 */           tbl23.setWidthPercentage(105.0F);
/* 14430 */           tbl23.addCell(header33);
/*       */           
/* 14432 */           documentoPDF.add((Element)tbl23);
/*       */           
/* 14434 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14435 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 14436 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 14437 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 14438 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 14439 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14440 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14441 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14442 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14444 */           header20.setColspan(1);
/* 14445 */           header21.setColspan(1);
/* 14446 */           header22.setColspan(1);
/* 14447 */           header23.setColspan(1);
/*       */           
/* 14449 */           tbl7.setWidthPercentage(105.0F);
/* 14450 */           tbl7.addCell(header20);
/* 14451 */           tbl7.addCell(header21);
/* 14452 */           tbl7.addCell(header22);
/* 14453 */           tbl7.addCell(header23);
/*       */           
/* 14455 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 14457 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14458 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 14459 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 14461 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14462 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14464 */           header24.setColspan(1);
/* 14465 */           header25.setColspan(1);
/*       */           
/* 14467 */           tbl8.setWidthPercentage(105.0F);
/* 14468 */           tbl8.addCell(header24);
/* 14469 */           tbl8.addCell(header25);
/* 14470 */           documentoPDF.add((Element)tbl8);
/* 14471 */           PdfPTable tbl111 = new PdfPTable(new float[] { 100.0F });
/* 14472 */           PdfPCell header533 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 14473 */           header533.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14474 */           header533.setHorizontalAlignment(1);
/* 14475 */           header533.setColspan(1);
/*       */           
/* 14477 */           tbl111.setWidthPercentage(105.0F);
/* 14478 */           tbl111.addCell(header533);
/*       */           
/* 14480 */           documentoPDF.add((Element)tbl111);
/*       */           
/* 14482 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 14483 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 14484 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 14486 */           header28.setHorizontalAlignment(1);
/* 14487 */           header29.setHorizontalAlignment(1);
/* 14488 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14489 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14491 */           header28.setColspan(1);
/* 14492 */           header29.setColspan(1);
/*       */           
/* 14494 */           tbl9.setWidthPercentage(105.0F);
/* 14495 */           tbl9.addCell(header28);
/* 14496 */           tbl9.addCell(header29);
/* 14497 */           documentoPDF.add((Element)tbl9);
/*       */           
/* 14499 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 14502 */           PdfPTable tbl66 = new PdfPTable(1);
/* 14503 */           tbl66.setWidthPercentage(105.0F);
/* 14504 */           imagem1.setAlignment(1);
/* 14505 */           documentoPDF.add((Element)imagem1);
/* 14506 */           documentoPDF.add((Element)tbl66);
/*       */           
/* 14508 */           PdfPTable tbl233 = new PdfPTable(new float[] { 100.0F });
/* 14509 */           PdfPCell header333 = new PdfPCell((Phrase)new Paragraph("3º VIA - Starter House", myfont));
/* 14510 */           header333.setHorizontalAlignment(1);
/* 14511 */           header333.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14512 */           header333.setColspan(1);
/*       */           
/* 14514 */           tbl233.setWidthPercentage(105.0F);
/* 14515 */           tbl233.addCell(header333);
/*       */           
/* 14517 */           documentoPDF.add((Element)tbl233);
/*       */           
/* 14519 */           PdfPTable tbl77 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14520 */           PdfPCell header200 = new PdfPCell((Phrase)new Paragraph("   Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc, myfont));
/* 14521 */           PdfPCell header211 = new PdfPCell((Phrase)new Paragraph("   Valor :  R$" + valor, myfont));
/* 14522 */           PdfPCell header222 = new PdfPCell((Phrase)new Paragraph("   Green fee :  " + GreenFee, myfont));
/* 14523 */           PdfPCell header233 = new PdfPCell((Phrase)new Paragraph("   Horário   : " + horarioLoc + "  - " + dT, myfont));
/* 14524 */           header200.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14525 */           header211.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14526 */           header222.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14527 */           header233.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14529 */           header200.setColspan(1);
/* 14530 */           header211.setColspan(1);
/* 14531 */           header222.setColspan(1);
/* 14532 */           header233.setColspan(1);
/*       */           
/* 14534 */           tbl77.setWidthPercentage(105.0F);
/* 14535 */           tbl77.addCell(header200);
/* 14536 */           tbl77.addCell(header211);
/* 14537 */           tbl77.addCell(header222);
/* 14538 */           tbl77.addCell(header233);
/*       */           
/* 14540 */           documentoPDF.add((Element)tbl77);
/*       */           
/* 14542 */           PdfPTable tbl88 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14543 */           PdfPCell header244 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 14544 */           PdfPCell header255 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 14546 */           header244.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14547 */           header255.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14549 */           header244.setColspan(1);
/* 14550 */           header255.setColspan(1);
/*       */           
/* 14552 */           tbl88.setWidthPercentage(105.0F);
/* 14553 */           tbl88.addCell(header244);
/* 14554 */           tbl88.addCell(header255);
/* 14555 */           documentoPDF.add((Element)tbl88);
/* 14556 */           PdfPTable tbl1110 = new PdfPTable(new float[] { 100.0F });
/* 14557 */           PdfPCell header5333 = new PdfPCell((Phrase)new Paragraph("Convidado : " + visitante + " - " + tipoDeDocumento + " : " + Ndoc + "  Nº Recibo : " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 14558 */           header5333.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14559 */           header5333.setHorizontalAlignment(1);
/* 14560 */           header5333.setColspan(1);
/*       */           
/* 14562 */           tbl1110.setWidthPercentage(105.0F);
/* 14563 */           tbl1110.addCell(header533);
/*       */           
/* 14565 */           documentoPDF.add((Element)tbl1110);
/*       */           
/* 14567 */           PdfPTable tbl99 = new PdfPTable(new float[] { 100.0F });
/* 14568 */           PdfPCell header288 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 14569 */           PdfPCell header299 = new PdfPCell((Phrase)new Paragraph("\n" + observacoes + "\n", myfont));
/*       */           
/* 14571 */           header288.setHorizontalAlignment(1);
/* 14572 */           header299.setHorizontalAlignment(1);
/* 14573 */           header288.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14574 */           header299.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 14576 */           header288.setColspan(1);
/* 14577 */           header299.setColspan(1);
/*       */           
/* 14579 */           tbl99.setWidthPercentage(105.0F);
/* 14580 */           tbl99.addCell(header288);
/* 14581 */           tbl99.addCell(header299);
/* 14582 */           documentoPDF.add((Element)tbl99);
/*       */           
/* 14584 */           documentoPDF.close();
/*       */           
/* 14586 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_CONVIDADOFDS_GREENFEE_18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */           
/* 14590 */           if (resultado == 0) {
/* 14591 */             JOptionPane.showMessageDialog(null, "NÃO REGISTRADO - VERIFIQUE OS DADOS INSERIDOS");
/*       */           }
/*       */         } else {
/* 14594 */           JOptionPane.showMessageDialog(null, " VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 14597 */       } catch (SQLException e) {
/*       */         
/* 14599 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void validacao1() throws SQLException, DocumentException, IOException {
/* 14609 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº DE DOCUMENTO\n", "IDENTIFICAÇÃO", 3);
/* 14610 */     String sql = "SELECT COUNT(N_DOC) AS total_convites FROM green_fee_visitante_convidado WHERE N_DOC=?";
/*       */     
/* 14612 */     this.pst = this.conexao.prepareStatement(sql);
/* 14613 */     this.pst.setString(1, Cpf);
/* 14614 */     this.rs = this.pst.executeQuery();
/*       */     
/* 14616 */     if (this.rs.next()) {
/* 14617 */       String total = this.rs.getString("total_convites");
/*       */       
/* 14619 */       this.jLabel24.setText(total);
/* 14620 */       verificação1();
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void verificação1() throws SQLException, DocumentException, IOException {
/* 14628 */     String total = this.jLabel24.getText();
/*       */     
/* 14630 */     String totalConvites = "EXISTEM " + total + " CONVITES UTILIZADOS NO Nº DE DOCUMENTO INFORMADO";
/* 14631 */     String[] options = { "Sim", "Não", "Controle de convite" };
/* 14632 */     int selection = JOptionPane.showOptionDialog(null, "DESEJA SEGUIR?\n" + totalConvites, "VERIFICAÇÃO/VALIDAÇÃO", 0, 2, null, (Object[])options, options[0]);
/*       */     
/* 14634 */     if (selection == 0) {
/* 14635 */       GreenFeeConvidado9Bs();
/*       */     }
/*       */     
/* 14638 */     if (selection == 1);
/*       */ 
/*       */ 
/*       */     
/* 14642 */     if (selection == 2) {
/*       */       TelaConsultaConviteGreenFee tela;
/* 14644 */       this.form.abrirFormulario(tela = new TelaConsultaConviteGreenFee(), this.JdpPrincipal);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void validacao2() throws SQLException, IOException, DocumentException {
/* 14652 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº DE DOCUMENTO\n", "IDENTIFICAÇÃO", 3);
/* 14653 */     String sql = "SELECT COUNT(N_DOC) AS total_convites FROM green_fee_visitante_convidado WHERE N_DOC=?";
/*       */     
/* 14655 */     this.pst = this.conexao.prepareStatement(sql);
/* 14656 */     this.pst.setString(1, Cpf);
/* 14657 */     this.rs = this.pst.executeQuery();
/* 14658 */     if (this.rs.next()) {
/* 14659 */       String total = this.rs.getString("total_convites");
/*       */       
/* 14661 */       this.jLabel24.setText(total);
/* 14662 */       verificação2();
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void verificação2() throws SQLException, IOException, DocumentException {
/* 14670 */     String total = this.jLabel24.getText();
/*       */     
/* 14672 */     String totalConvites = "EXISTEM " + total + " CONVITES UTILIZADOS NO Nº DE DOCUMENTO INFORMADO";
/* 14673 */     String[] options = { "Sim", "Não", "Controle de convite" };
/* 14674 */     int selection = JOptionPane.showOptionDialog(null, "DESEJA SEGUIR?\n" + totalConvites, "VERIFICAÇÃO/VALIDAÇÃO", 0, 2, null, (Object[])options, options[0]);
/*       */     
/* 14676 */     if (selection == 0) {
/* 14677 */       GreenFeeConvidado18Bs();
/*       */     }
/*       */     
/* 14680 */     if (selection == 1);
/*       */ 
/*       */ 
/*       */     
/* 14684 */     if (selection == 2) {
/*       */       TelaConsultaConviteGreenFee tela;
/* 14686 */       this.form.abrirFormulario(tela = new TelaConsultaConviteGreenFee(), this.JdpPrincipal);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void validacao3() throws SQLException, IOException, DocumentException {
/* 14694 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº DE DOCUMENTO\n", "IDENTIFICAÇÃO", 3);
/* 14695 */     String sql = "SELECT COUNT(N_DOC) AS total_convites FROM green_fee_visitante_convidado WHERE N_DOC=?";
/*       */     
/* 14697 */     this.pst = this.conexao.prepareStatement(sql);
/* 14698 */     this.pst.setString(1, Cpf);
/* 14699 */     this.rs = this.pst.executeQuery();
/* 14700 */     if (this.rs.next()) {
/* 14701 */       String total = this.rs.getString("total_convites");
/*       */       
/* 14703 */       this.jLabel24.setText(total);
/* 14704 */       verificação3();
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void verificação3() throws SQLException, IOException, DocumentException {
/* 14712 */     String total = this.jLabel24.getText();
/*       */     
/* 14714 */     String totalConvites = "EXISTEM " + total + " CONVITES UTILIZADOS NO Nº DE DOCUMENTO INFORMADO";
/* 14715 */     String[] options = { "Sim", "Não", "Controle de convite" };
/* 14716 */     int selection = JOptionPane.showOptionDialog(null, "DESEJA SEGUIR?\n" + totalConvites, "VERIFICAÇÃO/VALIDAÇÃO", 0, 2, null, (Object[])options, options[0]);
/*       */     
/* 14718 */     if (selection == 0) {
/* 14719 */       GreenFeeConvidado9BFds();
/*       */     }
/*       */     
/* 14722 */     if (selection == 1);
/*       */ 
/*       */ 
/*       */     
/* 14726 */     if (selection == 2) {
/*       */       TelaConsultaConviteGreenFee tela;
/* 14728 */       this.form.abrirFormulario(tela = new TelaConsultaConviteGreenFee(), this.JdpPrincipal);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void validacao4() throws SQLException, IOException, DocumentException {
/* 14735 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº DE DOCUMENTO\n", "IDENTIFICAÇÃO", 3);
/* 14736 */     String sql = "SELECT COUNT(N_DOC) AS total_convites FROM green_fee_visitante_convidado WHERE N_DOC=?";
/*       */     
/* 14738 */     this.pst = this.conexao.prepareStatement(sql);
/* 14739 */     this.pst.setString(1, Cpf);
/* 14740 */     this.rs = this.pst.executeQuery();
/* 14741 */     if (this.rs.next()) {
/* 14742 */       String total = this.rs.getString("total_convites");
/*       */       
/* 14744 */       this.jLabel24.setText(total);
/* 14745 */       verificação4();
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void verificação4() throws SQLException, IOException, DocumentException {
/* 14753 */     String total = this.jLabel24.getText();
/*       */     
/* 14755 */     String totalConvites = "EXISTEM " + total + " CONVITES UTILIZADOS NO Nº DE DOCUMENTO INFORMADO";
/* 14756 */     String[] options = { "Sim", "Não", "Controle de convite" };
/* 14757 */     int selection = JOptionPane.showOptionDialog(null, "DESEJA SEGUIR?\n" + totalConvites, "VERIFICAÇÃO/VALIDAÇÃO", 0, 2, null, (Object[])options, options[0]);
/*       */     
/* 14759 */     if (selection == 0) {
/* 14760 */       GreenFeeConvidado18BFds();
/*       */     }
/*       */     
/* 14763 */     if (selection == 1);
/*       */ 
/*       */ 
/*       */     
/* 14767 */     if (selection == 2) {
/*       */       TelaConsultaConviteGreenFee tela;
/* 14769 */       this.form.abrirFormulario(tela = new TelaConsultaConviteGreenFee(), this.JdpPrincipal);
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void testeImpressao() throws DocumentException, IOException {
/* 14776 */     Document documentoPDF = new Document();
/* 14777 */     String NNf = "TESTE";
/*       */     
/* 14779 */     Date dia = new Date();
/* 14780 */     SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 14781 */     String dataDia = formatar1.format(dia);
/*       */     
/* 14783 */     Date mes = new Date();
/* 14784 */     SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 14785 */     String dataMes = formatar2.format(mes);
/*       */     
/* 14787 */     Date ano = new Date();
/* 14788 */     SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 14789 */     String dataAno = formatar3.format(ano);
/*       */     
/* 14791 */     Date hora = new Date();
/* 14792 */     SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 14793 */     String horarioLoc = formata.format(hora);
/*       */ 
/*       */     
/* 14796 */     String caminhoImagens = this.lblCamImg.getText();
/* 14797 */     String caminhoRecibo = this.lblGolfCarts.getText();
/* 14798 */     String SoliciTante = "Solicitante";
/* 14799 */     String CordenadorCompras = "Coordenador Adiministrativo/Compras";
/*       */     
/* 14801 */     String Pontilhado = ".............................................................................";
/*       */     
/* 14803 */     PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_CART2L9B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 14808 */     documentoPDF.open();
/*       */     
/* 14810 */     Font myfont = new Font();
/* 14811 */     myfont.setStyle(0);
/* 14812 */     myfont.setSize(9.0F);
/*       */     
/* 14814 */     Font myfont1 = new Font();
/* 14815 */     myfont1.setStyle(1);
/* 14816 */     myfont1.setSize(11.0F);
/*       */     
/* 14818 */     Font myfont2 = new Font();
/* 14819 */     myfont2.setStyle(0);
/* 14820 */     myfont2.setSize(9.0F);
/*       */     
/* 14822 */     Font myfont3 = new Font();
/* 14823 */     myfont3.setStyle(1);
/* 14824 */     myfont3.setColor(204, 89, 51);
/* 14825 */     myfont3.setSize(9.0F);
/*       */     
/* 14827 */     Font myfont4 = new Font();
/* 14828 */     myfont4.setStyle(1);
/* 14829 */     myfont4.setSize(14.0F);
/*       */     
/* 14831 */     Font myfont5 = new Font();
/* 14832 */     myfont5.setStyle(0);
/* 14833 */     myfont5.setSize(11.0F);
/*       */     
/* 14835 */     Font myfont6 = new Font();
/* 14836 */     myfont6.setStyle(1);
/* 14837 */     myfont6.setSize(12.0F);
/*       */ 
/*       */     
/* 14840 */     documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */     
/* 14844 */     Image imagem1 = Image.getInstance(caminhoImagens + "reciboCart2L9B.png");
/* 14845 */     Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "desenhoTecnicoGolfCart2L.png");
/* 14846 */     Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */     
/* 14850 */     imagem1.scaleToFit(550.0F, 125.0F);
/* 14851 */     desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/* 14852 */     LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */     
/* 14854 */     documentoPDF.newPage();
/*       */     
/* 14856 */     PdfPTable tbl = new PdfPTable(1);
/* 14857 */     tbl.setWidthPercentage(100.0F);
/*       */     
/* 14859 */     imagem1.setAlignment(1);
/*       */     
/* 14861 */     documentoPDF.add((Element)imagem1);
/*       */     
/* 14863 */     documentoPDF.add((Element)tbl);
/*       */     
/* 14865 */     PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14866 */     PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Locador : ", myfont));
/* 14867 */     PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : ", myfont));
/* 14868 */     PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : ", myfont));
/* 14869 */     PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário da locação " + horarioLoc, myfont));
/* 14870 */     header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14871 */     header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14872 */     header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14873 */     header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */     
/* 14875 */     header0.setColspan(1);
/* 14876 */     header1.setColspan(1);
/* 14877 */     header2.setColspan(1);
/* 14878 */     header3.setColspan(1);
/*       */     
/* 14880 */     tbl1.setWidthPercentage(105.0F);
/* 14881 */     tbl1.addCell(header0);
/* 14882 */     tbl1.addCell(header1);
/* 14883 */     tbl1.addCell(header2);
/* 14884 */     tbl1.addCell(header3);
/*       */     
/* 14886 */     documentoPDF.add((Element)tbl1);
/*       */     
/* 14888 */     PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 14889 */     PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : ", myfont));
/* 14890 */     PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : ", myfont));
/*       */     
/* 14892 */     header16.setBackgroundColor(new BaseColor(232, 232, 232));
/* 14893 */     header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */     
/* 14895 */     header16.setColspan(1);
/* 14896 */     header17.setColspan(1);
/*       */     
/* 14898 */     tbl2.setWidthPercentage(105.0F);
/* 14899 */     tbl2.addCell(header16);
/* 14900 */     tbl2.addCell(header17);
/*       */     
/* 14902 */     documentoPDF.add((Element)tbl2);
/*       */     
/* 14904 */     documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */     
/* 14907 */     PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 14908 */     PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE GOLF CART "));
/*       */     
/* 14910 */     header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14911 */     header7.setHorizontalAlignment(1);
/*       */     
/* 14913 */     header7.setColspan(1);
/*       */     
/* 14915 */     tbl3.setWidthPercentage(105.0F);
/* 14916 */     tbl3.addCell(header7);
/*       */     
/* 14918 */     documentoPDF.add((Element)tbl3);
/*       */     
/* 14920 */     PdfPTable tbl4 = new PdfPTable(1);
/* 14921 */     tbl.setWidthPercentage(100.0F);
/*       */     
/* 14923 */     desenhoTecnicoCart2L.setAlignment(1);
/*       */     
/* 14925 */     documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */     
/* 14927 */     documentoPDF.add((Element)tbl4);
/*       */     
/* 14929 */     PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/* 14930 */     PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do Golf Cart\n", myfont1));
/* 14931 */     header46.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14932 */     header46.setBorderColor(new BaseColor(255, 255, 255));
/* 14933 */     header46.setHorizontalAlignment(1);
/* 14934 */     header46.setColspan(1);
/* 14935 */     tbl10.setWidthPercentage(105.0F);
/* 14936 */     tbl10.addCell(header46);
/* 14937 */     documentoPDF.add((Element)tbl10);
/*       */     
/* 14939 */     PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/* 14940 */     PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos Golf Carts nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/* 14941 */     header47.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14942 */     header47.setBorderColor(new BaseColor(255, 255, 255));
/* 14943 */     header47.setColspan(1);
/* 14944 */     tbl11.setWidthPercentage(105.0F);
/* 14945 */     tbl11.addCell(header47);
/* 14946 */     documentoPDF.add((Element)tbl11);
/*       */     
/* 14948 */     PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/* 14949 */     PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O Golf Cart deverá ser devolvido nos estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/* 14950 */     header48.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14951 */     header48.setBorderColor(new BaseColor(255, 255, 255));
/* 14952 */     header48.setColspan(1);
/* 14953 */     tbl12.setWidthPercentage(105.0F);
/* 14954 */     tbl12.addCell(header48);
/* 14955 */     documentoPDF.add((Element)tbl12);
/*       */     
/* 14957 */     PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/* 14958 */     PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do Golf Cart, inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do veículo.", myfont));
/* 14959 */     header49.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14960 */     header49.setBorderColor(new BaseColor(255, 255, 255));
/* 14961 */     header49.setColspan(1);
/* 14962 */     tbl13.setWidthPercentage(105.0F);
/* 14963 */     tbl13.addCell(header49);
/* 14964 */     documentoPDF.add((Element)tbl13);
/*       */     
/* 14966 */     documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */     
/* 14969 */     PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/* 14970 */     PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do Golf Cart.", myfont));
/* 14971 */     PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/* 14972 */     PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */     
/* 14974 */     header50.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14975 */     header51.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14976 */     header52.setBackgroundColor(new BaseColor(255, 255, 255));
/* 14977 */     header50.setBorderColor(new BaseColor(255, 255, 255));
/* 14978 */     header51.setBorderColor(new BaseColor(255, 255, 255));
/* 14979 */     header52.setBorderColor(new BaseColor(255, 255, 255));
/* 14980 */     header50.setHorizontalAlignment(1);
/* 14981 */     header51.setHorizontalAlignment(1);
/* 14982 */     header52.setHorizontalAlignment(1);
/* 14983 */     header50.setColspan(1);
/* 14984 */     header51.setColspan(1);
/* 14985 */     header52.setColspan(1);
/* 14986 */     tbl14.setWidthPercentage(105.0F);
/* 14987 */     tbl14.addCell(header50);
/* 14988 */     tbl14.addCell(header51);
/* 14989 */     tbl14.addCell(header52);
/* 14990 */     documentoPDF.add((Element)tbl14);
/*       */     
/* 14992 */     documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */     
/* 14995 */     PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 14996 */     PdfPCell header53 = new PdfPCell((Phrase)new Paragraph(" Nº RECIBO XXX DOCUMENTO Nº XXX ", myfont3));
/* 14997 */     header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 14998 */     header53.setHorizontalAlignment(1);
/* 14999 */     header53.setColspan(1);
/*       */     
/* 15001 */     tbl15.setWidthPercentage(105.0F);
/* 15002 */     tbl15.addCell(header53);
/*       */     
/* 15004 */     documentoPDF.add((Element)tbl15);
/*       */     
/* 15006 */     PdfPTable tbl6 = new PdfPTable(2);
/* 15007 */     tbl6.setWidthPercentage(105.0F);
/* 15008 */     imagem1.setAlignment(1);
/*       */     
/* 15010 */     documentoPDF.add((Element)imagem1);
/* 15011 */     documentoPDF.add((Element)tbl6);
/*       */     
/* 15013 */     documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */     
/* 15016 */     PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 15017 */     PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Locador : ", myfont));
/* 15018 */     PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : ", myfont));
/* 15019 */     PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : ", myfont));
/* 15020 */     PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário da locaçãoo " + horarioLoc, myfont));
/* 15021 */     header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 15022 */     header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 15023 */     header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 15024 */     header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */     
/* 15026 */     header20.setColspan(1);
/* 15027 */     header21.setColspan(1);
/* 15028 */     header22.setColspan(1);
/* 15029 */     header23.setColspan(1);
/*       */     
/* 15031 */     tbl7.setWidthPercentage(105.0F);
/* 15032 */     tbl7.addCell(header20);
/* 15033 */     tbl7.addCell(header21);
/* 15034 */     tbl7.addCell(header22);
/* 15035 */     tbl7.addCell(header23);
/*       */     
/* 15037 */     documentoPDF.add((Element)tbl7);
/*       */     
/* 15039 */     PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 15040 */     PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : ", myfont));
/* 15041 */     PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : ", myfont));
/*       */     
/* 15043 */     header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 15044 */     header25.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */     
/* 15046 */     header24.setColspan(1);
/* 15047 */     header25.setColspan(1);
/*       */     
/* 15049 */     tbl8.setWidthPercentage(105.0F);
/* 15050 */     tbl8.addCell(header24);
/* 15051 */     tbl8.addCell(header25);
/*       */     
/* 15053 */     documentoPDF.add((Element)tbl8);
/*       */     
/* 15055 */     documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */     
/* 15058 */     PdfPTable tbl9 = new PdfPTable(new float[] { 0.9F, 0.9F });
/*       */ 
/*       */ 
/*       */     
/* 15062 */     header48.setHorizontalAlignment(1);
/*       */     
/* 15064 */     header48.setBackgroundColor(new BaseColor(255, 255, 255));
/*       */     
/* 15066 */     header48.setBorderColor(new BaseColor(255, 255, 255));
/*       */ 
/*       */     
/* 15069 */     header48.setColspan(1);
/*       */ 
/*       */     
/* 15072 */     tbl9.setWidthPercentage(105.0F);
/* 15073 */     tbl9.addCell(header48);
/*       */ 
/*       */     
/* 15076 */     documentoPDF.add((Element)tbl9);
/*       */     
/* 15078 */     documentoPDF.close();
/*       */   }
/*       */ 
/*       */ 
/*       */   
/*       */   private void cartDoisLugares18B() throws SQLException, DocumentException, IOException {
/* 15084 */     String caminhoImagens = this.lblCamImg.getText();
/* 15085 */     String valorGF2L18B = this.lblGolfcart18b.getText();
/*       */     
/* 15087 */     ImageIcon icon = new ImageIcon(caminhoImagens + "cart2LugaresJoptinPane18B.jpg");
/*       */     
/* 15089 */     JTextField Valor = new JTextField(valorGF2L18B);
/* 15090 */     JTextField Visitante = new JTextField("Visitante");
/* 15091 */     JTextField Observacao = new JTextField("Descreva aqui as observações");
/*       */     
/* 15093 */     String[] documento = { "RG", "CPF", "PASSAPORTE", "OUTROS - EMBAIXADA", "OUTROS - ESTRANGEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 15099 */     JComboBox<String> doc = new JComboBox<>(documento);
/* 15100 */     doc.setSelectedIndex(0);
/* 15101 */     Object seldoc = JOptionPane.showInputDialog(null, "INFORME O TIPO DE DOCUMENTO APRESENTADO\n", "DOCUMENTO DE IDENTIFICAÇÃO", 3, null, (Object[])documento, "");
/*       */     
/* 15103 */     String tipoDeDocumento = seldoc.toString();
/*       */     
/* 15105 */     String Cpf = JOptionPane.showInputDialog(null, "INFORME O Nº\n" + tipoDeDocumento, "IDENTIFICAÇÃO", 3);
/*       */     
/* 15107 */     String NdocDoc = tipoDeDocumento + " : " + tipoDeDocumento;
/*       */     
/* 15109 */     Object[] vlrEvisitante = { "CONFIRME O VALOR R$ ", Valor, "NOME DO VISITANTE ", Visitante, NdocDoc, "OBSERVAÇÕES", Observacao };
/*       */ 
/*       */ 
/*       */     
/* 15113 */     int option = JOptionPane.showConfirmDialog(null, vlrEvisitante, "GOLF CART PARA 18 BURACOS", 2);
/*       */     
/* 15115 */     String[] optionsPag1 = { "CARTÃO DE CRÉDITO (MASTERCARD)", "CARTÃO DE CRÉDITO (VISA)", "CARTÃO DE CRÉDITO (OUTROS)", "CARTÃO DE DÉBITO ", "DINHEIRO", "OUTROS" };
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */     
/* 15121 */     JComboBox<String> pg = new JComboBox<>(optionsPag1);
/* 15122 */     pg.setSelectedIndex(0);
/* 15123 */     Object selpg = JOptionPane.showInputDialog(null, "INFORME A FORMA DE PAGAMENTO\n", "FORMA DE PAGAMENTO", 3, null, (Object[])optionsPag1, "");
/*       */ 
/*       */     
/* 15126 */     String formaDePagamento = selpg.toString();
/* 15127 */     String veiculo = "GOLF CART 02 LUGARES";
/* 15128 */     String percurso = "(DEZOITO) 18 BURACOS";
/* 15129 */     String observacao = Observacao.getText();
/*       */     
/* 15131 */     int N1 = 1 + (int)(Math.random() * 33.0D);
/*       */     
/* 15133 */     Random N2 = new Random();
/* 15134 */     int numero = 1 + N2.nextInt(10);
/*       */     
/* 15136 */     double Nrecibo = N2.nextExponential();
/*       */     
/* 15138 */     if (Visitante.getText().isEmpty()) {
/* 15139 */       JOptionPane.showMessageDialog(null, "Digite o nome do visitante", "Erro no lançamento", 0);
/* 15140 */       cartDoisLugares18B();
/* 15141 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 15144 */     if (Cpf.isEmpty()) {
/* 15145 */       JOptionPane.showMessageDialog(null, "Informe o Nº de documento", "Erro no lançamento", 0);
/* 15146 */       cartDoisLugares18B();
/* 15147 */       this.pst = this.conexao.prepareStatement(null);
/*       */     } 
/*       */     
/* 15150 */     if (option == 0) {
/*       */       
/* 15152 */       String sql = "INSERT INTO veiculos_eletricos (VEICULO,PERCURSO,VALOR,FORMA_DE_PAGAMENTO,VISITANTE,DOCUMENTO,N_DOC,N_RECIBO ,DATA,HORA,OBSERVACAO) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
/*       */       
/*       */       try {
/* 15155 */         this.pst = this.conexao.prepareStatement(sql);
/*       */         
/* 15157 */         this.pst.setString(1, veiculo);
/* 15158 */         this.pst.setString(2, percurso);
/* 15159 */         this.pst.setString(3, Valor.getText());
/* 15160 */         this.pst.setString(4, formaDePagamento);
/* 15161 */         this.pst.setString(5, Visitante.getText());
/* 15162 */         this.pst.setString(6, tipoDeDocumento);
/* 15163 */         this.pst.setString(7, Cpf);
/* 15164 */         this.pst.setString(8, "" + Nrecibo);
/* 15165 */         this.pst.setString(9, this.jLabel21.getText());
/* 15166 */         this.pst.setString(10, this.jLabel22.getText());
/* 15167 */         this.pst.setString(11, Observacao.getText());
/*       */         
/* 15169 */         int resultado = this.pst.executeUpdate();
/* 15170 */         if (resultado == 1)
/*       */         {
/* 15172 */           String dt = this.jLabel21.getText();
/* 15173 */           String hr = this.jLabel22.getText();
/* 15174 */           String DTHR = "Data : " + dt + " - Hora : " + hr;
/* 15175 */           JOptionPane.showMessageDialog(null, icon, "GOLF CART 2 LUGARES - (18 BURACOS) " + DTHR, -1);
/*       */ 
/*       */           
/* 15178 */           Document documentoPDF = new Document();
/*       */           
/* 15180 */           Date dia = new Date();
/* 15181 */           SimpleDateFormat formatar1 = new SimpleDateFormat("dd");
/* 15182 */           String dataDia = formatar1.format(dia);
/*       */           
/* 15184 */           Date mes = new Date();
/* 15185 */           SimpleDateFormat formatar2 = new SimpleDateFormat("MMMMMMMM");
/* 15186 */           String dataMes = formatar2.format(mes);
/*       */           
/* 15188 */           Date ano = new Date();
/* 15189 */           SimpleDateFormat formatar3 = new SimpleDateFormat("YYYY");
/* 15190 */           String dataAno = formatar3.format(ano);
/*       */           
/* 15192 */           Date hora = new Date();
/* 15193 */           SimpleDateFormat formata = new SimpleDateFormat("HH:mm");
/* 15194 */           String horarioLoc = formata.format(hora);
/*       */           
/* 15196 */           String dT = this.jLabel21.getText();
/* 15197 */           String valor = Valor.getText();
/* 15198 */           String caminhoRecibo = this.lblGolfCarts.getText();
/* 15199 */           String locador = Visitante.getText();
/* 15200 */           String Pontilhado = ".............................................................................";
/*       */           
/* 15202 */           PdfWriter.getInstance(documentoPDF, new FileOutputStream(caminhoRecibo + "RECIBO_CART2L18B_" + caminhoRecibo + ".pdf"));
/*       */ 
/*       */ 
/*       */ 
/*       */           
/* 15207 */           documentoPDF.open();
/*       */           
/* 15209 */           Font myfont = new Font();
/* 15210 */           myfont.setStyle(0);
/* 15211 */           myfont.setSize(9.0F);
/*       */           
/* 15213 */           Font myfont1 = new Font();
/* 15214 */           myfont1.setStyle(1);
/* 15215 */           myfont1.setSize(11.0F);
/*       */           
/* 15217 */           Font myfont2 = new Font();
/* 15218 */           myfont2.setStyle(0);
/* 15219 */           myfont2.setSize(9.0F);
/*       */           
/* 15221 */           Font myfont3 = new Font();
/* 15222 */           myfont3.setStyle(1);
/* 15223 */           myfont3.setColor(204, 89, 51);
/* 15224 */           myfont3.setSize(9.0F);
/*       */           
/* 15226 */           Font myfont4 = new Font();
/* 15227 */           myfont4.setStyle(1);
/* 15228 */           myfont4.setSize(14.0F);
/*       */           
/* 15230 */           Font myfont5 = new Font();
/* 15231 */           myfont5.setStyle(0);
/* 15232 */           myfont5.setSize(11.0F);
/*       */           
/* 15234 */           Font myfont6 = new Font();
/* 15235 */           myfont6.setStyle(1);
/* 15236 */           myfont6.setSize(12.0F);
/*       */ 
/*       */           
/* 15239 */           documentoPDF.setPageSize(PageSize.A4);
/*       */ 
/*       */ 
/*       */           
/* 15243 */           Image imagem1 = Image.getInstance(caminhoImagens + "reciboCart2L18B.png");
/* 15244 */           Image desenhoTecnicoCart2L = Image.getInstance(caminhoImagens + "desenhoTecnicoGolfCart2L.png");
/* 15245 */           Image LogoCGB = Image.getInstance(caminhoImagens + "logocgb.png");
/*       */ 
/*       */ 
/*       */           
/* 15249 */           imagem1.scaleToFit(550.0F, 125.0F);
/* 15250 */           desenhoTecnicoCart2L.scaleToFit(550.0F, 125.0F);
/* 15251 */           LogoCGB.scaleToFit(80.0F, 70.0F);
/*       */           
/* 15253 */           documentoPDF.newPage();
/*       */           
/* 15255 */           PdfPTable tbl = new PdfPTable(1);
/* 15256 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 15258 */           imagem1.setAlignment(1);
/*       */           
/* 15260 */           documentoPDF.add((Element)imagem1);
/*       */           
/* 15262 */           documentoPDF.add((Element)tbl);
/*       */           
/* 15264 */           PdfPTable tbl1 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 15265 */           PdfPCell header0 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/* 15266 */           PdfPCell header1 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/* 15267 */           PdfPCell header2 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/* 15268 */           PdfPCell header3 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/* 15269 */           header0.setBackgroundColor(new BaseColor(190, 190, 190));
/* 15270 */           header1.setBackgroundColor(new BaseColor(190, 190, 190));
/* 15271 */           header2.setBackgroundColor(new BaseColor(232, 232, 232));
/* 15272 */           header3.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 15274 */           header0.setColspan(1);
/* 15275 */           header1.setColspan(1);
/* 15276 */           header2.setColspan(1);
/* 15277 */           header3.setColspan(1);
/*       */           
/* 15279 */           tbl1.setWidthPercentage(105.0F);
/* 15280 */           tbl1.addCell(header0);
/* 15281 */           tbl1.addCell(header1);
/* 15282 */           tbl1.addCell(header2);
/* 15283 */           tbl1.addCell(header3);
/*       */           
/* 15285 */           documentoPDF.add((Element)tbl1);
/*       */           
/* 15287 */           PdfPTable tbl2 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 15288 */           PdfPCell header16 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 15289 */           PdfPCell header17 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/*       */           
/* 15291 */           header16.setBackgroundColor(new BaseColor(232, 232, 232));
/* 15292 */           header17.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 15294 */           header16.setColspan(1);
/* 15295 */           header17.setColspan(1);
/*       */           
/* 15297 */           tbl2.setWidthPercentage(105.0F);
/* 15298 */           tbl2.addCell(header16);
/* 15299 */           tbl2.addCell(header17);
/*       */           
/* 15301 */           documentoPDF.add((Element)tbl2);
/*       */           
/* 15303 */           documentoPDF.add((Element)new Paragraph("   "));
/*       */ 
/*       */           
/* 15306 */           PdfPTable tbl3 = new PdfPTable(new float[] { 100.0F });
/* 15307 */           PdfPCell header7 = new PdfPCell((Phrase)new Paragraph("   TERMO DE RESPONSABILIDADE - ALUGUEL DE GOLF CART "));
/*       */           
/* 15309 */           header7.setBackgroundColor(new BaseColor(190, 190, 190));
/* 15310 */           header7.setHorizontalAlignment(1);
/*       */           
/* 15312 */           header7.setColspan(1);
/*       */           
/* 15314 */           tbl3.setWidthPercentage(105.0F);
/* 15315 */           tbl3.addCell(header7);
/*       */           
/* 15317 */           documentoPDF.add((Element)tbl3);
/*       */           
/* 15319 */           PdfPTable tbl4 = new PdfPTable(1);
/* 15320 */           tbl.setWidthPercentage(100.0F);
/*       */           
/* 15322 */           desenhoTecnicoCart2L.setAlignment(1);
/*       */           
/* 15324 */           documentoPDF.add((Element)desenhoTecnicoCart2L);
/*       */           
/* 15326 */           documentoPDF.add((Element)tbl4);
/*       */           
/* 15328 */           PdfPTable tbl10 = new PdfPTable(new float[] { 100.0F });
/* 15329 */           PdfPCell header46 = new PdfPCell((Phrase)new Paragraph("Normas de utilização do Golf Cart\n", myfont1));
/* 15330 */           header46.setBackgroundColor(new BaseColor(255, 255, 255));
/* 15331 */           header46.setBorderColor(new BaseColor(255, 255, 255));
/* 15332 */           header46.setHorizontalAlignment(1);
/* 15333 */           header46.setColspan(1);
/* 15334 */           tbl10.setWidthPercentage(105.0F);
/* 15335 */           tbl10.addCell(header46);
/* 15336 */           documentoPDF.add((Element)tbl10);
/*       */           
/* 15338 */           PdfPTable tbl11 = new PdfPTable(new float[] { 100.0F });
/* 15339 */           PdfPCell header47 = new PdfPCell((Phrase)new Paragraph("1. Deverão ser observadas e respeitadas as regras de uso dos Golf Carts nas depenências do CLUBE DE GOLFE DE BRASÍLIA, inclusive quanto aos locais de circulação e á velocidade máxima permitida.\n\n", myfont));
/* 15340 */           header47.setBackgroundColor(new BaseColor(255, 255, 255));
/* 15341 */           header47.setBorderColor(new BaseColor(255, 255, 255));
/* 15342 */           header47.setColspan(1);
/* 15343 */           tbl11.setWidthPercentage(105.0F);
/* 15344 */           tbl11.addCell(header47);
/* 15345 */           documentoPDF.add((Element)tbl11);
/*       */           
/* 15347 */           PdfPTable tbl12 = new PdfPTable(new float[] { 100.0F });
/* 15348 */           PdfPCell header48 = new PdfPCell((Phrase)new Paragraph("2. O Golf Cart deverá ser devolvido nos estado em que o recebeu, conforme laudo de vistoria acima, admitidos os desgastes naturais.\n\n", myfont));
/* 15349 */           header48.setBackgroundColor(new BaseColor(255, 255, 255));
/* 15350 */           header48.setBorderColor(new BaseColor(255, 255, 255));
/* 15351 */           header48.setColspan(1);
/* 15352 */           tbl12.setWidthPercentage(105.0F);
/* 15353 */           tbl12.addCell(header48);
/* 15354 */           documentoPDF.add((Element)tbl12);
/*       */           
/* 15356 */           PdfPTable tbl13 = new PdfPTable(new float[] { 100.0F });
/* 15357 */           PdfPCell header49 = new PdfPCell((Phrase)new Paragraph("3. O locatário é responsável por todos os prejuízos oriundos da utilização indevida do Golf Cart, inclusive danos causados a terceiros, bem como pela perda ou deterioração a que der causa por imprudência, imperícia ou negligência no uso ou manuseio do veículo.", myfont));
/* 15358 */           header49.setBackgroundColor(new BaseColor(255, 255, 255));
/* 15359 */           header49.setBorderColor(new BaseColor(255, 255, 255));
/* 15360 */           header49.setColspan(1);
/* 15361 */           tbl13.setWidthPercentage(105.0F);
/* 15362 */           tbl13.addCell(header49);
/* 15363 */           documentoPDF.add((Element)tbl13);
/*       */           
/* 15365 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 15368 */           PdfPTable tbl14 = new PdfPTable(new float[] { 100.0F });
/* 15369 */           PdfPCell header50 = new PdfPCell((Phrase)new Paragraph("Declaro estar ciente do Estatuto e Regimento interno do CGB e de acordo as Normas de Utilização do Golf Cart.", myfont));
/* 15370 */           PdfPCell header51 = new PdfPCell((Phrase)new Paragraph("Brasília, " + dataDia + " de " + dataMes + " de " + dataAno, myfont));
/* 15371 */           PdfPCell header52 = new PdfPCell((Phrase)new Paragraph("\n" + Pontilhado + "\nResponsável\n", myfont));
/*       */           
/* 15373 */           header50.setBackgroundColor(new BaseColor(255, 255, 255));
/* 15374 */           header51.setBackgroundColor(new BaseColor(255, 255, 255));
/* 15375 */           header52.setBackgroundColor(new BaseColor(255, 255, 255));
/* 15376 */           header50.setBorderColor(new BaseColor(255, 255, 255));
/* 15377 */           header51.setBorderColor(new BaseColor(255, 255, 255));
/* 15378 */           header52.setBorderColor(new BaseColor(255, 255, 255));
/* 15379 */           header50.setHorizontalAlignment(1);
/* 15380 */           header51.setHorizontalAlignment(1);
/* 15381 */           header52.setHorizontalAlignment(1);
/* 15382 */           header50.setColspan(1);
/* 15383 */           header51.setColspan(1);
/* 15384 */           header52.setColspan(1);
/* 15385 */           tbl14.setWidthPercentage(105.0F);
/* 15386 */           tbl14.addCell(header50);
/* 15387 */           tbl14.addCell(header51);
/* 15388 */           tbl14.addCell(header52);
/* 15389 */           documentoPDF.add((Element)tbl14);
/*       */           
/* 15391 */           documentoPDF.add((Element)new Paragraph("           "));
/*       */ 
/*       */           
/* 15394 */           PdfPTable tbl15 = new PdfPTable(new float[] { 100.0F });
/* 15395 */           PdfPCell header53 = new PdfPCell((Phrase)new Paragraph("Locatário : " + locador + "  " + tipoDeDocumento + " - " + Cpf + "   Nº Recibo " + Nrecibo + "   " + horarioLoc + "  - " + dT, myfont3));
/* 15396 */           header53.setBackgroundColor(new BaseColor(190, 190, 190));
/* 15397 */           header53.setHorizontalAlignment(1);
/* 15398 */           header53.setColspan(1);
/*       */           
/* 15400 */           tbl15.setWidthPercentage(105.0F);
/* 15401 */           tbl15.addCell(header53);
/*       */           
/* 15403 */           documentoPDF.add((Element)tbl15);
/*       */           
/* 15405 */           PdfPTable tbl6 = new PdfPTable(2);
/* 15406 */           tbl6.setWidthPercentage(105.0F);
/* 15407 */           imagem1.setAlignment(1);
/*       */           
/* 15409 */           documentoPDF.add((Element)imagem1);
/* 15410 */           documentoPDF.add((Element)tbl6);
/*       */           
/* 15412 */           PdfPTable tbl20 = new PdfPTable(new float[] { 100.0F });
/* 15413 */           PdfPCell header30 = new PdfPCell((Phrase)new Paragraph("2º VIA", myfont));
/* 15414 */           header30.setHorizontalAlignment(1);
/* 15415 */           header30.setBackgroundColor(new BaseColor(255, 255, 255));
/* 15416 */           header30.setColspan(1);
/*       */           
/* 15418 */           tbl20.setWidthPercentage(105.0F);
/* 15419 */           tbl20.addCell(header30);
/*       */           
/* 15421 */           documentoPDF.add((Element)tbl20);
/*       */           
/* 15423 */           PdfPTable tbl7 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 15424 */           PdfPCell header20 = new PdfPCell((Phrase)new Paragraph("   Locador : " + locador, myfont));
/* 15425 */           PdfPCell header21 = new PdfPCell((Phrase)new Paragraph("   Veículo : " + veiculo, myfont));
/* 15426 */           PdfPCell header22 = new PdfPCell((Phrase)new Paragraph("   Percurso : " + percurso + "    Valor : R$ " + valor, myfont));
/* 15427 */           PdfPCell header23 = new PdfPCell((Phrase)new Paragraph("   Horário locação : " + horarioLoc + "  - " + dT, myfont));
/* 15428 */           header20.setBackgroundColor(new BaseColor(190, 190, 190));
/* 15429 */           header21.setBackgroundColor(new BaseColor(190, 190, 190));
/* 15430 */           header22.setBackgroundColor(new BaseColor(232, 232, 232));
/* 15431 */           header23.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 15433 */           header20.setColspan(1);
/* 15434 */           header21.setColspan(1);
/* 15435 */           header22.setColspan(1);
/* 15436 */           header23.setColspan(1);
/*       */           
/* 15438 */           tbl7.setWidthPercentage(105.0F);
/* 15439 */           tbl7.addCell(header20);
/* 15440 */           tbl7.addCell(header21);
/* 15441 */           tbl7.addCell(header22);
/* 15442 */           tbl7.addCell(header23);
/*       */           
/* 15444 */           documentoPDF.add((Element)tbl7);
/*       */           
/* 15446 */           PdfPTable tbl8 = new PdfPTable(new float[] { 0.9F, 0.5F });
/* 15447 */           PdfPCell header24 = new PdfPCell((Phrase)new Paragraph("   Forma de pagamento : " + formaDePagamento, myfont));
/* 15448 */           PdfPCell header25 = new PdfPCell((Phrase)new Paragraph("   Nº recibo : " + Nrecibo, myfont));
/* 15449 */           PdfPCell header26 = new PdfPCell((Phrase)new Paragraph("   Documento : " + tipoDeDocumento, myfont));
/* 15450 */           PdfPCell header27 = new PdfPCell((Phrase)new Paragraph("   Nº documento : " + Cpf, myfont));
/*       */           
/* 15452 */           header24.setBackgroundColor(new BaseColor(232, 232, 232));
/* 15453 */           header25.setBackgroundColor(new BaseColor(232, 232, 232));
/* 15454 */           header26.setBackgroundColor(new BaseColor(232, 232, 232));
/* 15455 */           header27.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 15457 */           header24.setColspan(1);
/* 15458 */           header25.setColspan(1);
/* 15459 */           header26.setColspan(1);
/* 15460 */           header27.setColspan(1);
/*       */           
/* 15462 */           tbl8.setWidthPercentage(105.0F);
/* 15463 */           tbl8.addCell(header24);
/* 15464 */           tbl8.addCell(header25);
/* 15465 */           tbl8.addCell(header26);
/* 15466 */           tbl8.addCell(header27);
/*       */           
/* 15468 */           documentoPDF.add((Element)tbl8);
/*       */           
/* 15470 */           documentoPDF.add((Element)new Paragraph(" "));
/*       */ 
/*       */           
/* 15473 */           PdfPTable tbl9 = new PdfPTable(new float[] { 100.0F });
/* 15474 */           PdfPCell header28 = new PdfPCell((Phrase)new Paragraph("Observações", myfont));
/* 15475 */           PdfPCell header29 = new PdfPCell((Phrase)new Paragraph("\n" + observacao, myfont));
/*       */           
/* 15477 */           header28.setHorizontalAlignment(1);
/* 15478 */           header29.setHorizontalAlignment(1);
/* 15479 */           header28.setBackgroundColor(new BaseColor(190, 190, 190));
/* 15480 */           header29.setBackgroundColor(new BaseColor(232, 232, 232));
/*       */           
/* 15482 */           header28.setColspan(1);
/* 15483 */           header29.setColspan(1);
/*       */           
/* 15485 */           tbl9.setWidthPercentage(105.0F);
/* 15486 */           tbl9.addCell(header28);
/* 15487 */           tbl9.addCell(header29);
/* 15488 */           documentoPDF.add((Element)tbl9);
/* 15489 */           documentoPDF.close();
/*       */           
/* 15491 */           Desktop.getDesktop().open(new File(caminhoRecibo + "RECIBO_CART2L18B_" + caminhoRecibo + ".pdf"));
/*       */         
/*       */         }
/*       */         else
/*       */         {
/* 15496 */           JOptionPane.showMessageDialog(null, "LOCAÇÃO NÃO REGISTRADA - VERIFIQUE OS DADOS INSERIDOS");
/*       */         }
/*       */       
/* 15499 */       } catch (SQLException e) {
/*       */         
/* 15501 */         JOptionPane.showMessageDialog(null, e);
/*       */       } 
/*       */     } 
/*       */   }
/*       */ 
/*       */ 
/*       */ 
/*       */ 
/*       */   
/*       */   private void consultaPortipodeveiculo() {
/* 15511 */     String sql = "SELECT * FROM veiculos_eletricos WHERE VEICULO like ?";
/*       */     try {
/* 15513 */       this.pst = this.conexao.prepareStatement(sql);
/* 15514 */       this.pst.setString(1, (String)this.jComboBox1.getSelectedItem());
/*       */       
/* 15516 */       this.rs = this.pst.executeQuery();
/* 15517 */       this.jTable1.setModel(DbUtils.resultSetToTableModel(this.rs));
/* 15518 */       if (this.rs.next());
/*       */ 
/*       */     
/*       */     }
/* 15522 */     catch (SQLException e) {
/* 15523 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void consultaPornomeLocador() {
/* 15529 */     String sql = "SELECT * FROM veiculos_eletricos WHERE VISITANTE like ?";
/*       */     try {
/* 15531 */       this.pst = this.conexao.prepareStatement(sql);
/* 15532 */       this.pst.setString(1, this.jTextField1.getText() + "%");
/*       */       
/* 15534 */       this.rs = this.pst.executeQuery();
/* 15535 */       this.jTable1.setModel(DbUtils.resultSetToTableModel(this.rs));
/* 15536 */       if (this.rs.next());
/*       */ 
/*       */     
/*       */     }
/* 15540 */     catch (SQLException e) {
/* 15541 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void consultaPorDataLocacao() {
/* 15547 */     String sql = "SELECT * FROM veiculos_eletricos WHERE DATA like ?";
/*       */     try {
/* 15549 */       this.pst = this.conexao.prepareStatement(sql);
/* 15550 */       this.pst.setString(1, this.jFormattedTextField1.getText() + "%");
/*       */       
/* 15552 */       this.rs = this.pst.executeQuery();
/* 15553 */       this.jTable1.setModel(DbUtils.resultSetToTableModel(this.rs));
/* 15554 */       if (this.rs.next());
/*       */ 
/*       */     
/*       */     }
/* 15558 */     catch (SQLException e) {
/* 15559 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void consultaPorgreenFee() {
/* 15565 */     String sql = "SELECT * FROM green_fee_visitante WHERE GREEN_FEE like ?";
/*       */     try {
/* 15567 */       this.pst = this.conexao.prepareStatement(sql);
/* 15568 */       this.pst.setString(1, (String)this.jComboBox2.getSelectedItem());
/*       */       
/* 15570 */       this.rs = this.pst.executeQuery();
/* 15571 */       this.jTable2.setModel(DbUtils.resultSetToTableModel(this.rs));
/* 15572 */       if (this.rs.next());
/*       */ 
/*       */     
/*       */     }
/* 15576 */     catch (SQLException e) {
/* 15577 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void consultaporNomeVisitante() {
/* 15583 */     String sql = "SELECT * FROM green_fee_visitante WHERE VISITANTE like ?";
/*       */     try {
/* 15585 */       this.pst = this.conexao.prepareStatement(sql);
/* 15586 */       this.pst.setString(1, this.jTextField2.getText() + "%");
/*       */       
/* 15588 */       this.rs = this.pst.executeQuery();
/* 15589 */       this.jTable2.setModel(DbUtils.resultSetToTableModel(this.rs));
/* 15590 */       if (this.rs.next());
/*       */ 
/*       */     
/*       */     }
/* 15594 */     catch (SQLException e) {
/* 15595 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ 
/*       */   
/*       */   private void greenFeeConsultaPorData() {
/* 15601 */     String sql = "SELECT * FROM green_fee_visitante WHERE DATA like ?";
/*       */     try {
/* 15603 */       this.pst = this.conexao.prepareStatement(sql);
/* 15604 */       this.pst.setString(1, this.jFormattedTextField2.getText() + "%");
/*       */       
/* 15606 */       this.rs = this.pst.executeQuery();
/* 15607 */       this.jTable2.setModel(DbUtils.resultSetToTableModel(this.rs));
/* 15608 */       if (this.rs.next());
/*       */ 
/*       */     
/*       */     }
/* 15612 */     catch (SQLException e) {
/* 15613 */       JOptionPane.showMessageDialog(null, e);
/*       */     } 
/*       */   }
/*       */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\VIEW\Principal.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */