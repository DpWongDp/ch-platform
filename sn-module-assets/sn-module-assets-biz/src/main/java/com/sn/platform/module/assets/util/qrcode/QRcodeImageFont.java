package com.sn.platform.module.assets.util.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.sn.platform.module.assets.dal.dataobject.device.DeviceDO;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * @Description: 在图片上生成二维码并且在图片上添加文字response前端
 * Created by zouguowei on 2022/9/26.
 */
public class QRcodeImageFont {
    //字体大小
    private static final int fontSize = 13;
    // 默认宽为300
    private static final Integer width = 130;
    // 默认高为300
    private static final Integer height = 130;
    // 默认二维码图片格式
    private static final String imageFormat = "png";
    // 默认二维码字符编码
    private static final String charType = "utf-8";

    // 容错等级 L、M、Q、H 其中 L 为最低, H 为最高
    private static final ErrorCorrectionLevel corretionLevel = ErrorCorrectionLevel.M;
    // 二维码与图片的边缘
    private static final Integer margin = 0;
    // 二维码参数
    private static Map<EncodeHintType, Object> encodeHits = new HashMap<EncodeHintType, Object>();

    // 初始化二维码的参数
    private static void initialParams() {
        // 字符编码
        encodeHits.put(EncodeHintType.CHARACTER_SET, charType);
        // 容错等级 L、M、Q、H 其中 L 为最低, H 为最高
        encodeHits.put(EncodeHintType.ERROR_CORRECTION, corretionLevel);
        // 二维码与图片边距 就是白边有多宽
        encodeHits.put(EncodeHintType.MARGIN, margin);
    }

    /***
     * 在一张背景图上添加二维码
     */
    public static BufferedImage drawString(DeviceDO device, byte[] bytes, InputStream fontInputStream) throws Exception {

        BufferedImage image = addBaseMap(device.getDeviceCode(), bytes, 30, 75);
        Graphics2D gd = image.createGraphics();
        // 5.设置对线段的锯齿状边缘处理
//        gd.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        //2. 去文字锯齿
        gd.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        //3. 去图片锯齿
        gd.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // 6.设置水印文字颜色
        gd.setColor(Color.black);
        // 7.设置水印文字Font
        gd.setFont(Font.createFont(Font.TRUETYPE_FONT, fontInputStream).deriveFont(Font.PLAIN, fontSize));
        // 8.第一参数->设置的内容，后面两个参数->文字在图片上的坐标位置(x,y)
        int IniY = 112;
        gd.drawString("设备编号：" + device.getDeviceCode(), 170, IniY);
        if (device.getDeviceName().length() > 19) {
            gd.drawString("设备名称：" + device.getDeviceName().substring(0, 18), 170, IniY += 26);
            gd.drawString(device.getDeviceName().substring(18), 170 + (fontSize * 5), IniY += 26);
        } else {
            gd.drawString("设备名称：" + device.getDeviceName(), 170, IniY += 26);
        }
        gd.drawString("安装位置：" + device.getSpaceName(), 170, IniY + 26);
        gd.dispose();

        return image;

        // 9. 输出图片
        /*ServletOutputStream outputStream = response.getOutputStream();
        ImageIO.write(image, imageFormat,outputStream );
        outputStream.flush();
        outputStream.close();*/
    }


    /**
     * 生成底图以及二维码
     *
     * @param content       要生成的二维码字符串
     * @param bytes         底图的字节数组 可以通过其它形式生成 Image 对象
     * @param QRcodeImage_X 表示你的小图片在大图片上的位置X。
     * @param QRcodeImage_Y 表示你的小图片在大图片上的位置Y。
     * @return
     * @throws Exception
     */
    public static BufferedImage addBaseMap(String content, byte[] bytes, int QRcodeImage_X, int QRcodeImage_Y) throws Exception {
        //1.数组转化为图片
        Image srcImg = ImageIO.read(new ByteArrayInputStream(bytes));
        //获取图片的宽
        int srcImgWidth = srcImg.getWidth(null);
        //获取图片的高
        int srcImgHeight = srcImg.getHeight(null);
        //2.生成底图
        BufferedImage bufImg = new BufferedImage(srcImgWidth, srcImgHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = bufImg.createGraphics();
        g.drawImage(srcImg, 0, 0, srcImgWidth, srcImgHeight, null);
        //3.使用工具类生成二维码
        Image image = getBufferedImage(content);
        //4.将小图片绘到大图片上,15,45  表示你的小图片在大图片上的位置。
        g.drawImage(image, QRcodeImage_X, QRcodeImage_Y, null);
        //设置颜色。
        g.setColor(Color.WHITE);
        g.dispose();
        return bufImg;
    }

    /**
     * 生成二维码
     *
     * @param content
     * @return
     */
    public static BufferedImage getBufferedImage(String content) {
        initialParams();
        BufferedImage bufferedImage = null;
        try {
            //参数为 字符串参数 二维码格式 宽 高 二维码入参
            BitMatrix bitMatrix = new MultiFormatWriter().encode(content, BarcodeFormat.QR_CODE, width,
                    height, encodeHits);
            bufferedImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
        return bufferedImage;
    }
}