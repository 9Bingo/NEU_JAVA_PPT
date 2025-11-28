import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ThumbnailPanel extends JPanel {
    private static ThumbnailPanel instance;
    private final int THUMB_WIDTH = 160;  // 缩略图宽度
    private final int THUMB_HEIGHT = 120; // 缩略图高度
    private final int GAP = 15;           // 间距

    // 单例模式，方便其他类调用刷新
    public static ThumbnailPanel getInstance() {
        if (instance == null) {
            instance = new ThumbnailPanel();
        }
        return instance;
    }

    public ThumbnailPanel() {
        // 设置布局为垂直列表
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBackground(new Color(230, 230, 230)); // 浅灰背景
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // 初始化时加载列表
        refreshThumbnails();
    }

    // 核心方法：刷新缩略图列表
    public void refreshThumbnails() {
        this.removeAll(); // 清除旧的缩略图
        
        List<PPTPage> pages = PPTManager.getInstance().getAllPages();
        int currentIndex = PPTManager.getInstance().getCurrentPageIndex();

        for (int i = 0; i < pages.size(); i++) {
            PPTPage page = pages.get(i);
            int index = i; // 用于匿名内部类

            // 创建单个缩略图组件
            JPanel itemPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                    // 1. 绘制缩略图内容
                    Image thumb = page.getThumbnail(THUMB_WIDTH, THUMB_HEIGHT);
                    int x = (getWidth() - thumb.getWidth(null)) / 2;
                    int y = (getHeight() - thumb.getHeight(null)) / 2;
                    g2d.drawImage(thumb, x, y, null);

                    // 2. 绘制选中状态的边框
                    if (index == currentIndex) {
                        g2d.setColor(new Color(51, 153, 255)); // 选中颜色（蓝色）
                        g2d.setStroke(new BasicStroke(3));
                        g2d.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
                    } else {
                        g2d.setColor(Color.LIGHT_GRAY);
                        g2d.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
                    }
                    
                    // 3. 绘制页码
                    g2d.setColor(Color.BLACK);
                    g2d.drawString(String.valueOf(index + 1), 5, 15);
                }
            };

            // 设置组件属性
            itemPanel.setPreferredSize(new Dimension(THUMB_WIDTH + 10, THUMB_HEIGHT + 10));
            itemPanel.setMaximumSize(new Dimension(THUMB_WIDTH + 10, THUMB_HEIGHT + 10));
            itemPanel.setBackground(Color.WHITE);
            itemPanel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            // 添加点击事件：切换页面
            itemPanel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    // 获取管理器和监听器实例
                    PPTManager manager = PPTManager.getInstance();
                    EventListener listener = EventListener.getInstance();
                    
                    // ================= 核心修改开始 =================
                    
                    // 1. 【存旧】：在切换前，保存当前画板上的状态到“旧页面”对象中
                    PPTPage oldPage = manager.getCurrentPage();
                    // 保存一份当前图形列表的副本到 Page 对象中
                    oldPage.setShapes(new java.util.ArrayList<>(listener.getHistory()));
                    // 同时更新旧页面的缩略图图片（不然缩略图一直是白的）
                    oldPage.updateContentFromShapes();

                    // 2. 【切换】：更新索引
                    manager.setCurrentPageIndex(index);
                    
                    // 3. 【取新】：获取新页面，并把它存的图形加载到画板（EventListener）里
                    PPTPage newPage = manager.getCurrentPage();
                    // 先清空画板当前显示的历史
                    listener.clear(false); // false表示不清除背景文件(如果有的话)
                    // 如果新页面有数据，就加载进去
                    if (newPage.getShapes() != null) {
                        listener.getHistory().addAll(newPage.getShapes());
                    }
                    
                    // ================= 核心修改结束 =================

                    // 4. 刷新画板显示新内容
                    Drawboard.getInstance().repaint();
                    
                    // 5. 刷新缩略图列表（更新选中框和缩略图内容）
                    refreshThumbnails();
                }
            });

            this.add(itemPanel);
            this.add(Box.createVerticalStrut(GAP)); // 添加垂直间距
        }

        this.revalidate();
        this.repaint();
    }
}