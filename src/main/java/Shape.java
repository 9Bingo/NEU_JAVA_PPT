import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;


// 基本图形的抽象类（橡皮擦类和多图形类都从该类继承）
public abstract class Shape {
    protected int x1, y1;
    protected static final EventListener el = EventListener.getInstance();
    protected Color selectedColor; // 边框颜色1
    protected Color fillColor;     // 新增：填充颜色
    protected String operation;
    protected int width;
    protected boolean filled;      // 新增：是否填充
    protected boolean selected = false; // 新增：是否被选中
    protected float[] dashPattern = null; // 新增：虚线模式

    public Shape(int x1, int y1) {
        selectedColor = el.getSelectedColor();
        fillColor = el.getFillColor(); // 新增
        operation = el.getOperation();
        width = el.getWidth();
        filled = el.isFilled();    // 新增
        this.x1 = x1;
        this.y1 = y1;
    }

    public Shape(int x1, int y1, Color customColor) {
        this(x1, y1);
        selectedColor = customColor;
        fillColor = customColor; // 默认填充色与边框色相同
    }
    
    // 新增：设置边框颜色
    public void setSelectedColor(Color selectedColor) {
        this.selectedColor = selectedColor;
    }

    // 新增：设置填充颜色的方法
    public void setFillColor(Color fillColor) {
        this.fillColor = fillColor;
    }
    
    // 新增：设置是否填充的方法
    public void setFilled(boolean filled) {
        this.filled = filled;
    }


    // 新增：设置选中状态
    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    // 新增：设置虚线模式
    public void setDashPattern(float[] dashPattern) {
        this.dashPattern = dashPattern;
    }

    // 新增：获取边界矩形（用于选择和移动）
    public abstract Rectangle getBounds();

    // 新增：移动图形
    public void move(int dx, int dy) {
        this.x1 += dx;
        this.y1 += dy;
    }

    // 新增：判断点是否在图形内（用于选择）
    public abstract boolean contains(int x, int y);


    public abstract void draw(Graphics p);

    public void refresh() {
    }

}