import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Font;
import java.awt.Rectangle;
import java.awt.Color;

// 该类可以根据选择操作操作的不同绘制不同种类的图
public class TextShape extends Shape {
    private String content;
    private Font font;
    private int size;

    public TextShape(int x1, int y1) {
        super(x1, y1);
        Toolbar toolbar = Toolbar.getInstance();
        this.content = toolbar.getTextString();
        this.font = toolbar.getSelectedFont();
        this.size = toolbar.getSelectedSize();
    }

        // 新增：带参数的构造函数（用于修改属性）
    public TextShape(int x1, int y1, String content, Font font, int size, Color color) {
        super(x1, y1, color);
        this.content = content;
        this.font = font;
        this.size = size;
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D p = (Graphics2D) g;
        p.setColor(this.selectedColor);
        p.setFont(this.font.deriveFont((float) size));
        p.drawString(this.content, x1, y1);

                // 新增：绘制选中框
        if (selected) {
            Rectangle bounds = getBounds();
            p.setColor(Color.BLUE);
            p.setStroke(new java.awt.BasicStroke(1));
            p.drawRect(bounds.x, bounds.y, bounds.width, bounds.height);
        }
    }

    // 新增：获取选中颜色
    public Color getSelectedColor() {
        return this.selectedColor;
    }


// 新增：获取边界矩形
    @Override
    public Rectangle getBounds() {
        // // 简单估算文本大小
        // int textWidth = content.length() * size / 2;
        // int textHeight = size;
        // return new Rectangle(x1, y1 - textHeight, textWidth, textHeight);
            // 使用更精确的文本边界计算
        java.awt.FontMetrics metrics = java.awt.Toolkit.getDefaultToolkit().getFontMetrics(
            font.deriveFont((float) size));
        int textWidth = metrics.stringWidth(content);
        int textHeight = metrics.getHeight();
        return new Rectangle(x1, y1 - textHeight + metrics.getDescent(), textWidth, textHeight);
    }

    // 新增：判断点是否在文本内
    @Override
    public boolean contains(int x, int y) {
        return getBounds().contains(x, y);
    }

    // 新增：移动文本
    @Override
    public void move(int dx, int dy) {
        this.x1 += dx;
        this.y1 += dy;
    }

    // 新增：获取和设置文本内容
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    // 新增：获取和设置字体
    public Font getFont() {
        return font;
    }

    public void setFont(Font font) {
        this.font = font;
    }

    // 新增：获取和设置字号
    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }


}