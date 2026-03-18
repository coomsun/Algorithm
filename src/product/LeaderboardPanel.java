package product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class LeaderboardPanel extends JPanel {
    private GameFrame parentFrame;
    private JComboBox<String> sizeComboBox;
    private JTable leaderboardTable;
    private JButton refreshButton;
    private JButton backButton;

    public LeaderboardPanel(GameFrame parent) {
        this.parentFrame = parent;
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
    }

    private void initializeComponents() {
        String[] sizes = {"3x3", "4x4", "5x5", "6x6"};
        sizeComboBox = new JComboBox<>(sizes);
        sizeComboBox.setSelectedIndex(1);

        String[] columnNames = {"排名", "用户名", "步数"};
        leaderboardTable = new JTable(new Object[0][3], columnNames);
        leaderboardTable.getTableHeader().setReorderingAllowed(false);
        leaderboardTable.setFillsViewportHeight(true);

        refreshButton = new JButton("刷新");
        backButton = new JButton("返回主菜单");
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("选择矩阵大小:"));
        topPanel.add(sizeComboBox);
        topPanel.add(refreshButton);
        add(topPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(leaderboardTable);
        scrollPane.setPreferredSize(new Dimension(600, 400));
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout());
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void setupEventHandlers() {
        refreshButton.addActionListener(e -> refreshData());
        backButton.addActionListener(e -> parentFrame.showMainMenu());
        sizeComboBox.addActionListener(e -> refreshData());
    }

    public void refreshData() {
        int selectedIndex = sizeComboBox.getSelectedIndex();
        int matrixSize = selectedIndex + 3;

        List<UserRank> leaderboard = DatabaseManager.getLeaderboard(matrixSize);

        Object[][] data = new Object[leaderboard.size()][3];
        for (int i = 0; i < leaderboard.size(); i++) {
            UserRank rank = leaderboard.get(i);
            data[i][0] = rank.getRank();
            data[i][1] = rank.getUsername();
            data[i][2] = rank.getScore();
        }

        String[] columnNames = {"排名", "用户名", "步数"};
        leaderboardTable.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));
    }
}

