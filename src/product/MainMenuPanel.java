package product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenuPanel extends JPanel {
    private GameFrame parentFrame;
    private JLabel welcomeLabel;
    private JButton startGameButton;
    private JButton personalScoresButton;
    private JButton leaderboardButton;
    private JButton logoutButton;

    public MainMenuPanel(GameFrame parent) {
        this.parentFrame = parent;
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
    }

    private void initializeComponents() {
        welcomeLabel = new JLabel("欢迎来到数字华容道！", JLabel.CENTER);
        welcomeLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));

        startGameButton = new JButton("开始游戏");
        startGameButton.setPreferredSize(new Dimension(200, 50));
        startGameButton.setFont(new Font("微软雅黑", Font.PLAIN, 18));

        personalScoresButton = new JButton("个人成绩");
        personalScoresButton.setPreferredSize(new Dimension(200, 50));
        personalScoresButton.setFont(new Font("微软雅黑", Font.PLAIN, 18));

        leaderboardButton = new JButton("排行榜");
        leaderboardButton.setPreferredSize(new Dimension(200, 50));
        leaderboardButton.setFont(new Font("微软雅黑", Font.PLAIN, 18));

        logoutButton = new JButton("退出登录");
        logoutButton.setPreferredSize(new Dimension(200, 50));
        logoutButton.setFont(new Font("微软雅黑", Font.PLAIN, 18));
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());


        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(welcomeLabel);
        add(topPanel, BorderLayout.NORTH);


        JPanel centerPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.gridx = 0;

        gbc.gridy = 0;
        centerPanel.add(startGameButton, gbc);
        gbc.gridy = 1;
        centerPanel.add(personalScoresButton, gbc);
        gbc.gridy = 2;
        centerPanel.add(leaderboardButton, gbc);
        gbc.gridy = 3;
        centerPanel.add(logoutButton, gbc);

        add(centerPanel, BorderLayout.CENTER);
    }

    private void setupEventHandlers() {
        startGameButton.addActionListener(e -> showGameSizeDialog());
        personalScoresButton.addActionListener(e -> showPersonalScores());
        leaderboardButton.addActionListener(e -> parentFrame.showLeaderboard());
        logoutButton.addActionListener(e -> {
            parentFrame.setCurrentUser(null);
            parentFrame.showLogin();
        });
    }

    private void showGameSizeDialog() {
        String[] options = {"3x3", "4x4", "5x5", "6x6"};
        String choice = (String) JOptionPane.showInputDialog(
                this,
                "请选择矩阵大小:",
                "开始游戏",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[1]
        );

        if (choice != null) {
            int size = Integer.parseInt(choice.substring(0, 1));
            parentFrame.showGame(size);
        }
    }

    private void showPersonalScores() {
        User user = parentFrame.getCurrentUser();
        if (user == null) return;

        StringBuilder sb = new StringBuilder();
        sb.append("个人最佳成绩\n");
        sb.append("====================\n");

        var scores = user.getAllBestScores();
        boolean hasRecord = false;

        for (int size = 3; size <= 6; size++) {
            int score = scores.get(size);
            if (score != -1) {
                sb.append(String.format("%dx%d 矩阵: %d 步\n", size, size, score));
                hasRecord = true;
            } else {
                sb.append(String.format("%dx%d 矩阵: 无记录\n", size, size));
            }
        }

        if (!hasRecord) {
            sb.append("您还没有任何成绩记录。\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString(), "个人成绩", JOptionPane.INFORMATION_MESSAGE);
    }

    public void updateUserInfo(User user) {
        if (user != null) {
            welcomeLabel.setText("欢迎 " + user.getUsername() + " 来到数字华容道！");
        } else {
            welcomeLabel.setText("欢迎来到数字华容道！");
        }
    }
}

