import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.ArrayList; // 新增
import java.util.List;      // 新增


// PPT页面模型类
public class PPTPage {
    private BufferedImage content; // 页面内容（用于绘制）
    private int width;  // 页面宽度
    private int height; // 页面高度

    // --- 新增：用来存储这一页所有的图形 ---
    private List<Shape> shapes = new ArrayList<>();
    // 新增：存储图片形状
    private List<ImageShape> imageShapes = new ArrayList<>();


    // 新增：添加图片形状
    public void addImageShape(ImageShape imageShape) {
        imageShapes.add(imageShape);
    }

    // 新增：获取图片形状列表
    public List<ImageShape> getImageShapes() {
        return imageShapes;
    }


    public PPTPage(int width, int height) {
        this.width = width;
        this.height = height;
        this.content = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        // 初始化把背景涂白，不然缩略图可能是黑的
        Graphics2D g = content.createGraphics();
        g.setColor(java.awt.Color.WHITE);
        g.fillRect(0, 0, width, height);
        g.dispose();
    }

    // --- 新增：获取和设置图形列表的方法 ---
    public List<Shape> getShapes() {
        return shapes;
    }

    public void setShapes(List<Shape> shapes) {
        this.shapes = shapes;
    }


    // --- 新增：更新缩略图内容 ---
    // 当我们离开这一页时，把图形画到图片上，这样缩略图才能显示内容
    public void updateContentFromShapes() {
        Graphics2D g = content.createGraphics();
        // 1. 先清空背景（涂白）
        g.setColor(java.awt.Color.WHITE);
        g.fillRect(0, 0, width, height);
        // 2. 把所有图形画上去
        if (shapes != null) {
            for (Shape shape : shapes) {
                shape.draw(g);
            }
        }
         // 3. 绘制图片形状
        for (ImageShape imageShape : imageShapes) {
            imageShape.draw(g);
        }
        g.dispose();
    }
    // 获取页面绘制上下文
    public Graphics2D getGraphics() {
        return content.createGraphics();
    }

    // 获取页面内容图片
    public BufferedImage getContent() {
        return content;
    }

    // 生成缩略图（按比例缩小）
    public Image getThumbnail(int maxWidth, int maxHeight) {
        double scale = Math.min(
            (double) maxWidth / width,
            (double) maxHeight / height
        );
        int thumbWidth = (int) (width * scale);
        int thumbHeight = (int) (height * scale);
        return content.getScaledInstance(thumbWidth, thumbHeight, Image.SCALE_SMOOTH);
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
}