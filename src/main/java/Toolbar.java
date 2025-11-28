import java.awt.BorderLayout;
import java.util.List;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.JComponent;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;


// 该类用于构建工具栏
public class Toolbar extends JPanel {

    // 在现有字段基础上添加：
    private JButton fillToggleButton;
    private JButton borderColorButton;
    private JButton fillColorButton;
    // 单例模式
    private static Toolbar tb;
    static final long serialVersionUID = 12345;

    // 文本输入文本框
    private JTextField jtf1 = new JTextField("Input Content Here", 20);
    // “前景色”单选框
    JRadioButton fore;
    // 字体选择器
    JComboBox<String> fontChooser = new JComboBox<>();
    // 字号选择器
    JComboBox<Integer> sizeChooser = new JComboBox<>();
    // 主题选择下拉框
    private JComboBox<String> themeChooser = new JComboBox<>();

    private Toolbar() {
        // 基础样式设置
        this.setBackground(StyleConstants.BACKGROUND_COLOR);
        this.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        
        // 创建三个面板分别用于三行，使用带间距的布局
        JPanel firstRowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JPanel secondRowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JPanel thirdRowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        JPanel fourthRowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5)); // 新增第四行


        // 设置面板背景透明
        firstRowPanel.setBackground(null);
        secondRowPanel.setBackground(null);
        thirdRowPanel.setBackground(null);
        fourthRowPanel.setBackground(null); // 新增第四行


        // 获取事件监听器实例
        EventListener el = EventListener.getInstance();

        // 第一行：PPT操作按钮 - 添加分组标题
        firstRowPanel.add(createSectionLabel("PPT操作"));
        // String[] pptArray = { "新建ppt", "保存ppt", "保存当前页", "打开ppt", "放映ppt", "生成.pptx文件"};
        // 修改PPT操作按钮数组
        String[] pptArray = { "新建ppt", "保存ppt", "保存当前页", "打开ppt", "放映ppt", "生成.pptx文件", "新建页面", "删除页面","打开图片"};
        for (String item : pptArray) {
            JButton tmp = createStyledButton(item);
            tmp.addActionListener(el);
            firstRowPanel.add(tmp);
        }
        // 添加分隔线
        firstRowPanel.add(createSeparator());

        // 第二行：绘图工具按钮
        secondRowPanel.add(createSectionLabel("绘图工具"));
        String[] shapeArray = { "铅笔", "直线", "矩形", "圆", "文本", "橡皮擦", "帮助", "清空当前画板" };
        for (String item : shapeArray) {
            JButton tmp = createStyledButton(item);
            tmp.addActionListener(el);
            secondRowPanel.add(tmp);
        }

        // 在选择工具按钮后添加
        JButton selectButton = createStyledButton("选择工具");
        selectButton.addActionListener(el);
        secondRowPanel.add(selectButton);


        // 颜色选择器美化
        Colorlist colorList = new Colorlist();
        colorList.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        colorList.setBackground(null);
        secondRowPanel.add(colorList);


        // // 在填充控制面板后添加图片插入按钮
        // JButton insertImageButton = createStyledButton("插入图片");
        // insertImageButton.addActionListener(el);
        // secondRowPanel.add(insertImageButton);

        // 前景/背景色选择器
        ButtonGroup bg = new ButtonGroup();
        fore = new JRadioButton("前景色", true);
        JRadioButton back = new JRadioButton("背景色");
        styleRadioButton(fore);
        styleRadioButton(back);
        bg.add(fore);
        bg.add(back);
        secondRowPanel.add(fore);
        secondRowPanel.add(back);

        // 第三行：文本与样式设置
        thirdRowPanel.add(createSectionLabel("样式设置"));
        thirdRowPanel.add(new Linewidth());

        // 字体选择器美化
        setComboBox(Utils.getSystemFonts());
        styleComboBox(fontChooser);
        thirdRowPanel.add(new JLabel("字体:"));
        thirdRowPanel.add(fontChooser);
        
        // 字号选择器美化
        for (int i = 9; i <= 72; i++) {
            sizeChooser.addItem(i);
        }
        sizeChooser.setSelectedIndex(7);
        styleComboBox(sizeChooser);
        thirdRowPanel.add(new JLabel("字号:"));
        thirdRowPanel.add(sizeChooser);
        
        // 文本框美化
        styleTextField(jtf1);
        thirdRowPanel.add(new JLabel("文本内容:"));
        thirdRowPanel.add(jtf1);

        // // 在文本框后添加编辑文本按钮
        // JButton editTextButton = createStyledButton("编辑文本");
        // editTextButton.addActionListener(el);
        // thirdRowPanel.add(editTextButton);

        // === 第四行：高级功能 ===
        fourthRowPanel.add(createSectionLabel("高级功能"));
        
        // 填充控制
        JPanel fillControlPanel = createFillControlPanel();
        fourthRowPanel.add(fillControlPanel);
        
        // 编辑文本按钮
        JButton editTextButton = createStyledButton("编辑文本");
        editTextButton.addActionListener(el);
        fourthRowPanel.add(editTextButton);
        
        // 线型控制
        JPanel lineStylePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        lineStylePanel.setBackground(null);
        lineStylePanel.add(new JLabel("线型:"));
        
        JButton solidLineButton = createStyledButton("实线");
        solidLineButton.addActionListener(el);
        lineStylePanel.add(solidLineButton);

        JButton dashedLineButton = createStyledButton("虚线");
        dashedLineButton.addActionListener(el);
        lineStylePanel.add(dashedLineButton);
        
        fourthRowPanel.add(lineStylePanel);

        // 插入图片按钮
        JButton insertImageButton = createStyledButton("插入图片");
        insertImageButton.addActionListener(el);
        fourthRowPanel.add(insertImageButton);


        
        // 组合布局
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.add(firstRowPanel);
        this.add(secondRowPanel);
        this.add(thirdRowPanel);
        this.add(fourthRowPanel); // 添加第四行

        // 在 Toolbar 构造函数末尾添加：
        updateFillOperationUI("边框"); // 默认选择边框
    }

    // 获取实例的静态方法
    public static Toolbar getInstance() {
        if (tb == null) {
            tb = new Toolbar();
        }
        return tb;
    }

    // 获取文本
    public String getTextString() {
        return this.jtf1.getText();
    }

    // 当前选中的是否是前景色
    public boolean isForebackgroundSelected() {
        return this.fore.isSelected();
    }

    public void setComboBox(List<String> list) {
        for (var item : list) {
            this.fontChooser.addItem(item);
        }
    }

    public Font getSelectedFont() {
        return Utils.map.get(this.fontChooser.getSelectedItem());
    }

    public int getSelectedSize() {
        return (Integer) this.sizeChooser.getSelectedItem();
    }

    // 初始化主题选择下拉框
    private void initThemeChooser() {
        // 添加可选主题
        themeChooser.addItem("Nimbus");
        themeChooser.addItem("Metal");
        themeChooser.addItem("Motif");
        
        // 设置默认主题
        themeChooser.setSelectedItem("Nimbus");
        
        // 绑定主题切换事件
        themeChooser.addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                String selectedTheme = (String) e.getItem();
                Window.initLookAndFeel(selectedTheme);
                SwingUtilities.updateComponentTreeUI(this.getTopLevelAncestor());
                Drawboard.getInstance().requestFocus();
            }
        });
    }

    // 工具方法：创建带样式的按钮（移到类内部）
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(StyleConstants.BUTTON_FONT);
        button.setBackground(StyleConstants.PANEL_COLOR);
        button.setForeground(StyleConstants.TEXT_COLOR);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // 添加悬停效果
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(230, 240, 250));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(StyleConstants.PANEL_COLOR);
            }
        });
        return button;
    }

    // 工具方法：创建分组标题（移到类内部）
    private JLabel createSectionLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(StyleConstants.MAIN_FONT.deriveFont(Font.BOLD));
        label.setForeground(StyleConstants.PRIMARY_COLOR);
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));
        return label;
    }

    // 工具方法：创建分隔线（移到类内部）
    private JComponent createSeparator() {
        JSeparator separator = new JSeparator(SwingConstants.VERTICAL);
        separator.setPreferredSize(new Dimension(2, 24));
        separator.setForeground(new Color(200, 200, 200));
        return separator;
    }

    // 工具方法：美化下拉框（移到类内部）
    private void styleComboBox(JComboBox<?> combo) {
        combo.setFont(StyleConstants.MAIN_FONT);
        combo.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        combo.setPreferredSize(new Dimension(120, 28));
    }

    // 工具方法：美化文本框（移到类内部）
    private void styleTextField(JTextField field) {
        field.setFont(StyleConstants.MAIN_FONT);
        field.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        field.setPreferredSize(new Dimension(200, 28));
        field.setForeground(StyleConstants.TEXT_COLOR);
    }

    // 工具方法：美化单选按钮（移到类内部）
    private void styleRadioButton(JRadioButton radio) {
        radio.setFont(StyleConstants.MAIN_FONT);
        radio.setForeground(StyleConstants.TEXT_COLOR);
        radio.setBackground(null);
    }


    // 在 Toolbar 类中添加这个方法：
    public void updateFillOperationUI(String operation) {
        if ("边框".equals(operation)) {
            borderColorButton.setBackground(new Color(180, 220, 255));
            borderColorButton.setForeground(Color.BLACK);
            fillColorButton.setBackground(StyleConstants.PANEL_COLOR);
            fillColorButton.setForeground(Color.BLACK);
        } else if ("填充".equals(operation)) {
            fillColorButton.setBackground(new Color(180, 220, 255));
            fillColorButton.setForeground(Color.BLACK);
            borderColorButton.setBackground(StyleConstants.PANEL_COLOR);
            borderColorButton.setForeground(Color.BLACK);
        }
    }  

    // 添加创建填充控制面板的独立方法
    private JPanel createFillControlPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panel.setBackground(null);
        
        // 边框颜色按钮
        borderColorButton = createStyledButton("边框颜色");
        borderColorButton.setToolTipText("设置边框颜色");
        borderColorButton.addActionListener(EventListener.getInstance());
        panel.add(borderColorButton);
        
        // 填充颜色按钮
        fillColorButton = createStyledButton("填充颜色");
        fillColorButton.setToolTipText("设置填充颜色");
        fillColorButton.addActionListener(EventListener.getInstance());
        panel.add(fillColorButton);
        
        // 填充开关按钮
        fillToggleButton = createStyledButton("填充:关");
        fillToggleButton.setToolTipText("切换填充开关");
        fillToggleButton.addActionListener(e -> {
            EventListener el = EventListener.getInstance();
            el.setFilled(!el.isFilled());
            fillToggleButton.setText(el.isFilled() ? "填充:开" : "填充:关");
        });
        panel.add(fillToggleButton);
        
        return panel;
    }
}