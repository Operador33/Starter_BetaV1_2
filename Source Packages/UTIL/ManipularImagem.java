/*     */ package UTIL;
/*     */ 
/*     */ import java.awt.Graphics2D;
/*     */ import java.awt.image.BufferedImage;
/*     */ import java.io.ByteArrayInputStream;
/*     */ import java.io.ByteArrayOutputStream;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import javax.imageio.ImageIO;
/*     */ import javax.swing.ImageIcon;
/*     */ import javax.swing.JLabel;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ManipularImagem
/*     */ {
/*     */   public static BufferedImage setImagemDimensao(String caminhoImg, Integer imgLargura, Integer imgAltura) {
/*  39 */     Double novaImgLargura = null;
/*  40 */     Double novaImgAltura = null;
/*  41 */     Double imgProporcao = null;
/*  42 */     Graphics2D g2d = null;
/*  43 */     BufferedImage imagem = null, novaImagem = null;
/*     */ 
/*     */     
/*     */     try {
/*  47 */       imagem = ImageIO.read(new File(caminhoImg));
/*  48 */     } catch (IOException ex) {
/*  49 */       System.out.println(ex.getMessage());
/*  50 */       Logger.getLogger(ManipularImagem.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */     } 
/*     */ 
/*     */     
/*  54 */     novaImgLargura = Double.valueOf(imagem.getWidth());
/*     */ 
/*     */     
/*  57 */     novaImgAltura = Double.valueOf(imagem.getHeight());
/*     */ 
/*     */ 
/*     */     
/*  61 */     if (novaImgLargura.doubleValue() >= imgLargura.intValue()) {
/*  62 */       imgProporcao = Double.valueOf(novaImgAltura.doubleValue() / novaImgLargura.doubleValue());
/*  63 */       novaImgLargura = Double.valueOf(imgLargura.intValue());
/*     */ 
/*     */       
/*  66 */       novaImgAltura = Double.valueOf(novaImgLargura.doubleValue() * imgProporcao.doubleValue());
/*     */ 
/*     */ 
/*     */       
/*  70 */       while (novaImgAltura.doubleValue() > imgAltura.intValue()) {
/*  71 */         novaImgLargura = Double.valueOf((imgLargura = Integer.valueOf(imgLargura.intValue() - 1)).intValue());
/*  72 */         novaImgAltura = Double.valueOf(novaImgLargura.doubleValue() * imgProporcao.doubleValue());
/*     */       } 
/*  74 */     } else if (novaImgAltura.doubleValue() >= imgAltura.intValue()) {
/*  75 */       imgProporcao = Double.valueOf(novaImgLargura.doubleValue() / novaImgAltura.doubleValue());
/*  76 */       novaImgAltura = Double.valueOf(imgAltura.intValue());
/*     */ 
/*     */ 
/*     */       
/*  80 */       while (novaImgLargura.doubleValue() > imgLargura.intValue()) {
/*  81 */         novaImgAltura = Double.valueOf((imgAltura = Integer.valueOf(imgAltura.intValue() - 1)).intValue());
/*  82 */         novaImgLargura = Double.valueOf(novaImgAltura.doubleValue() * imgProporcao.doubleValue());
/*     */       } 
/*     */     } 
/*     */     
/*  86 */     novaImagem = new BufferedImage(novaImgLargura.intValue(), novaImgAltura.intValue(), 1);
/*  87 */     g2d = novaImagem.createGraphics();
/*  88 */     g2d.drawImage(imagem, 0, 0, novaImgLargura.intValue(), novaImgAltura.intValue(), null);
/*     */     
/*  90 */     return novaImagem;
/*     */   }
/*     */   
/*     */   public static byte[] getImgBytes(BufferedImage image) {
/*  94 */     ByteArrayOutputStream baos = new ByteArrayOutputStream();
/*     */     try {
/*  96 */       ImageIO.write(image, "JPEG", baos);
/*  97 */     } catch (IOException iOException) {}
/*     */ 
/*     */ 
/*     */     
/* 101 */     InputStream is = new ByteArrayInputStream(baos.toByteArray());
/*     */     
/* 103 */     return baos.toByteArray();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void exibiImagemLabel(byte[] minhaimagem, JLabel label) {
/* 112 */     if (minhaimagem != null) {
/*     */       
/* 114 */       InputStream input = new ByteArrayInputStream(minhaimagem);
/*     */       try {
/* 116 */         BufferedImage imagem = ImageIO.read(input);
/* 117 */         label.setIcon(new ImageIcon(imagem));
/* 118 */       } catch (IOException iOException) {}
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */       
/* 125 */       label.setIcon(null);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Starter_V2_0\Starter_BetaV1_2.jar!\UTIL\ManipularImagem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */