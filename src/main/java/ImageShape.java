import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.awt.Color;


// 新增：图片形状类
public class ImageShape extends Shape {
    private BufferedImage image;
    private int width, height;
    private String imagePath;

    public ImageShape(int x1, int y1, String imagePath) {
        super(x1, y1);
        this.imagePath = imagePath;
        try {
            this.image = ImageIO.read(new File(imagePath));
            this.width = image.getWidth();
            this.height = image.getHeight();
        } catch (IOException e) {
            e.printStackTrace();
            // 创建默认错误图片
            this.width = 100;
            this.height = 100;
            this.image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = image.createGraphics();
            g.setColor(Color.RED);
            g.fillRect(0, 0, width, height);
            g.setColor(Color.WHITE);
            g.drawString("加载失败", 10, 50);
            g.dispose();
        }
    }

    public ImageShape(int x1, int y1, BufferedImage image) {
        super(x1, y1);
        this.image = image;
        this.width = image.getWidth();
        this.height = image.getHeight();
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D p = (Graphics2D) g;
        p.drawImage(image, x1, y1, width, height, null);
        
        // 绘制选中框
        if (selected) {
            p.setColor(Color.BLUE);
            p.setStroke(new java.awt.BasicStroke(1));
            p.drawRect(x1, y1, width, height);
            
            // 绘制控制点
            int handleSize = 6;
            p.fillRect(x1 - handleSize/2, y1 - handleSize/2, handleSize, handleSize);
            p.fillRect(x1 + width - handleSize/2, y1 - handleSize/2, handleSize, handleSize);
            p.fillRect(x1 - handleSize/2, y1 + height - handleSize/2, handleSize, handleSize);
            p.fillRect(x1 + width - handleSize/2, y1 + height - handleSize/2, handleSize, handleSize);
        }
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(x1, y1, width, height);
    }

    @Override
    public boolean contains(int x, int y) {
        return getBounds().contains(x, y);
    }

    @Override
    public void move(int dx, int dy) {
        this.x1 += dx;
        this.y1 += dy;
    }

    // 调整图片大小
    public void resize(int newWidth, int newHeight) {
        this.width = newWidth;
        this.height = newHeight;
    }

    // 获取控制点索引
    public int getHandleIndex(int x, int y) {
        int handleSize = 6;
        int halfHandle = handleSize / 2;
        
        Rectangle[] handles = {
            new Rectangle(x1 - halfHandle, y1 - halfHandle, handleSize, handleSize),
            new Rectangle(x1 + width - halfHandle, y1 - halfHandle, handleSize, handleSize),
            new Rectangle(x1 - halfHandle, y1 + height - halfHandle, handleSize, handleSize),
            new Rectangle(x1 + width - halfHandle, y1 + height - halfHandle, handleSize, handleSize)
        };
        
        for (int i = 0; i < handles.length; i++) {
            if (handles[i].contains(x, y)) {
                return i;
            }
        }
        return -1;
    }

    // 通过控制点调整大小
    public void resizeByHandle(int handleIndex, int newX, int newY) {
        switch (handleIndex) {
            case 0: // 左上
                width = width + (x1 - newX);
                height = height + (y1 - newY);
                x1 = newX;
                y1 = newY;
                break;
            case 1: // 右上
                width = newX - x1;
                height = height + (y1 - newY);
                y1 = newY;
                break;
            case 2: // 左下
                width = width + (x1 - newX);
                height = newY - y1;
                x1 = newX;
                break;
            case 3: // 右下
                width = newX - x1;
                height = newY - y1;
                break;
        }
        
        // 确保最小尺寸
        width = Math.max(width, 10);
        height = Math.max(height, 10);
    }

    public BufferedImage getImage() {
        return image;
    }

    public String getImagePath() {
        return imagePath;
    }
}