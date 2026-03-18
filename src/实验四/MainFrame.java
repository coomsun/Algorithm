package 实验四;

// MainFrame.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class MainFrame extends JFrame {
    private DrawingPanel drawingPanel;
    private JMenuBar menuBar;
    private JToolBar toolBar;

    public MainFrame() {
        initializeComponents();
        layoutComponents();
        setupMenu();
        setupToolbar();
        setFrameProperties();
    }

    private void initializeComponents() {
        drawingPanel = new DrawingPanel();
        menuBar = new JMenuBar();
        toolBar = new JToolBar();
    }

    private void layoutComponents() {
        add(drawingPanel, BorderLayout.CENTER);
        add(toolBar, BorderLayout.NORTH);
        setJMenuBar(menuBar);
    }

    private void setupMenu() {
        // 文件菜单
        JMenu fileMenu = new JMenu("文件(F)");
        fileMenu.setMnemonic(KeyEvent.VK_F);

        JMenuItem newItem = new JMenuItem("新建(N)", KeyEvent.VK_N);
        JMenuItem exitItem = new JMenuItem("退出(E)", KeyEvent.VK_E);

        fileMenu.add(newItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // 编辑菜单
        JMenu editMenu = new JMenu("编辑(E)");
        editMenu.setMnemonic(KeyEvent.VK_E);

        JMenuItem clearItem = new JMenuItem("清空(C)", KeyEvent.VK_C);
        JMenuItem colorItem = new JMenuItem("颜色选择(R)", KeyEvent.VK_R);

        editMenu.add(clearItem);
        editMenu.add(colorItem);

        // 工具菜单
        JMenu toolMenu = new JMenu("工具(T)");
        toolMenu.setMnemonic(KeyEvent.VK_T);

        ButtonGroup toolGroup = new ButtonGroup();
        JRadioButtonMenuItem lineItem = new JRadioButtonMenuItem("线条(L)", true);
        JRadioButtonMenuItem rectItem = new JRadioButtonMenuItem("矩形(R)");
        JRadioButtonMenuItem ovalItem = new JRadioButtonMenuItem("椭圆(O)");
        JRadioButtonMenuItem roundRectItem = new JRadioButtonMenuItem("圆角矩形(U)");

        toolGroup.add(lineItem);
        toolGroup.add(rectItem);
        toolGroup.add(ovalItem);
        toolGroup.add(roundRectItem);

        toolMenu.add(lineItem);
        toolMenu.add(rectItem);
        toolMenu.add(ovalItem);
        toolMenu.add(roundRectItem);

        // 填充选项
        JCheckBoxMenuItem fillItem = new JCheckBoxMenuItem("填充(F)");
        toolMenu.addSeparator();
        toolMenu.add(fillItem);

        // 帮助菜单
        JMenu helpMenu = new JMenu("帮助(H)");
        helpMenu.setMnemonic(KeyEvent.VK_H);

        JMenuItem aboutItem = new JMenuItem("关于(A)", KeyEvent.VK_A);
        helpMenu.add(aboutItem);

        // 添加到菜单栏
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(toolMenu);
        menuBar.add(helpMenu);

        // 菜单事件处理
        newItem.addActionListener(e -> drawingPanel.clear());
        exitItem.addActionListener(e -> System.exit(0));
        clearItem.addActionListener(e -> drawingPanel.clear());
        colorItem.addActionListener(e -> selectColor());
        lineItem.addActionListener(e -> drawingPanel.setCurrentTool("line"));
        rectItem.addActionListener(e -> drawingPanel.setCurrentTool("rectangle"));
        ovalItem.addActionListener(e -> drawingPanel.setCurrentTool("oval"));
        roundRectItem.addActionListener(e -> drawingPanel.setCurrentTool("roundRect"));
        fillItem.addActionListener(e -> drawingPanel.setFilled(fillItem.isSelected()));
        aboutItem.addActionListener(e -> showAboutDialog());
    }

    private void setupToolbar() {
        JButton lineButton = new JButton("线条");
        JButton rectButton = new JButton("矩形");
        JButton ovalButton = new JButton("椭圆");
        JButton roundRectButton = new JButton("圆角矩形");
        JButton colorButton = new JButton("颜色");
        JButton clearButton = new JButton("清空");

        toolBar.add(lineButton);
        toolBar.add(rectButton);
        toolBar.add(ovalButton);
        toolBar.add(roundRectButton);
        toolBar.addSeparator();
        toolBar.add(colorButton);
        toolBar.add(clearButton);

        // 工具栏按钮事件处理
        lineButton.addActionListener(e -> drawingPanel.setCurrentTool("line"));
        rectButton.addActionListener(e -> drawingPanel.setCurrentTool("rectangle"));
        ovalButton.addActionListener(e -> drawingPanel.setCurrentTool("oval"));
        roundRectButton.addActionListener(e -> drawingPanel.setCurrentTool("roundRect"));
        colorButton.addActionListener(e -> selectColor());
        clearButton.addActionListener(e -> drawingPanel.clear());
    }

    private void setFrameProperties() {
        setTitle("简易画板");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void selectColor() {
        ColorChooserDialog dialog = new ColorChooserDialog(this);
        dialog.setVisible(true);
        Color color = dialog.getSelectedColor();
        if (color != null) {
            drawingPanel.setCurrentColor(color);
        }
    }

    private void showAboutDialog() {
        AboutDialog dialog = new AboutDialog(this);
        dialog.setVisible(true);
    }
}

