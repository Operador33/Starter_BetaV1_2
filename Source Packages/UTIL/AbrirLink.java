/*    */ package UTIL;
/*    */ 
/*    */ import java.awt.Desktop;
/*    */ import java.net.URI;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AbrirLink
/*    */ {
/*    */   public static void main(String[] args) {
/*    */     try {
/* 18 */       URI link = new URI("https://docs.google.com/presentation/d/1Q7zdhHSnnZKd6heFEGUbwX_w_JndWxuIHXvtzaLB7oc/edit?usp=sharing");
/* 19 */       Desktop.getDesktop().browse(link);
/* 20 */     } catch (Exception erro) {
/* 21 */       System.out.println(erro);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\UTIL\AbrirLink.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */