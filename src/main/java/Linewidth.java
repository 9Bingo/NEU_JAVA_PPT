import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.BorderFactory;
import java.awt.Dimension;
import java.awt.Font; 
// // 调整线宽
// public class Linewidth extends JPanel {
//     private static final long serialVersionUID = 15100151;

//     public Linewidth() {
//         this.add(new JLabel("线条粗细"));
//         JSlider slider = new JSlider(1, 9, 1);
//         slider.setMajorTickSpacing(4);
//         slider.setMinorTickSpacing(1);
//         slider.setPaintTicks(true);
//         EventListener el = EventListener.getInstance();
//         slider.addChangeListener(el);
//         this.add(slider);
//     }
// }

public class Linewidth extends JPanel {
    private static final long serialVersionUID = 15100151;

    public Linewidth() {
        this.setBackground(null);
        this.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));
        
        JLabel label = new JLabel("线条粗细:");
        label.setFont(StyleConstants.MAIN_FONT);
        label.setForeground(StyleConstants.TEXT_COLOR);
        this.add(label);
        
        JSlider slider = new JSlider(1, 9, 1);
        slider.setMajorTickSpacing(4);
        slider.setMinorTickSpacing(1);
        slider.setPaintTicks(true);
        slider.setPreferredSize(new Dimension(120, 25));
        slider.setFont(StyleConstants.MAIN_FONT);
        
        EventListener el = EventListener.getInstance();
        slider.addChangeListener(el);
        this.add(slider);
    }
}