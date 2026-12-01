/*    */ package DAL;
/*    */ 
/*    */ import java.sql.Connection;
/*    */ import java.sql.DriverManager;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ModuloConexao
/*    */ {
/*    */   public static Connection conector() {
/* 24 */     Connection conexao = null;
/*    */ 
/*    */ 
/*    */     
/* 28 */     String driver = "com.mysql.cj.jdbc.Driver";
/*    */     
/* 30 */     String url = "jdbc:mysql://localhost:3306/starter";
/* 31 */     String user = "root";
/* 32 */     String password = "";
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 51 */       Class.forName(driver);
/* 52 */       conexao = DriverManager.getConnection(url, user, password);
/* 53 */       return conexao;
/*    */     }
/* 55 */     catch (Exception e) {
/*    */ 
/*    */       
/* 58 */       return null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\DAL\ModuloConexao.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */