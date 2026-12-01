/*    */ package UTIL;
/*    */ 
/*    */ import java.awt.Component;
/*    */ import javax.swing.JDesktopPane;
/*    */ import javax.swing.JFrame;
/*    */ import javax.swing.JInternalFrame;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PosicaoFormulario
/*    */ {
/*    */   public void abrirFormulario(JInternalFrame janela, JDesktopPane desktop) {
/* 18 */     int lDesk = desktop.getWidth();
/* 19 */     int aDesk = desktop.getHeight();
/* 20 */     int lIFrame = janela.getWidth();
/* 21 */     int aIFrame = janela.getHeight();
/* 22 */     janela.setLocation(lDesk / 2 - lIFrame / 2, aDesk / 2 - aIFrame / 2);
/* 23 */     desktop.add(janela);
/* 24 */     janela.setVisible(true);
/*    */   }
/*    */   
/*    */   public void abrirFormulario(JFrame janela, JDesktopPane desktop) {
/* 28 */     int lDesk = desktop.getWidth();
/* 29 */     int aDesk = desktop.getHeight();
/* 30 */     int lIFrame = janela.getWidth();
/* 31 */     int aIFrame = janela.getHeight();
/* 32 */     janela.setLocation(lDesk / 2 - lIFrame / 2, aDesk / 2 - aIFrame / 2);
/* 33 */     janela.setLocationRelativeTo((Component)null);
/* 34 */     janela.setVisible(true);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\UTIL\PosicaoFormulario.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */