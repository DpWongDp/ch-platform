package com.sn.platform.module.visitor.utils.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * @Description: 在图片上生成二维码并且在图片上添加文字response前端
 * Created by LLD on 2024-10-15
 */
public class QRCodeUtils {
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
     * @param content 内容
     * @return 图片二进制流
     */
    public static BufferedImage getBufferedImage(String content) {
        initialParams();
        BufferedImage bufferedImage;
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