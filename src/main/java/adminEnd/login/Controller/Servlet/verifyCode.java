package adminEnd.login.Controller.Servlet;

import javax.imageio.ImageIO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Random;


@WebServlet(value = "/admin/verifyCode")
public class verifyCode extends HttpServlet {
    /**
     *
     * @param req request
     * @param resp response
     * @throws ServletException 错误
     * @throws IOException 错误
     *
     * 将一次验证码答案存储在session，并向前端返回验证码的jpeg图片
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 设置响应内容类型为图片
        resp.setContentType("image/jpeg");

        // 创建验证码图片
        String captcha = generateCaptcha();
        BufferedImage image = generateCaptchaImage(captcha);

        // 将验证码图片转换为Base64编码
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "jpeg", baos);
        byte[] imageData = baos.toByteArray();
        String base64Image = "data:image/jpeg;base64," + java.util.Base64.getEncoder().encodeToString(imageData);

        // 将Base64编码的验证码图片网址发送给前端
        resp.getWriter().write(base64Image);

        // 将正确答案存储在Session中，以便后续验证
        req.getSession().setAttribute("captcha", captcha);
    }
    // 生成随机验证码
    private String generateCaptcha() {
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder(6);
        for (int i = 0; i < 6; i++)
            sb.append((char) ('0' + rnd.nextInt(10)));
        return sb.toString();
    }

    // 生成验证码图片
    private BufferedImage generateCaptchaImage(String captcha) {
        int width = 150;
        int height = 50;

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();

        // 设置背景颜色
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        // 设置字体和颜色
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.setColor(Color.BLACK);

        // 绘制验证码
        g2d.drawString(captcha, 10, 30);

        g2d.dispose();
        return image;
    }
}
