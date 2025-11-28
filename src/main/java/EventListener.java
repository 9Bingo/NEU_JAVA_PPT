import java.awt.event.*;
import javax.swing.event.*;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import cc.pptshow.ppt.show.PPTShow;
import cc.pptshow.ppt.show.PPTShowSide;
import cc.pptshow.ppt.element.impl.PPTImg;
import ppt_generate.GUIPPTImage;

// 该类实现了鼠标事件、键盘事件和按钮点击事件的监听
public class EventListener extends MouseInputAdapter implements ActionListener, KeyListener, ChangeListener {
    // 使用单例模式
    private static EventListener i;
    // 点击点和落点的坐标
    private int x1, x2, y1, y2;
    // 当前选中的颜色
    private Color selectedColor;
    // 当前背景色
    private Color backgroundColor;
    // 当前使用的操作
    private String operation;
    // 当前路径
    private String currentPath;
    // 当前线条粗细
    private int width;
    // 画笔
    private Graphics pen;
    // 所有画过的图
    private final Deque<Shape> history = new LinkedList<>();
    // 保存实时按键的栈
    private final Deque<Integer> stack = new LinkedList<>();
    // 保存按鼠标时的历史状态（用于笔和橡皮擦的撤销）
    private final Deque<Shape> previous = new LinkedList<>();
    private Color fillColor;           // 当前填充颜色
    private boolean filled = false;    // 当前是否填充
    private String fillOperation = "边框"; // "边框" 或 "填充"
    private Shape selectedShape = null; // 当前选中的图形
    private int selectedHandle = -1; // 选中的控制点索引
    private boolean isMoving = false; // 是否正在移动
    private boolean isResizing = false; // 是否正在调整大小
    private int lastX, lastY; // 上一次鼠标位置


    private EventListener() {
        // 默认画笔为黑色，背景色为白色，选中操作为铅笔
        selectedColor = Color.BLACK;
        fillColor = Color.WHITE;       // 默认填充色为白色
        backgroundColor = Color.WHITE;
        operation = "铅笔";
        filled = false;
        fillOperation = "边框";
        currentPath = System.getProperty("user.dir") + "\\src\\main\\java\\ppt";
        width = 1;
    }


    // 新增：获取填充颜色
    public Color getFillColor() {
        return this.fillColor;
    }
    
    // 新增：获取是否填充
    public boolean isFilled() {
        return this.filled;
    }
    
    // 新增：获取填充操作模式
    public String getFillOperation() {
        return this.fillOperation;
    }
    
    // 新增：设置填充操作模式
    public void setFillOperation(String fillOperation) {
        this.fillOperation = fillOperation;
    }
    
    // 新增：设置填充颜色
    public void setFillColor(Color fillColor) {
        this.fillColor = fillColor;
    }
    
    // 新增：设置是否填充
    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    // 获取实例的静态方法
    public static EventListener getInstance() {
        if (i == null) {
            i = new EventListener();
        }
        return i;
    }

    // 清除所有状态并重新绘制
    public void clear(boolean clearFile) {
        history.clear();
        previous.clear();
        if (clearFile) {
            // 清除之前打开的文件
            Drawboard.getInstance().clearFile();
        }
        Drawboard.getInstance().repaint();
    }

@Override
public void actionPerformed(ActionEvent e) {
    JButton instance = (JButton) e.getSource();
    String buttonText = instance.getText();
    
    // 点击的是颜色按钮（因为颜色按钮没有文字）
    if ("".equals(e.getActionCommand())) {

        // 颜色按钮点击处理
        Color clickedColor = instance.getBackground();

        if (Toolbar.getInstance().isForebackgroundSelected()) {
                // 根据填充操作模式设置不同的颜色
                if ("边框".equals(fillOperation)) {
                    selectedColor = clickedColor;
                } else if ("填充".equals(fillOperation)) {
                    fillColor = clickedColor;
                }
        } else {
            // 设置背景色
            backgroundColor = clickedColor;
            // 刷新画板
            this.setBackgroundColor();
        }
    } else {
        // 关键修改：先设置操作类型，再处理特殊功能
        operation = buttonText;
        
        // 然后检查是否需要特殊处理
        switch (buttonText) {
            // 在 actionPerformed 方法中添加新的 case
            case "边框颜色":
                fillOperation = "边框";
                Toolbar.getInstance().updateFillOperationUI("边框");
                break;
            case "填充颜色":
                fillOperation = "填充"; 
                Toolbar.getInstance().updateFillOperationUI("填充");
                break;
            case "插入图片":
                insertImage();
                break;
            case "选择工具":
                operation = "选择";
                break;
            // case "实线":
            //     if (selectedShape != null) {
            //         selectedShape.setDashPattern(null);
            //         Drawboard.getInstance().repaint();
            //     }
            //     break;
            // case "虚线":
            //     if (selectedShape != null) {
            //         selectedShape.setDashPattern(new float[]{5.0f, 5.0f});
            //         Drawboard.getInstance().repaint();
            //     }
            //     break;

            // 替换原有的实线虚线case：
            case "实线":
                if (selectedShape != null) {
                    selectedShape.setDashPattern(null);
                    Drawboard.getInstance().repaint();
                    ThumbnailPanel.getInstance().repaint();
                } else {
                    // 如果没有选中图形，设置为默认线型供新图形使用
                    JOptionPane.showMessageDialog(null, "请先选择一个图形");
                }
                break;
            case "虚线":
                if (selectedShape != null) {
                    selectedShape.setDashPattern(new float[]{5.0f, 5.0f});
                    Drawboard.getInstance().repaint();
                    ThumbnailPanel.getInstance().repaint();
                } else {
                    JOptionPane.showMessageDialog(null, "请先选择一个图形");
                }
                break;
            case "编辑文本":
                if (selectedShape instanceof TextShape) {
                    editTextShape((TextShape) selectedShape);
                }
                break;

                // case "边框颜色":
                //     fillOperation = "边框";
                //     break;
                // case "填充颜色":
                //     fillOperation = "填充";
                //     break;
                case "填充开关":
                    filled = !filled;
                    // 可以更新UI显示当前状态
                    break;

            case "帮助":
                showHelpMessage();
                break;

            case "新建页面":
                PPTManager.getInstance().addNewPage();
                Drawboard.getInstance().repaint();
                // 简单的一行代码即可刷新缩略图
                ThumbnailPanel.getInstance().refreshThumbnails();
                JOptionPane.showMessageDialog(null, "已新建页面");
                break;
                
            case "删除页面":
                if (PPTManager.getInstance().getAllPages().size() > 1) {
                    PPTManager.getInstance().removeCurrentPage();
                    Drawboard.getInstance().repaint();
                    // 刷新缩略图
                    ThumbnailPanel.getInstance().refreshThumbnails();
                    JOptionPane.showMessageDialog(null, "已删除当前页面");
                } else {
                    JOptionPane.showMessageDialog(null, "至少保留一个页面");
                }
                break;

            case "打开图片": // 新增这个 case
                // 调用 Drawboard 中已有的图片加载方法
                Drawboard.getInstance().loadImageToPanel();
                break;
            
            
            case "新建ppt":
                File currentDir = new File(currentPath);
                String parentPath = currentDir.getParent();
                String fileName = currentDir.getName();
                if(fileName.equals("ppt")){
                    String result = showInputMessage(currentDir);
                    if(result != null)
                        currentPath = result;
                } else {
                    JOptionPane.showMessageDialog(null, "有已经打开的PPT，请先保存");
                }
                break;
                
            case "保存ppt":
                File currentDir2 = new File(currentPath);
                String parentPath2 = currentDir2.getParent();
                String fileName2 = currentDir2.getName();
                if(fileName2.equals("ppt")) {
                    JOptionPane.showMessageDialog(null, "没有已经打开的PPT");
                } else {
                    JOptionPane.showMessageDialog(null, "PPT" + fileName2 + "已保存");
                    currentPath = parentPath2;
                }
                break;
                
            case "保存当前页":
                saveSinglePPT();
                break;
                
            case "打开ppt":
                openPPT();
                break;
                
            case "放映ppt":
                File currentDir3 = new File(currentPath);
                String fileName3 = currentDir3.getName();
                if(fileName3.equals("ppt")) {
                    JOptionPane.showMessageDialog(null, "没有已经打开的PPT");
                } else {
                    String directoryPath = currentPath;
                    int delayInSeconds = 3;
                    JFrame frame = new JFrame("Image Slideshow");
                    ImageSlideshowPanel slideshowPanel = new ImageSlideshowPanel(directoryPath, delayInSeconds, frame);
                    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    frame.setSize(800, 600);
                    frame.add(slideshowPanel);
                    frame.setVisible(true);
                }
                break;
                
            case "生成.pptx文件":
                File currentDir4 = new File(currentPath);
                String parentPath4 = currentDir4.getParent();
                String fileName4 = currentDir4.getName();
                if(fileName4.equals("ppt")) {
                    JOptionPane.showMessageDialog(null, "没有已经打开的PPT");
                } else {
                    // 生成PPTX文件的逻辑
                    PPTShow pptShow = PPTShow.build();
                    File dir = new File(currentPath);
                    File[] imageFiles = dir.listFiles((d, name) -> 
                        name.toLowerCase().endsWith(".jpg") || 
                        name.toLowerCase().endsWith(".png") || 
                        name.toLowerCase().endsWith(".jpeg"));

                    if (imageFiles != null) {
                        Arrays.sort(imageFiles, (file1, file2) -> file1.getName().compareTo(file2.getName()));
                        for (File imageFile : imageFiles) {
                            PPTShowSide side = PPTShowSide.build();
                            GUIPPTImage guiPPTImage = new GUIPPTImage(imageFile.getAbsolutePath());
                            PPTImg pptImg = guiPPTImage.PPTImg_SetCss();
                            side.add(pptImg);
                            side.setBackgroundMusic("src/main/java/background_music.mp3");
                
                            side.setAutoPagerTime(3000);
                            pptShow.add(side);
                        }
                        pptShow.toFile(fileName4);
                        JOptionPane.showMessageDialog(null, "已经在根目录生成了" + fileName4);
                    } else {
                        JOptionPane.showMessageDialog(null, "指定路径没有找到有效的文件");
                    }
                    currentPath = parentPath4;
                }
                break;
            case "清空当前画板":
                // 调用清空方法，参数true表示同时清除背景图片
                clear(true);
                JOptionPane.showMessageDialog(null, "当前画板已清空");
                break;               
            // 对于绘图工具按钮（铅笔、直线、矩形、圆、文本、橡皮擦），不需要特殊处理
            // operation 已经设置，会自动生效
            default:
                // 绘图工具按钮，不需要额外处理
                break;
        }
    }
    
    // 将焦点还给绘图区域
    Drawboard.getInstance().requestFocus();
}

// 添加辅助方法查找ThumbnailPanel
// private ThumbnailPanel findThumbnailPanel() {
//     Container parent = Drawboard.getInstance().getParent();
//     while (parent != null) {
//         if (parent instanceof JFrame) {
//             JFrame frame = (JFrame) parent;
//             Container contentPane = frame.getContentPane();
//             // 遍历查找ThumbnailPanel
//             for (Component comp : contentPane.getComponents()) {
//                 if (comp instanceof Container) {
//                     ThumbnailPanel result = findThumbnailPanelInContainer((Container) comp);
//                     if (result != null) return result;
//                 }
//             }
//         }
//         parent = parent.getParent();
//     }
//     return null;
// }

// private ThumbnailPanel findThumbnailPanelInContainer(Container container) {
//     for (Component comp : container.getComponents()) {
//         if (comp instanceof ThumbnailPanel) {
//             return (ThumbnailPanel) comp;
//         }
//         if (comp instanceof Container) {
//             ThumbnailPanel result = findThumbnailPanelInContainer((Container) comp);
//             if (result != null) return result;
//         }
//     }
//     return null;
// }
    @Override
    public void mousePressed(MouseEvent e) {
        lastX = e.getX();
        lastY = e.getY();
        
        if ("选择".equals(operation)) {
            // 检查是否点击了控制点
            if (selectedShape != null) {
                if (selectedShape instanceof MultiShape) {
                    selectedHandle = ((MultiShape) selectedShape).getHandleIndex(e.getX(), e.getY());
                } else if (selectedShape instanceof ImageShape) {
                    selectedHandle = ((ImageShape) selectedShape).getHandleIndex(e.getX(), e.getY());
                }
                
                if (selectedHandle != -1) {
                    isResizing = true;
                    return;
                }
            }
            
            // 选择图形
            selectedShape = null;
            for (Shape shape : history) {
                shape.setSelected(false);
                if (shape.contains(e.getX(), e.getY())) {
                    selectedShape = shape;
                    shape.setSelected(true);
                    isMoving = true;
                    break;
                }
            }
            
            if (selectedShape == null) {
                // 没有选中任何图形，清除选择
                clearSelection();
            }
        } else {
            // 原有绘图逻辑
            previous.push(history.peekLast());
            x1 = e.getX();
            y1 = e.getY();
            x2 = e.getX();
            y2 = e.getY();
            
            if (this.operation.equals("橡皮擦")) {
                addEraser();
            } else if (this.operation.equals("文本")) {
                addText();
            } else {
                addShape();
            }
        }
        
        Drawboard.getInstance().requestFocus();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if ("选择".equals(operation)) {
            isMoving = false;
            isResizing = false;
            selectedHandle = -1;
        } else {
            // 原有逻辑
            x2 = e.getX();
            y2 = e.getY();
            switch (this.operation) {
                case "铅笔":
                    break;
                case "橡皮擦":
                    break;
                case "文本":
                    revert(true);
                    addText();
                    break;
                default:
                    revert(true);
                    addShape();
                    break;
            }
        }
        
        Drawboard.getInstance().repaint();
        ThumbnailPanel.getInstance().repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        int currentX = e.getX();
        int currentY = e.getY();
        int dx = currentX - lastX;
        int dy = currentY - lastY;
        
        if ("选择".equals(operation)) {
            if (isMoving && selectedShape != null) {
                selectedShape.move(dx, dy);
                Drawboard.getInstance().repaint();
            } else if (isResizing && selectedShape != null) {
                if (selectedShape instanceof MultiShape) {
                    ((MultiShape) selectedShape).resize(selectedHandle, currentX, currentY);
                } else if (selectedShape instanceof ImageShape) {
                    ((ImageShape) selectedShape).resizeByHandle(selectedHandle, currentX, currentY);
                }
                Drawboard.getInstance().repaint();
            }
        } else {
            // 原有绘图逻辑
            x2 = e.getX();
            y2 = e.getY();
            switch (this.operation) {
                case "铅笔":
                    addShape();
                    x1 = x2;
                    y1 = y2;
                    break;
                case "橡皮擦":
                    addEraser();
                    x1 = x2;
                    y1 = y2;
                    break;
                case "文本":
                    revert(true);
                    addText();
                    break;
                default:
                    revert(true);
                    addShape();
                    break;
            }
        }
        
        lastX = currentX;
        lastY = currentY;
        Drawboard.getInstance().repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // 有大于一个按键并且上一个按键为Ctrl
        if (stack.size() >= 1 && stack.peek() == 17) {
            switch (e.getKeyCode()) {
                case 90: // Ctrl+Z -> 撤销
                    revert(false);
                    break;
                case 83: // Ctrl+S -> 保存图片
                    Drawboard.getInstance().savePanelAsImage();
                    break;
                case 79: // Ctrl+O -> 打开图片
                    Drawboard.getInstance().loadImageToPanel();
                    break;
                case 81: // Ctrl+Q -> 清空历史
                    this.clear(true);
                    break;
                case 72: // Ctrl+H -> 弹出帮助信息
                    showHelpMessage();
                    break;
                default:
                    // 处理未定义的按键
                    break;
            }
        }
        // 将按键码压栈
        stack.push(e.getKeyCode());
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // 松开按键则弹栈
        stack.pop();
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        JSlider jslider = (JSlider) e.getSource();
        this.width = jslider.getValue();
        // 将焦点还给绘图区域（没有焦点没有办法响应键盘事件）
        Drawboard.getInstance().requestFocus();
    }

    // 撤销有两种类型，锁定撤销和非锁定撤销
    // 锁定撤销时，起点不会被删除，在动态拖拽操作中使用
    // 非锁定撤销时，起点和边同时被删除，在手动调用的撤销操作中使用
    public void revert(boolean fixed) {
        Shape toCompare = fixed ? previous.peek() : previous.poll();
        Shape tmp;
        while ((tmp = history.peekLast()) != null) {
            if (!tmp.equals(toCompare)) {
                history.pollLast();
            } else {
                break;
            }
        }
        Drawboard.getInstance().repaint();
    }

    public Color getSelectedColor() {
        return this.selectedColor;
    }

    public String getOperation() {
        return this.operation;
    }

    public Color getBackgroundColor() {
        return this.backgroundColor;
    }

    public int getWidth() {
        return this.width;
    }

    public void setPen(Graphics pen) {
        this.pen = pen;
    }

    public Deque<Shape> getHistory() {
        return this.history;
    }

    private void addShape() {
        // 添加新图
        Shape tmp = new MultiShape(x1, y1, x2, y2);
        // 加入历史
        history.add(tmp);
        // 用pen将tmp画在图上
        tmp.draw(pen);
    }

    // 设置背景色
    public void setBackgroundColor() {
        Drawboard instance = Drawboard.getInstance();
        instance.setBackground(backgroundColor);
        for (var item : history) {
            if (item instanceof Eraser) {
                // 刷新历史橡皮到当前背景颜色
                item.refresh();
            }
        }
        // 重新绘制
        instance.repaint();
    }

    private void addEraser() {
        // 添加新图
        Shape tmp = new Eraser(x1, y1);
        // 加入历史
        history.add(tmp);
        // 用pen将tmp画在图上
        tmp.draw(pen);
    }

    private void addText() {
        // 添加新文本
        Shape tmp = new TextShape(x2, y2);
        // 加入历史
        history.add(tmp);
        // 用pen将tmp画在图上
        tmp.draw(pen);
    }

    private void showHelpMessage() {
        JOptionPane.showInternalMessageDialog(null, Utils.getHelpMessage(), "帮助", JOptionPane.INFORMATION_MESSAGE);
    }

    private String showInputMessage(File formerfolder) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("请输入ppt名称：");
        JTextField textField = new JTextField(20);

        // 将标签和文本框添加到面板中
        panel.add(label, BorderLayout.NORTH);
        panel.add(textField, BorderLayout.CENTER);

        // 弹出输入对话框，获取用户输入
        int option = JOptionPane.showConfirmDialog(null, panel, "新建PPT", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        // 如果点击了确定按钮
        if (option == JOptionPane.OK_OPTION) {
            String folderName = textField.getText().trim();

            if (folderName != null && !folderName.trim().isEmpty()) {
                // 创建文件夹
                // 指定要创建的文件夹路径（可以指定为当前路径，或其他路径）
                // 使用mkdir()方法创建文件夹
                File folder = new File(formerfolder, folderName);
                if (folder.mkdir()) {
                    JOptionPane.showMessageDialog(null, "PPT创建成功！路径: " + folder.getAbsolutePath());
                    return String.valueOf(folder.getAbsolutePath());
                } else {
                    JOptionPane.showMessageDialog(null, "PPT创建失败或PPT已存在。");
                    return null;
                }

            } else {
                JOptionPane.showMessageDialog(null, "PPT名称不能为空！");
            }
        }
        return null;
    }

    private void saveSinglePPT(){
        File currentDir = new File(currentPath);
        String fileName = currentDir.getName();
        if(fileName.equals("ppt"))
            JOptionPane.showMessageDialog(null, "没有已经打开的PPT");
        else{
            File folder = new File(currentPath);

            // 获取PPT中页数数据
            File[] files = folder.listFiles((dir, name) -> new File(dir, name).isFile());

            if (files.length != 0) {
                // 创建一个数组存储去除图片后缀
                String[] fileNamesWithoutExtension = new String[files.length];

                // 遍历去除后缀并存储
                for (int i = 0; i < files.length; i++) {
                    // 获取页数
                    String pptNumber = files[i].getName();
                    int dotIndex = pptNumber.lastIndexOf(".");
                    if (dotIndex != -1) {
                        fileNamesWithoutExtension[i] = pptNumber.substring(0, dotIndex);
                    } else {
                        fileNamesWithoutExtension[i] = pptNumber; // 如果没有扩展名，直接存储文件名
                    }
                }
                // 按照字典顺序排序
                Arrays.sort(fileNamesWithoutExtension);

                String number = fileNamesWithoutExtension[files.length -1];
                try {
                    // 将字符串转换为 int，并保存下一页
                    int num = Integer.parseInt(number) + 1;
                    Drawboard.getInstance().savePanelAsPPT(currentPath, String.valueOf(num));
                } catch (NumberFormatException e1) {
                    JOptionPane.showMessageDialog(null, "未知错误");
                }
            }
            else {
                Drawboard.getInstance().savePanelAsPPT(currentPath, "1");
            }

        }
    }

    private void openPPT(){
        File currentDir = new File(currentPath);
        String parentPath = currentDir.getParent();
        String fileName = currentDir.getName();
        if(fileName.equals("ppt")){
            JFileChooser folderChooser = new JFileChooser();
            folderChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

            // 显示打开对话框
            int result = folderChooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                // 获取用户选择的PPT
                File selectedFolder = folderChooser.getSelectedFile();
                JOptionPane.showMessageDialog(null, "用户选择的PPT是: " + selectedFolder.getAbsolutePath());
                currentPath = selectedFolder.getAbsolutePath();
            } else {
                JOptionPane.showMessageDialog(null, "用户取消了操作");
            }

        }
        else{
            JOptionPane.showMessageDialog(null, "有已经打开的PPT，请先保存");
        }
    }

    // 添加新的辅助方法
    // 插入图片方法
    private void insertImage() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "图片文件", "jpg", "jpeg", "png", "gif", "bmp"));
        
        int result = fileChooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            String imagePath = fileChooser.getSelectedFile().getAbsolutePath();
            // 在画布中央插入图片
            Dimension size = Drawboard.getInstance().getSize();
            int x = size.width / 2 - 100;
            int y = size.height / 2 - 100;
            
            ImageShape imageShape = new ImageShape(x, y, imagePath);
            history.add(imageShape);
            Drawboard.getInstance().repaint();
            ThumbnailPanel.getInstance().repaint();
        }
    }

// 编辑文本形状
    private void editTextShape(TextShape textShape) {
        if (textShape == null) {
            JOptionPane.showMessageDialog(null, "请先选择要编辑的文本");
            return;
        }
        JPanel panel = new JPanel(new java.awt.GridLayout(4, 2,5,5));
        
        JTextField contentField = new JTextField(textShape.getContent());
        JComboBox<String> fontCombo = new JComboBox<>();
        JComboBox<Integer> sizeCombo = new JComboBox<>();
        JButton colorButton = new JButton();
        //JButton colorButton = new JButton("选择颜色");
        
        // 填充字体
        for (String fontName : Utils.getSystemFonts()) {
            fontCombo.addItem(fontName);
        }
        fontCombo.setSelectedItem(textShape.getFont().getFamily());
        
        // 填充字号
        for (int i = 9; i <= 72; i++) {
            sizeCombo.addItem(i);
        }
        sizeCombo.setSelectedItem(textShape.getSize());
        
        // 颜色按钮
        colorButton.setBackground(textShape.getSelectedColor());
        colorButton.setForeground(getContrastColor(textShape.getSelectedColor()));
        colorButton.addActionListener(e -> {
            Color newColor = JColorChooser.showDialog(null, "选择文本颜色", textShape.getSelectedColor());
            if (newColor != null) {
                colorButton.setBackground(newColor);
                colorButton.setForeground(getContrastColor(newColor));
            }
        });
        
        panel.add(new JLabel("内容:"));
        panel.add(contentField);
        panel.add(new JLabel("字体:"));
        panel.add(fontCombo);
        panel.add(new JLabel("字号:"));
        panel.add(sizeCombo);
        panel.add(new JLabel("颜色:"));
        panel.add(colorButton);
        
        int result = JOptionPane.showConfirmDialog(null, panel, "编辑文本", 
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            textShape.setContent(contentField.getText());
            textShape.setFont(Utils.map.get(fontCombo.getSelectedItem()));
            textShape.setSize((Integer) sizeCombo.getSelectedItem());
            textShape.setSelectedColor(colorButton.getBackground());
            Drawboard.getInstance().repaint();
            ThumbnailPanel.getInstance().repaint();
            JOptionPane.showMessageDialog(null, "文本已更新");
        }
    }

    // 新增：清除选择
    private void clearSelection() {
        for (Shape shape : history) {
            shape.setSelected(false);
        }
        selectedShape = null;
        Drawboard.getInstance().repaint();
    }

    // 新增：获取选中图形
    public Shape getSelectedShape() {
        return selectedShape;
    }

    // 添加辅助方法获取对比色
    private Color getContrastColor(Color color) {
        double luminance = (0.299 * color.getRed() + 0.587 * color.getGreen() + 0.114 * color.getBlue()) / 255;
        return luminance > 0.5 ? Color.BLACK : Color.WHITE;
    }
}

