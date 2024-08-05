package com.sn.platform.module.assets.util.qrcode;

import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Created by Jie on 2017/3/14.
 * 二维码工具类，用于二维码的生成与解析
 */

public class QRCodeUtils {

	/**private static final int width = 150;
	private static final int height = 150;

	public static void createQRCodeImage(String code) {
		try{
			//String basePath = PropertiesUtils.getProperties(Constant.uploadPath)+"/湛江国际机场/二维码管理/";
			String basePath = "D:/zjjcFile/湛江国际机场/二维码管理/";
			File file = new File(basePath);
			if(!file.exists()){
				file.mkdirs();
			}
			basePath = basePath+code+".png";
	        QRCodeWriter qrCodeWriter = new QRCodeWriter();
	        BitMatrix bitMatrix = qrCodeWriter.encode(code, BarcodeFormat.QR_CODE, width, height);
	        Path path = FileSystems.getDefault().getPath(basePath);
	        MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);
		}catch(Exception e){
			e.printStackTrace();
		}
    }
	
	public static void createQRCodeImage(String url,String code) {
		try{
			//String basePath = PropertiesUtils.getProperties(Constant.uploadPath)+"/湛江国际机场/二维码管理/";
			String basePath = "D:/zjjcFile/湛江国际机场/";
			File file = new File(basePath);
			if(!file.exists()){
				file.mkdirs();
			}
			basePath = basePath+code+".png";
	        QRCodeWriter qrCodeWriter = new QRCodeWriter();
	        BitMatrix bitMatrix = qrCodeWriter.encode(url+code, BarcodeFormat.QR_CODE, width, height);
	        Path path = FileSystems.getDefault().getPath(basePath);
	        MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);
		}catch(Exception e){
			e.printStackTrace();
		}
    }
	
	
	public static void main(String[] args) {
		String url = "http://192.168.1.149:8080/zhjc_webapp/admin/main/index.do?deviceCode=";
		createQRCodeImage(url,"H-1F-BAPY-01");
	}*/
	
	// 默认宽为300 
    private static Integer width = 150; 
    // 默认高为300 
    private static Integer height = 150; 
    // 默认二维码图片格式 
    private static String imageFormat = "png"; 
    // 默认二维码字符编码 
    private static String charType = "utf-8"; 
    // 默认二维码的容错级别 
     
    // 容错等级 L、M、Q、H 其中 L 为最低, H 为最高 
    private static ErrorCorrectionLevel corretionLevel = ErrorCorrectionLevel.M; 
    // 二维码与图片的边缘 
    private static Integer margin = 5; 
    // 二维码参数 
    private static Map<EncodeHintType, Object> encodeHits = new HashMap<EncodeHintType, Object>(); 
   
    /**
    public QRCodeUtils(Integer width, Integer height, String imageFormat, String charType, 
            ErrorCorrectionLevel corretionLevel, Integer margin) { 
        if (width != null) { 
            width = width; 
        } 
        if (height != null) { 
            height = height; 
        } 
        if (imageFormat != null) { 
            imageFormat = imageFormat; 
        } 
        if (charType != null) { 
            charType = charType; 
        } 
        if (corretionLevel != null) { 
            corretionLevel = corretionLevel; 
        } 
        if (margin != null) { 
            margin = margin; 
        } 
    } 
   
    public QRCodeUtils(Integer width, Integer height, String imageFormat, String charType, 
            ErrorCorrectionLevel corretionLevel) { 
        this(width, height, imageFormat, charType, corretionLevel, null); 
    } 
   
    public QRCodeUtils(Integer width, Integer height, String imageFormat, String charType, Integer margin) { 
        this(width, height, imageFormat, charType, null, margin); 
    } 
   
    public QRCodeUtils(Integer width, Integer height, String imageFormat, String charType) { 
        this(width, height, imageFormat, charType, null, null); 
    } 
   
    public QRCodeUtils(Integer width, Integer height, String imageFormat) { 
        this(width, height, imageFormat, null, null, null); 
    } 
   
    public QRCodeUtils(Integer width, Integer height) { 
        this(width, height, null, null, null, null); 
    } 
   
    public QRCodeUtils() { 
    } 
   */
    // 初始化二维码的参数 
    private static void initialParamers() { 
        // 字符编码 
        encodeHits.put(EncodeHintType.CHARACTER_SET, charType); 
        // 容错等级 L、M、Q、H 其中 L 为最低, H 为最高 
        encodeHits.put(EncodeHintType.ERROR_CORRECTION, corretionLevel); 
        // 二维码与图片边距 
        encodeHits.put(EncodeHintType.MARGIN, margin); 
    } 
   
    // 得到二维码图片 
    public static BufferedImage getBufferedImage(String content) { 
        initialParamers(); 
        BufferedImage bufferedImage = null; 
        try { 
            BitMatrix bitMatrix = new MultiFormatWriter().encode(content, BarcodeFormat.QR_CODE, width, 
                    height); 
             
            bufferedImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
            //去掉白边
            /**int[] rec = bitMatrix.getEnclosingRectangle(); 
            int resWidth = rec[2] + 1; 
            int resHeight = rec[3] + 1; 
            BitMatrix resMatrix = new BitMatrix(resWidth, resHeight); 
            resMatrix.clear(); 
            for (int i = 0; i < resWidth; i++) { 
                for (int j = 0; j < resHeight; j++) { 
                    if (bitMatrix.get(i + rec[0], j + rec[1])) {
                         resMatrix.set(i, j);
                    }
                } 
            } 
            //2
            int width = resMatrix.getWidth();
            int height = resMatrix.getHeight();
            bufferedImage = new BufferedImage(width, height,BufferedImage.TYPE_INT_ARGB);
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    bufferedImage.setRGB(x, y, resMatrix.get(x, y) == true ?
                    Color.BLACK.getRGB():Color.WHITE.getRGB());
                }
            }*/
        } catch (WriterException e) {
            e.printStackTrace(); 
            return null; 
        } 
        return bufferedImage; 
    } 
   
    // 将二维码保存到输出流中 
    public static void writeToStream(String content, OutputStream os) { 
        initialParamers(); 
        try { 
            BitMatrix matrix = new MultiFormatWriter().encode(content, BarcodeFormat.QR_CODE, width, height, 
                    encodeHits); 
            MatrixToImageWriter.writeToStream(matrix, imageFormat, os); 
            
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    } 
   
    // 将二维码图片保存为文件 
    public static void createQrImage(String content, File file) { 
        initialParamers(); 
        try { 
            BitMatrix matrix = new MultiFormatWriter().encode(content, BarcodeFormat.QR_CODE, width, height,encodeHits); 
            MatrixToImageWriter.writeToFile(matrix, imageFormat, file); 
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    } 
   
    // 将二维码图片保存到指定路径 
    public static void createQrImage(String content, String path) { 
        initialParamers(); 
        try { 
            BitMatrix matrix = new MultiFormatWriter().encode(content, BarcodeFormat.QR_CODE, width, height,encodeHits); 
            MatrixToImageWriter.writeToPath(matrix, imageFormat, new File(path).toPath()); 
            //MatrixToImageWriter.
             
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    } 
     
     
    public static void newcreateQrImage(String content, String path) { 
        initialParamers(); 
        try { 
            BitMatrix matrix = new MultiFormatWriter().encode(content, BarcodeFormat.QR_CODE, width, height,encodeHits); 
           // MatrixToImageWriter.writeToPath(matrix, imageFormat, new File(path).toPath()); 
            //MatrixToImageWriter.w
             
        } catch (Exception e) { 
            e.printStackTrace(); 
        } 
    }  
     
       
    //识别图片二维码 
    public static String decodeQrImage(File file){ 
        String content=null; 
        try { 
            BufferedImage bufferedImage = ImageIO.read(new FileInputStream(file)); 
            LuminanceSource source = new BufferedImageLuminanceSource(bufferedImage); 
            Binarizer binarizer = new HybridBinarizer(source); 
            BinaryBitmap image=new BinaryBitmap(binarizer); 
            Map<DecodeHintType,Object> decodeHits=new HashMap<DecodeHintType, Object>(); 
            decodeHits.put(DecodeHintType.CHARACTER_SET, charType); 
            Result result = new MultiFormatReader().decode(image, decodeHits); 
            content = result.getText(); 
        }catch (Exception e) { 
            e.printStackTrace(); 
        } 
        return content; 
    } 
       
    public Integer getWidth() { 
        return width; 
    } 
   
    public void setWidth(Integer width) { 
        width = width; 
    } 
   
    public Integer getHeight() { 
        return height; 
    } 
   
    public void setHeight(Integer height) { 
        height = height; 
    } 
   
    public String getImageFormat() { 
        return imageFormat; 
    } 
   
    public void setImageFormat(String imageFormat) { 
        imageFormat = imageFormat; 
    } 
   
    public String getCharType() { 
        return charType; 
    } 
   
    public void setCharType(String charType) { 
        charType = charType; 
    } 
   
    public ErrorCorrectionLevel getCorretionLevel() { 
        return corretionLevel; 
    } 
   
    public void setCorretionLevel(ErrorCorrectionLevel corretionLevel) { 
        corretionLevel = corretionLevel; 
    } 
   
    public Integer getMargin() { 
        return margin; 
    } 
   
    public void setMargin(Integer margin) { 
        margin = margin; 
    } 
   
    public Map<EncodeHintType, Object> getHits() { 
        return encodeHits; 
    } 
   
    public void setHits(Map<EncodeHintType, Object> hits) { 
        encodeHits = hits; 
    } 
   

}
