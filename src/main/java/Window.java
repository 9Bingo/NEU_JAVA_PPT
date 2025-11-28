import javax.swing.UIManager;
import javax.swing.SwingUtilities;

public class Window {
    public static void main(String[] args) {
        // 初始化时设置默认主题（如Nimbus）
        initLookAndFeel("Nimbus");

        // 获取画图区域实例
        Drawboard.getInstance();
    }

        // 初始化外观主题的工具方法
    public static void initLookAndFeel(String themeName) {
        try {
            // 根据主题名称选择对应的LookAndFeel类
            String lookAndFeelClass;
            switch (themeName) {
                case "系统原生":
                    lookAndFeelClass = UIManager.getSystemLookAndFeelClassName();
                    break;
                case "Nimbus":
                    lookAndFeelClass = "javax.swing.plaf.nimbus.NimbusLookAndFeel";
                    break;
                case "Metal":
                    lookAndFeelClass = "javax.swing.plaf.metal.MetalLookAndFeel";
                    break;
                case "Motif":
                    lookAndFeelClass = "com.sun.java.swing.plaf.motif.MotifLookAndFeel";
                    break;
                default:
                    // 默认使用系统原生主题
                    lookAndFeelClass = UIManager.getSystemLookAndFeelClassName();
            }
            
            // 设置外观
            UIManager.setLookAndFeel(lookAndFeelClass);
        } catch (Exception e) {
            // 若主题加载失败，使用默认主题
            e.printStackTrace();
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}
