package 实验四;

// AboutDialog.java
import javax.swing.*;
import java.awt.*;

public class AboutDialog extends JDialog {
    public AboutDialog(Frame parent) {
        super(parent, "关于画板", true);
        initializeComponents();
        layoutComponents();
        setSize(300, 150);
        setLocationRelativeTo(parent);
    }

    private void initializeComponents() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("简易画板程序", JLabel.CENTER);
        titleLabel.setFont(new Font("宋体", Font.BOLD, 18));
        add(titleLabel, BorderLayout.NORTH);

        JTextArea textArea = new JTextArea();
        textArea.setText("功能：\n" +
                "- 绘制线条、矩形、椭圆、圆角矩形\n" +
                "- 支持填充模式\n" +
                "- 可更换画笔颜色\n" +
                "- 提供菜单操作");
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        JButton closeButton = new JButton("关闭");
        closeButton.addActionListener(e -> dispose());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}

