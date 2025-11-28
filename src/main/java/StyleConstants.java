import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;


// StyleConstants.java - 统一管理样式常量
public class StyleConstants {
    // 颜色方案
    public static final Color PRIMARY_COLOR = new Color(44, 62, 80);      // 深蓝主色
    public static final Color SECONDARY_COLOR = new Color(52, 152, 219);  // 亮蓝辅助色
    public static final Color BACKGROUND_COLOR = new Color(245, 247, 249); // 浅灰背景
    public static final Color PANEL_COLOR = Color.WHITE;                  // 面板白色
    public static final Color TEXT_COLOR = new Color(51, 51, 51);         // 文本深色
    
    // 字体方案
    public static final Font MAIN_FONT = new Font("微软雅黑", Font.PLAIN, 12);
    public static final Font BUTTON_FONT = new Font("微软雅黑", Font.PLAIN, 11);
    
    // 边框与阴影
    public static final int BORDER_RADIUS = 4;
    public static final Insets BUTTON_INSETS = new Insets(5, 12, 5, 12);
}