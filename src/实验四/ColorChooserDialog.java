package 实验四;

// ColorChooserDialog.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ColorChooserDialog extends JDialog {
    private Color selectedColor = Color.BLACK;
    private JButton okButton, cancelButton;
    private JColorChooser colorChooser;

    public ColorChooserDialog(Frame parent) {
        super(parent, "选择颜色", true);
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
        pack();
        setLocationRelativeTo(parent);
    }

    private void initializeComponents() {
        colorChooser = new JColorChooser(selectedColor);
        okButton = new JButton("确定");
        cancelButton = new JButton("取消");
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());
        add(colorChooser, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void setupEventHandlers() {
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectedColor = colorChooser.getColor();
                setVisible(false);
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                selectedColor = null;
                setVisible(false);
            }
        });
    }

    public Color getSelectedColor() {
        return selectedColor;
    }
}

