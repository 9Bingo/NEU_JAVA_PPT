import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.Rectangle;
import java.awt.Color;

// 该类可以根据选择操作操作的不同绘制不同种类的图
public class MultiShape extends Shape {
    private int x2, y2;

    public MultiShape(int x1, int y1, int x2, int y2) {
        super(x1, y1);
        this.x2 = x2;
        this.y2 = y2;
    }

    @Override
    public void draw(Graphics g) {
        Graphics2D p = (Graphics2D) g;
        // p.setColor(this.selectedColor);
        // p.setStroke(new BasicStroke(this.width));
        p.setStroke(createStroke()); // 使用统一的笔画创建方法
        this.innerDraw(p);
                // 新增：绘制选中框
        if (selected) {
            drawSelectionBox(p);
        }
    }

        // 新增：创建笔画（支持虚线）
    private BasicStroke createStroke() {
        if (dashPattern != null) {
            return new BasicStroke(this.width, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 10.0f, dashPattern, 0.0f);
        } else {
            return new BasicStroke(this.width);
        }
    }

    // 新增：绘制选中框
    private void drawSelectionBox(Graphics2D p) {
        p.setColor(Color.BLUE);
        p.setStroke(new BasicStroke(1));
        Rectangle bounds = getBounds();
        p.drawRect(bounds.x, bounds.y, bounds.width, bounds.height);
        
        // 绘制控制点
        int handleSize = 6;
        p.fillRect(bounds.x - handleSize/2, bounds.y - handleSize/2, handleSize, handleSize);
        p.fillRect(bounds.x + bounds.width - handleSize/2, bounds.y - handleSize/2, handleSize, handleSize);
        p.fillRect(bounds.x - handleSize/2, bounds.y + bounds.height - handleSize/2, handleSize, handleSize);
        p.fillRect(bounds.x + bounds.width - handleSize/2, bounds.y + bounds.height - handleSize/2, handleSize, handleSize);
    }


    private void swap() {
        // 保证x1<=x2,y1<=y2，在绘制矩形、圆时需要
        if (x1 > x2) {
            int tmp = x1;
            x1 = x2;
            x2 = tmp;
        }
        if (y1 > y2) {
            int tmp = y1;
            y1 = y2;
            y2 = tmp;
        }
    }

    private void innerDraw(Graphics p) {
        switch (this.operation) {
            case "铅笔":
            case "直线":
                p.setColor(this.selectedColor);
                p.drawLine(x1, y1, x2, y2);
                break;
            case "矩形":
                // this.swap();
                // p.drawRect(x1, y1, x2 - x1, y2 - y1);
                // break;
                this.swap();
                if (this.filled) {
                    p.setColor(this.fillColor);
                    p.fillRect(x1, y1, x2 - x1, y2 - y1);
                }
                p.setColor(this.selectedColor);
                p.drawRect(x1, y1, x2 - x1, y2 - y1);
                break;
            case "圆":
                // this.swap();
                // p.drawOval(x1, y1, x2 - x1, y2 - y1);
                // break;
                this.swap();
                if (this.filled) {
                    p.setColor(this.fillColor);
                    p.fillOval(x1, y1, x2 - x1, y2 - y1);
                }
                p.setColor(this.selectedColor);
                p.drawOval(x1, y1, x2 - x1, y2 - y1);
                break;
        }
    }


    // 新增：获取边界矩形
    @Override
    public Rectangle getBounds() {
        int minX = Math.min(x1, x2);
        int minY = Math.min(y1, y2);
        int maxX = Math.max(x1, x2);
        int maxY = Math.max(y1, y2);
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }

    // 新增：判断点是否在图形内
    @Override
    public boolean contains(int x, int y) {
        return getBounds().contains(x, y);
    }

    // 新增：移动图形
    @Override
    public void move(int dx, int dy) {
        this.x1 += dx;
        this.y1 += dy;
        this.x2 += dx;
        this.y2 += dy;
    }

    // 新增：调整大小
    public void resize(int handleIndex, int newX, int newY) {
        switch (handleIndex) {
            case 0: // 左上
                x1 = newX;
                y1 = newY;
                break;
            case 1: // 右上
                x2 = newX;
                y1 = newY;
                break;
            case 2: // 左下
                x1 = newX;
                y2 = newY;
                break;
            case 3: // 右下
                x2 = newX;
                y2 = newY;
                break;
        }
    }

    // 新增：获取控制点索引
    public int getHandleIndex(int x, int y) {
        Rectangle bounds = getBounds();
        int handleSize = 6;
        int halfHandle = handleSize / 2;
        
        Rectangle[] handles = {
            new Rectangle(bounds.x - halfHandle, bounds.y - halfHandle, handleSize, handleSize),
            new Rectangle(bounds.x + bounds.width - halfHandle, bounds.y - halfHandle, handleSize, handleSize),
            new Rectangle(bounds.x - halfHandle, bounds.y + bounds.height - halfHandle, handleSize, handleSize),
            new Rectangle(bounds.x + bounds.width - halfHandle, bounds.y + bounds.height - halfHandle, handleSize, handleSize)
        };
        
        for (int i = 0; i < handles.length; i++) {
            if (handles[i].contains(x, y)) {
                return i;
            }
        }
        return -1;
    }


}