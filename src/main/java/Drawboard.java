// import javax.swing.JPanel;
// import javax.swing.JScrollPane;
// import javax.swing.JFrame;
// import javax.swing.JLabel;

// import java.awt.*;

// import javax.imageio.ImageIO;
// import javax.swing.BorderFactory;
// import javax.swing.JFileChooser;
// import javax.swing.JOptionPane;
// import javax.swing.filechooser.FileNameExtensionFilter;

// import java.awt.image.BufferedImage;
// import java.io.File;
// import java.awt.event.MouseEvent;
// import java.awt.event.MouseMotionListener;
// import java.awt.event.MouseListener;
// import java.awt.Graphics2D;
// import java.awt.BasicStroke;


// // 画图区域（窗口也是在该类中创建的）
// public class Drawboard extends JPanel {
//     static final long serialVersionUID = 1357997531;
//     // 同样使用单例模式
//     private static Drawboard db;
//     private BufferedImage image = null;

//     // 获得实例的静态函数
//     public static Drawboard getInstance() {
//         if (db == null) {
//             db = new Drawboard();
//         }
//         return db;
//     }

//     private Drawboard() {
//         // 为画图区域添加背景色
//         this.setBackground(Color.WHITE);
//         // 绘制窗口，设置布局，将工具栏、绘图区域（this）加入到window中并显示
//         this.drawUI();
//         // 为绘图区域添加鼠标/键盘监听
//         this.bindEvent();
//         // 不打开文件
//         image = null;
//         // 得到窗口焦点
//         this.requestFocus();
//     }

//     // private void drawUI() {
//     //     // JFrame window = new JFrame("NEU PPT编辑器");
//     //     // window.setSize(900, 675);
//     //     // window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     //     // window.setLayout(new BorderLayout());
//     //     // window.add(Toolbar.getInstance(), BorderLayout.NORTH);
//     //     // window.add(this, BorderLayout.CENTER);
//     //     // window.setVisible(true);

//     //     JFrame window = new JFrame("NEU PPT编辑器");
//     //     window.setSize(1200, 800); // 增大窗口尺寸
//     //     window.setMinimumSize(new Dimension(1000, 700)); // 支持窗口缩放
//     //     window.setLocationRelativeTo(null); // 窗口居中显示
//     //     window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     //     window.setLayout(new BorderLayout(10, 10)); // 组件间留白
//     //     window.getContentPane().setBackground(new Color(248, 249, 250)); // 浅灰背景

//     //     // 添加工具栏和绘图区
//     //     Toolbar toolbar = Toolbar.getInstance();
//     //     toolbar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // 工具栏内边距
//     //     window.add(toolbar, BorderLayout.NORTH);

//     //     // 绘图区添加边框和阴影效果
//     //     JPanel drawContainer = new JPanel(new BorderLayout());
//     //     drawContainer.setBorder(BorderFactory.createCompoundBorder(
//     //         BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
//     //         BorderFactory.createEmptyBorder(10, 10, 10, 10)
//     //     ));
//     //     drawContainer.setBackground(Color.WHITE);
//     //     drawContainer.add(this, BorderLayout.CENTER);
//     //     window.add(drawContainer, BorderLayout.CENTER);

//     //     window.setVisible(true);
//     // }

//     // private void drawUI() {
//     //     JFrame window = new JFrame("NEU PPT 制作工具");
//     //     window.setSize(1400, 800);  // 增大窗口尺寸
//     //     window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     //     window.setLayout(new BorderLayout());
        
//     //     // 设置窗口图标（可选）
//     //     try {
//     //         window.setIconImage(ImageIO.read(getClass().getResource("/icon.png")));
//     //     } catch (Exception e) {
//     //         // 图标不存在时不报错
//     //     }
        
//     //     // 添加顶部工具栏阴影效果
//     //     JPanel toolbarContainer = new JPanel(new BorderLayout());
//     //     toolbarContainer.add(Toolbar.getInstance(), BorderLayout.NORTH);
//     //     toolbarContainer.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)));
//     //     window.add(toolbarContainer, BorderLayout.NORTH);
        
//     //     // 绘图区美化
//     //     this.setBackground(StyleConstants.PANEL_COLOR);
//     //     this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
//     //     window.add(new JScrollPane(this), BorderLayout.CENTER);  // 增加滚动条
        
//     //     // 底部状态栏
//     //     JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
//     //     statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 200, 200)));
//     //     statusBar.setBackground(StyleConstants.BACKGROUND_COLOR);
//     //     statusBar.add(new JLabel("就绪"));
//     //     window.add(statusBar, BorderLayout.SOUTH);
        
//     //     window.setLocationRelativeTo(null);  // 窗口居中显示
//     //     window.setVisible(true);
//     // }

//     private void drawUI() {
//         JFrame window = new JFrame("NEU PPT 制作工具");
//         window.setSize(1400, 800); // 加宽窗口以容纳左侧缩略图
//         window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//         // 创建主容器（左右布局）
//         JPanel mainContainer = new JPanel(new BorderLayout());

//         // 左侧：缩略图面板
//         ThumbnailPanel thumbnailPanel = new ThumbnailPanel();
//         mainContainer.add(thumbnailPanel, BorderLayout.WEST);

//         // 顶部：工具栏
//         JPanel toolbarContainer = new JPanel(new BorderLayout());
//         toolbarContainer.add(Toolbar.getInstance(), BorderLayout.NORTH);
//         toolbarContainer.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)));
//         mainContainer.add(toolbarContainer, BorderLayout.NORTH);

//         // 中间：编辑区（关联当前页面）
//         this.setBackground(StyleConstants.PANEL_COLOR);
//         this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
//         mainContainer.add(new JScrollPane(this), BorderLayout.CENTER);

//         // 底部：状态栏
//         JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
//         statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 200, 200)));
//         statusBar.setBackground(StyleConstants.BACKGROUND_COLOR);
//         statusBar.add(new JLabel("当前页: 1/" + PPTManager.getInstance().getAllPages().size()));
//         mainContainer.add(statusBar, BorderLayout.SOUTH);

//         window.setContentPane(mainContainer);
//         window.setLocationRelativeTo(null);
//         window.setVisible(true);
//     }

//     private void bindEvent() {
//         // 得到监听器实例
//         EventListener el = EventListener.getInstance();
//         // 添加鼠标/鼠标移动/键盘的监听器
//         // （因为el实现了鼠标MouseListener、鼠标移动MouseMotionListener、键盘KeyListener的接口，所以可以这样写）
//         this.addMouseListener(el);
//         this.addMouseMotionListener(el);
//         this.addKeyListener(el);
//         // 将绘图区域的“笔”传给监听器，在监听器内进行绘制
//         el.setPen(this.getGraphics());
//     }

//     public void paint(Graphics p) {
//         // 该函数是窗口大小变化时自动调用的函数，其中的p默认是this.getGraphics()（也就是绘图区域的画笔）
//         // 为父类重新绘制（即添加背景色）
//         super.paint(p);
//         // 如果读取了图片，则先把图片画上
//         if (image != null) {
//             p.drawImage(image, 0, 0, null);
//         }
//         EventListener el = EventListener.getInstance();
//         // 遍历绘图历史，绘制该图形
//         for (Shape item : el.getHistory()) {
//             item.draw(p);
//         }
//     }

//     // 保存为图片
//     public void savePanelAsImage() {
//         JFileChooser fileChooser = new JFileChooser();
//         fileChooser.setSelectedFile(new File("saved.png"));
//         fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
//         int result = fileChooser.showSaveDialog(null);
//         if (result == JFileChooser.APPROVE_OPTION) {
//             File file = fileChooser.getSelectedFile();
//             // String.split的参数是正则表达式，为了匹配纯文本的.需要把参数用方括号括起来
//             String[] tmp = file.getName().split("[.]");
//             if (tmp.length <= 1) {
//                 JOptionPane.showMessageDialog(null, "保存文件没有拓展名，保存失败...");
//                 return;
//             }
//             String extension = tmp[tmp.length - 1];
//             // HELP:文档内说imageio支持jpg，但本地测试保存无反应
//             if (!extension.equals("png") && !extension.equals("jpg")) {
//                 JOptionPane.showMessageDialog(null, "拓展名非法（允许使用：png/jpg），保存失败...");
//                 return;
//             }
//             Dimension imageSize = this.getSize();
//             BufferedImage image = new BufferedImage(imageSize.width, imageSize.height, BufferedImage.TYPE_INT_ARGB);
//             Graphics2D graphics = image.createGraphics();
//             this.paint(graphics);
//             graphics.dispose();
//             try {
//                 ImageIO.write(image, extension, file);
//             } catch (Exception e) {
//                 e.printStackTrace();
//             }
//         }
//     }

//     public void savePanelAsPPT(String folder, String fileName) {
//         if (fileName == null || fileName.trim().isEmpty()) {
//             JOptionPane.showMessageDialog(null, "文件名不能为空，保存失败...");
//             return;
//         }

//         // 自动补全扩展名，如果没有指定扩展名，默认保存为 .png
//         String[] tmp = fileName.split("[.]");
//         String extension;
//         if (tmp.length <= 1) {
//             fileName += ".png";
//             extension = "png";
//         } else {
//             extension = tmp[tmp.length - 1];
//         }

//         // 验证扩展名是否合法（仅支持 png 和 jpg）
//         if (!extension.equals("png") && !extension.equals("jpg")) {
//             JOptionPane.showMessageDialog(null, "拓展名非法（允许使用：png/jpg），保存失败...");
//             return;
//         }

//         // 获取当前工作目录
//         File file = new File(folder, fileName);

//         // 创建图像并渲染面板内容
//         Dimension imageSize = this.getSize();
//         BufferedImage image = new BufferedImage(imageSize.width, imageSize.height, BufferedImage.TYPE_INT_ARGB);
//         Graphics2D graphics = image.createGraphics();
//         this.paint(graphics);
//         graphics.dispose();

//         // 保存图像到文件
//         try {
//             ImageIO.write(image, extension, file);
//             JOptionPane.showMessageDialog(null, "图像已成功保存到当前路径：" + file.getAbsolutePath());
//             EventListener.getInstance().clear(true);
//         } catch (Exception e) {
//             e.printStackTrace();
//             JOptionPane.showMessageDialog(null, "保存失败，发生异常...");
//         }
//     }

//     // 从图片打开
//     public void loadImageToPanel() {
//         JFileChooser fileChooser = new JFileChooser();
//         fileChooser.setFileFilter(new FileNameExtensionFilter("images", "*.png", "*.jpg"));
//         int result = fileChooser.showOpenDialog(null);
//         if (result != JFileChooser.APPROVE_OPTION) {
//             return;
//         }
//         String filePath = fileChooser.getSelectedFile().getAbsolutePath();
//         try {
//             // 读取该张图片
//             image = ImageIO.read(new File(filePath));
//             // 清除所有历史
//             EventListener.getInstance().clear(false);
//         } catch (Exception e) {
//             e.printStackTrace();
//             return;
//         }
//     }

//     public void clearFile() {
//         // 移除内部的图片缓存
//         this.image = null;
//     }
// }



//     @Override
//     protected void paintComponent(Graphics g) {
//         super.paintComponent(g);
//         // 绘制当前页面内容
//         PPTPage currentPage = PPTManager.getInstance().getCurrentPage();
//         g.drawImage(currentPage.getContent(), 0, 0, this);
//     }

//     // 示例：修改鼠标绘制逻辑（以铅笔工具为例）
//     @Override
//     public void mouseDragged(MouseEvent e) {
//         if (isDrawing) {
//             Graphics2D g = PPTManager.getInstance().getCurrentPage().getGraphics();
//             g.setColor(currentColor);
//             g.setStroke(new BasicStroke(lineWidth));
//             g.drawLine(prevX, prevY, e.getX(), e.getY());
//             prevX = e.getX();
//             prevY = e.getY();
//             repaint(); // 刷新界面
//         }
// }

// import javax.swing.JPanel;
// import javax.swing.JScrollPane;
// import javax.swing.JFrame;
// import javax.swing.JLabel;
// import javax.swing.BorderFactory;
// import javax.swing.JFileChooser;
// import javax.swing.JOptionPane;
// import javax.swing.filechooser.FileNameExtensionFilter;

// import java.awt.*;
// import java.awt.event.MouseEvent;
// import java.awt.event.MouseMotionListener;
// import java.awt.event.MouseListener;
// import java.awt.event.KeyListener;
// import java.awt.image.BufferedImage;
// import java.io.File;
// import javax.imageio.ImageIO;

// // 画图区域（实现鼠标监听接口以处理绘制逻辑）
// public class Drawboard extends JPanel {
//     static final long serialVersionUID = 1357997531;
//     // 单例模式实例
//     private static Drawboard db;
//     private BufferedImage image = null;
    
//     // 绘制相关变量
//     private boolean isDrawing = false; // 是否正在绘制
//     private Color currentColor = Color.BLACK; // 当前画笔颜色
//     private int lineWidth = 1; // 线条粗细
//     private int prevX, prevY; // 上一次鼠标位置

//     // 获得实例的静态函数
//     public static Drawboard getInstance() {
//         if (db == null) {
//             db = new Drawboard();
//         }
//         return db;
//     }

//     private Drawboard() {
//         // 为画图区域添加背景色
//         this.setBackground(StyleConstants.PANEL_COLOR);
//         // 绘制窗口并设置布局
//         this.drawUI();
//         // 绑定事件监听
//         this.bindEvent();
//         // 初始化图片为null
//         image = null;
//         // 获取焦点
//         this.requestFocus();
//     }

//     private void drawUI() {
//         JFrame window = new JFrame("NEU PPT 制作工具");
//         window.setSize(1400, 800); // 窗口尺寸
//         window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

//         // 主容器（左右布局）
//         JPanel mainContainer = new JPanel(new BorderLayout());

//         // 左侧：缩略图面板
//         ThumbnailPanel thumbnailPanel = new ThumbnailPanel();
//         mainContainer.add(thumbnailPanel, BorderLayout.WEST);

//         // 顶部：工具栏
//         JPanel toolbarContainer = new JPanel(new BorderLayout());
//         toolbarContainer.add(Toolbar.getInstance(), BorderLayout.NORTH);
//         toolbarContainer.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)));
//         mainContainer.add(toolbarContainer, BorderLayout.NORTH);

//         // 中间：编辑区
//         this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
//         mainContainer.add(new JScrollPane(this), BorderLayout.CENTER);

//         // 底部：状态栏
//         JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
//         statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 200, 200)));
//         statusBar.setBackground(StyleConstants.BACKGROUND_COLOR);
//         statusBar.add(new JLabel("当前页: 1/" + PPTManager.getInstance().getAllPages().size()));
//         mainContainer.add(statusBar, BorderLayout.SOUTH);

//         window.setContentPane(mainContainer);
//         window.setLocationRelativeTo(null); // 居中显示
//         window.setVisible(true);
//     }

//     private void bindEvent() {
//         EventListener el = EventListener.getInstance();
//         // 使用 EventListener 来处理所有事件
//         this.addMouseListener(el);
//         this.addMouseMotionListener(el);
//         this.addKeyListener(el);
//         // 恢复原来的 pen 设置
//         el.setPen(this.getGraphics());
//     }

//     // 重写绘制方法（Swing推荐使用paintComponent）
//     @Override
//     protected void paintComponent(Graphics g) {
//         super.paintComponent(g);
//         // 绘制当前页面内容
//         PPTPage currentPage = PPTManager.getInstance().getCurrentPage();
//         g.drawImage(currentPage.getContent(), 0, 0, this);
//     }

//     // 鼠标拖动时绘制（铅笔工具逻辑）
    


//     // 以下为接口必须实现的方法（未使用时留空）
//     @Override
//     public void mouseMoved(MouseEvent e) {}
//     @Override
//     public void mouseClicked(MouseEvent e) {}
//     @Override
//     public void mouseEntered(MouseEvent e) {}
//     @Override
//     public void mouseExited(MouseEvent e) {}

//     // 保存为图片
//     public void savePanelAsImage() {
//         JFileChooser fileChooser = new JFileChooser();
//         fileChooser.setSelectedFile(new File("saved.png"));
//         fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
//         int result = fileChooser.showSaveDialog(null);
//         if (result == JFileChooser.APPROVE_OPTION) {
//             File file = fileChooser.getSelectedFile();
//             String[] tmp = file.getName().split("[.]");
//             if (tmp.length <= 1) {
//                 JOptionPane.showMessageDialog(null, "保存文件没有拓展名，保存失败...");
//                 return;
//             }
//             String extension = tmp[tmp.length - 1];
//             if (!extension.equals("png") && !extension.equals("jpg")) {
//                 JOptionPane.showMessageDialog(null, "拓展名非法（允许使用：png/jpg），保存失败...");
//                 return;
//             }
//             Dimension imageSize = this.getSize();
//             BufferedImage image = new BufferedImage(imageSize.width, imageSize.height, BufferedImage.TYPE_INT_ARGB);
//             Graphics2D graphics = image.createGraphics();
//             this.paint(graphics);
//             graphics.dispose();
//             try {
//                 ImageIO.write(image, extension, file);
//             } catch (Exception e) {
//                 e.printStackTrace();
//             }
//         }
//     }

//     public void savePanelAsPPT(String folder, String fileName) {
//         if (fileName == null || fileName.trim().isEmpty()) {
//             JOptionPane.showMessageDialog(null, "文件名不能为空，保存失败...");
//             return;
//         }

//         String[] tmp = fileName.split("[.]");
//         String extension;
//         if (tmp.length <= 1) {
//             fileName += ".png";
//             extension = "png";
//         } else {
//             extension = tmp[tmp.length - 1];
//         }

//         if (!extension.equals("png") && !extension.equals("jpg")) {
//             JOptionPane.showMessageDialog(null, "拓展名非法（允许使用：png/jpg），保存失败...");
//             return;
//         }

//         File file = new File(folder, fileName);
//         Dimension imageSize = this.getSize();
//         BufferedImage image = new BufferedImage(imageSize.width, imageSize.height, BufferedImage.TYPE_INT_ARGB);
//         Graphics2D graphics = image.createGraphics();
//         this.paint(graphics);
//         graphics.dispose();

//         try {
//             ImageIO.write(image, extension, file);
//             JOptionPane.showMessageDialog(null, "图像已成功保存到：" + file.getAbsolutePath());
//             EventListener.getInstance().clear(true);
//         } catch (Exception e) {
//             e.printStackTrace();
//             JOptionPane.showMessageDialog(null, "保存失败，发生异常...");
//         }
//     }

//     // 从图片打开
//     public void loadImageToPanel() {
//         JFileChooser fileChooser = new JFileChooser();
//         fileChooser.setFileFilter(new FileNameExtensionFilter("images", "*.png", "*.jpg"));
//         int result = fileChooser.showOpenDialog(null);
//         if (result != JFileChooser.APPROVE_OPTION) {
//             return;
//         }
//         String filePath = fileChooser.getSelectedFile().getAbsolutePath();
//         try {
//             image = ImageIO.read(new File(filePath));
//             EventListener.getInstance().clear(false);
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }

//     public void clearFile() {
//         this.image = null;
//     }

//     // 以下为设置绘制属性的方法（供外部调用）
//     public void setCurrentColor(Color color) {
//         this.currentColor = color;
//     }

//     public void setLineWidth(int width) {
//         this.lineWidth = width;
//     }
// }

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.BorderFactory;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

// 画图区域 - 恢复原始的事件处理机制
public class Drawboard extends JPanel {
    static final long serialVersionUID = 1357997531;
    // 同样使用单例模式
    private static Drawboard db;
    private BufferedImage image = null;

    // 获得实例的静态函数
    public static Drawboard getInstance() {
        if (db == null) {
            db = new Drawboard();
        }
        return db;
    }

    private Drawboard() {
        // 为画图区域添加背景色
        this.setBackground(StyleConstants.PANEL_COLOR);
        // 绘制窗口并设置布局
        this.drawUI();
        // 绑定事件监听 - 使用 EventListener 单例
        this.bindEvent();
        // 初始化图片为null
        image = null;
        // 获取焦点
        this.requestFocus();
    }

    private void drawUI() {
        JFrame window = new JFrame("NEU PPT 制作工具");
        window.setSize(1106, 757); // 窗口尺寸
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 主容器（左右布局）
        JPanel mainContainer = new JPanel(new BorderLayout());

        // --- 修改开始：左侧缩略图区域 ---
        ThumbnailPanel thumbnailPanel = ThumbnailPanel.getInstance();
        // 给缩略图加上滚动条
        JScrollPane scrollPane = new JScrollPane(thumbnailPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER); // 禁用水平滚动
        scrollPane.setPreferredSize(new Dimension(200, 0)); // 设置左侧栏宽度
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // 增加滚动速度
        mainContainer.add(scrollPane, BorderLayout.WEST);

        // 顶部：工具栏
        JPanel toolbarContainer = new JPanel(new BorderLayout());
        toolbarContainer.add(Toolbar.getInstance(), BorderLayout.NORTH);
        toolbarContainer.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(200, 200, 200)));
        mainContainer.add(toolbarContainer, BorderLayout.NORTH);

        // 中间：编辑区
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainContainer.add(new JScrollPane(this), BorderLayout.CENTER);

        // 底部：状态栏
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(200, 200, 200)));
        statusBar.setBackground(StyleConstants.BACKGROUND_COLOR);
        statusBar.add(new JLabel("当前页: 1/" + PPTManager.getInstance().getAllPages().size()));
        mainContainer.add(statusBar, BorderLayout.SOUTH);

        window.setContentPane(mainContainer);
        window.setLocationRelativeTo(null); // 居中显示
        window.setVisible(true);
    }

    private void bindEvent() {
        // 得到监听器实例
        EventListener el = EventListener.getInstance();
        // 添加鼠标/鼠标移动/键盘的监听器
        // 关键修改：使用 EventListener 来处理所有事件
        this.addMouseListener(el);
        this.addMouseMotionListener(el);
        this.addKeyListener(el);
        // 将绘图区域的"笔"传给监听器，在监听器内进行绘制
        el.setPen(this.getGraphics());
    }

    // 关键修改：使用 paintComponent 而不是 paint
    // @Override
    // public void paint(Graphics p) {
    //     // 该函数是窗口大小变化时自动调用的函数
    //     // 为父类重新绘制（即添加背景色）
    //     super.paint(p);
    //     // 如果读取了图片，则先把图片画上
    //     if (image != null) {
    //         p.drawImage(image, 0, 0, null);
    //     }
    //     EventListener el = EventListener.getInstance();
    //     // 遍历绘图历史，绘制该图形
    //     for (Shape item : el.getHistory()) {
    //         item.draw(p);
    //     }
    // }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // 如果读取了图片，则先把图片画上
        if (image != null) {
            g.drawImage(image, 0, 0, null);
        }
        EventListener el = EventListener.getInstance();
        // 遍历绘图历史，绘制该图形
        for (Shape item : el.getHistory()) {
            item.draw(g);
        }
    }

    // 保存为图片
    public void savePanelAsImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setSelectedFile(new File("saved.png"));
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        int result = fileChooser.showSaveDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            String[] tmp = file.getName().split("[.]");
            if (tmp.length <= 1) {
                JOptionPane.showMessageDialog(null, "保存文件没有拓展名，保存失败...");
                return;
            }
            String extension = tmp[tmp.length - 1];
            if (!extension.equals("png") && !extension.equals("jpg")) {
                JOptionPane.showMessageDialog(null, "拓展名非法（允许使用：png/jpg），保存失败...");
                return;
            }
            Dimension imageSize = this.getSize();
            BufferedImage image = new BufferedImage(imageSize.width, imageSize.height, BufferedImage.TYPE_INT_ARGB);
            Graphics2D graphics = image.createGraphics();
            this.paint(graphics);
            graphics.dispose();
            try {
                ImageIO.write(image, extension, file);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void savePanelAsPPT(String folder, String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "文件名不能为空，保存失败...");
            return;
        }

        String[] tmp = fileName.split("[.]");
        String extension;
        if (tmp.length <= 1) {
            fileName += ".png";
            extension = "png";
        } else {
            extension = tmp[tmp.length - 1];
        }

        if (!extension.equals("png") && !extension.equals("jpg")) {
            JOptionPane.showMessageDialog(null, "拓展名非法（允许使用：png/jpg），保存失败...");
            return;
        }

        File file = new File(folder, fileName);
        Dimension imageSize = this.getSize();
        BufferedImage image = new BufferedImage(imageSize.width, imageSize.height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = image.createGraphics();
        this.paintComponent(graphics);
        graphics.dispose();

        try {
            ImageIO.write(image, extension, file);
            JOptionPane.showMessageDialog(null, "图像已成功保存到：" + file.getAbsolutePath());
            EventListener.getInstance().clear(true);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "保存失败，发生异常...");
        }
    }

    // 从图片打开
    public void loadImageToPanel() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("images", "*.png", "*.jpg"));
        int result = fileChooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }
        String filePath = fileChooser.getSelectedFile().getAbsolutePath();
        try {
            image = ImageIO.read(new File(filePath));
            EventListener.getInstance().clear(false);
            repaint(); // 添加重绘
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clearFile() {
        this.image = null;
    }
}