import javax.swing.*;
import java.awt.*;


public class Colorlist extends JPanel {
    static final long serialVersionUID = 1471001741;
    private JLabel colorModeLabel;


    public Colorlist() {
        EventListener el = EventListener.getInstance();
        this.setLayout(new GridLayout(2, 4, 5, 5));
        this.setBackground(null);
        
        // 颜色数组增加更多选项
        Color[] colorArray = { 
            Color.BLACK, Color.BLUE, Color.YELLOW, Color.GREEN, 
            Color.PINK, Color.RED, Color.CYAN, Color.GRAY,
            Color.DARK_GRAY, Color.LIGHT_GRAY, Color.MAGENTA, 
            new Color(128, 0, 0), new Color(0, 128, 0), new Color(0, 0, 128)
        };
        
        for (Color item : colorArray) {
            JButton tmp = createColorButton(item);
            tmp.addActionListener(el);
            this.add(tmp);
        }
        
        // 自定义颜色按钮
        JButton customColor = createColorButton(Color.WHITE);
        customColor.addActionListener(el);
        customColor.addActionListener(e -> {
            Color selectedColor = JColorChooser.showDialog(null, "自定义颜色", Color.BLACK);
            if (selectedColor != null) {
                customColor.setBackground(selectedColor);
            }
        });
        this.add(customColor);

        
    }
    
    // 创建带样式的颜色按钮
    private JButton createColorButton(Color color) {
        JButton button = new JButton();
        button.setBackground(color);
        button.setPreferredSize(new Dimension(24, 24));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(4, 4, 4, 4)
        ));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }
}