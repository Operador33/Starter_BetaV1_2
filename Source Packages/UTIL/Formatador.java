/*    */ package UTIL;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Formatador
/*    */ {
/*    */   public double convertVirgulaParaPonto(String pString) {
/* 16 */     String retorno = new String();
/* 17 */     int tamanhoString = pString.length();
/* 18 */     for (int i = 0; i < tamanhoString; i++) {
/* 19 */       if (pString.charAt(i) == ',') {
/* 20 */         retorno = retorno + ".";
/*    */       } else {
/* 22 */         retorno = retorno + retorno;
/*    */       } 
/*    */     } 
/* 25 */     return Double.parseDouble(retorno);
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\UTIL\Formatador.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */