package product;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GamePanel extends JPanel {
    private GameFrame parentFrame;
    private User currentUser;
    private int[][] gameMap;
    private int matrixSize;
    private int[] emptyPos;
    private int moveCount;
    private int gameTime;
    private Timer gameTimer;

    private JPanel gameBoardPanel;
    private JButton[][] tileButtons;
    private JLabel moveCountLabel;
    private JLabel timerLabel;
    private JButton backButton;
    private JButton restartButton;

    public GamePanel(GameFrame parent) {
        this.parentFrame = parent;
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
    }

    private void initializeComponents() {
        moveCountLabel = new JLabel("步数: 0");
        moveCountLabel.setFont(new Font("微软雅黑", Font.BOLD, 16));

        timerLabel = new JLabel("时间: 00:00");
        timerLabel.setFont(new Font("微软雅黑", Font.BOLD, 16));

        backButton = new JButton("返回主菜单");
        restartButton = new JButton("重新开始");

        gameBoardPanel = new JPanel();
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(moveCountLabel);
        topPanel.add(Box.createHorizontalStrut(20));
        topPanel.add(timerLabel);
        add(topPanel, BorderLayout.NORTH);

        add(gameBoardPanel, BorderLayout.CENTER);
        JPanel bottomPanel = new JPanel(new FlowLayout());
        bottomPanel.add(backButton);
        bottomPanel.add(restartButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void setupEventHandlers() {
        backButton.addActionListener(e -> parentFrame.showMainMenu());
        restartButton.addActionListener(e -> startNewGame(matrixSize));

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleKeyPress(e);
            }
        });

        setFocusable(true);
    }

    public void setUser(User user) {
        this.currentUser = user;
    }

    public void startNewGame(int size) {
        this.matrixSize = size;
        initializeGame();
        createGameBoard();
        resetGameStats();
        requestFocusInWindow();
    }

    private void initializeGame() {
        gameMap = new int[matrixSize][matrixSize];
        emptyPos = new int[2];

        for (int i = 0; i < matrixSize; i++) {
            for (int j = 0; j < matrixSize; j++) {
                if (i == matrixSize - 1 && j == matrixSize - 1) {
                    gameMap[i][j] = 0;
                    emptyPos[0] = i;
                    emptyPos[1] = j;
                } else {
                    gameMap[i][j] = i * matrixSize + j + 1;
                }
            }
        }

        shuffleMap();
    }

    private void shuffleMap() {
        String[] directions = {"w", "a", "s", "d"};
        for (int i = 0; i < 1000; i++) {
            int index = (int) (Math.random() * 4);
            String direction = directions[index];
            tryMoveInternal(direction);
        }
    }

    private void createGameBoard() {
        gameBoardPanel.removeAll();
        gameBoardPanel.setLayout(new GridLayout(matrixSize, matrixSize, 5, 5));

        tileButtons = new JButton[matrixSize][matrixSize];

        for (int i = 0; i < matrixSize; i++) {
            for (int j = 0; j < matrixSize; j++) {
                tileButtons[i][j] = new JButton();
                tileButtons[i][j].setFont(new Font("微软雅黑", Font.BOLD, 24));
                tileButtons[i][j].setFocusPainted(false);

                final int row = i;
                final int col = j;
                tileButtons[i][j].addActionListener(e -> handleTileClick(row, col));

                gameBoardPanel.add(tileButtons[i][j]);
            }
        }

        updateUI();
        revalidate();
        repaint();
    }

    private void resetGameStats() {
        moveCount = 0;
        gameTime = 0;
        moveCountLabel.setText("步数: 0");
        timerLabel.setText("时间: 00:00");
        
        if (gameTimer != null) {
            gameTimer.stop();
        }
        gameTimer = new Timer(1000, e -> {
            gameTime++;
            timerLabel.setText("时间: " + formatTime(gameTime));
        });
        gameTimer.start();
    }

    private String formatTime(int seconds) {
        int minutes = seconds / 60;
        int secs = seconds % 60;
        return String.format("%02d:%02d", minutes, secs);
    }

    public void updateUI() {
        if (moveCountLabel != null) {
            moveCountLabel.setText("步数: " + moveCount);
        }

        if (tileButtons != null) {
            for (int i = 0; i < matrixSize && i < tileButtons.length; i++) {
                for (int j = 0; j < matrixSize && j < tileButtons[i].length; j++) {
                    if (tileButtons[i][j] != null) {
                        if (gameMap != null && i < gameMap.length && j < gameMap[i].length) {
                            if (gameMap[i][j] == 0) {
                                tileButtons[i][j].setText("");
                                tileButtons[i][j].setVisible(false);
                            } else {
                                tileButtons[i][j].setText(String.valueOf(gameMap[i][j]));
                                tileButtons[i][j].setVisible(true);

                                if (gameMap[i][j] <= matrixSize * matrixSize / 2) {
                                    tileButtons[i][j].setBackground(new Color(173, 216, 230));
                                } else {
                                    tileButtons[i][j].setBackground(new Color(255, 182, 193));
                                }
                            }
                        }
                    }
                }
            }
        }
    }


    private void handleKeyPress(KeyEvent e) {
        String direction = "";
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                direction = "w";
                break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                direction = "s";
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                direction = "a";
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                direction = "d";
                break;
            default:
                return;
        }

        if (tryMove(direction)) {
            moveCount++;
            updateUI();
            checkWin();
        }
    }

    private void handleTileClick(int row, int col) {
        if (gameMap[row][col] == 0) return;

        int emptyRow = emptyPos[0];
        int emptyCol = emptyPos[1];

        String direction = "";
        if (row == emptyRow && col == emptyCol - 1) {
            direction = "d";
        } else if (row == emptyRow && col == emptyCol + 1) {
            direction = "a";
        } else if (col == emptyCol && row == emptyRow - 1) {
            direction = "s";
        } else if (col == emptyCol && row == emptyRow + 1) {
            direction = "w";
        }

        if (!direction.isEmpty()) {
            if (tryMove(direction)) {
                moveCount++;
                updateUI();
                checkWin();
            }
        }
    }

    private boolean tryMove(String direction) {
        int[] offset = getOffset(direction);
        if (offset.length == 0) return false;

        int emptyRow = emptyPos[0];
        int emptyCol = emptyPos[1];
        int targetRow = emptyRow + offset[0];
        int targetCol = emptyCol + offset[1];


        if (targetRow < 0 || targetRow >= matrixSize || targetCol < 0 || targetCol >= matrixSize) {
            return false;
        }


        gameMap[emptyRow][emptyCol] = gameMap[targetRow][targetCol];
        gameMap[targetRow][targetCol] = 0;
        emptyPos[0] = targetRow;
        emptyPos[1] = targetCol;

        return true;
    }

    private boolean tryMoveInternal(String direction) {
        int[] offset = getOffset(direction);
        if (offset.length == 0) return false;

        int emptyRow = emptyPos[0];
        int emptyCol = emptyPos[1];
        int targetRow = emptyRow + offset[0];
        int targetCol = emptyCol + offset[1];


        if (targetRow < 0 || targetRow >= matrixSize || targetCol < 0 || targetCol >= matrixSize) {
            return false;
        }


        gameMap[emptyRow][emptyCol] = gameMap[targetRow][targetCol];
        gameMap[targetRow][targetCol] = 0;
        emptyPos[0] = targetRow;
        emptyPos[1] = targetCol;

        return true;
    }

    private int[] getOffset(String direction) {
        switch (direction) {
            case "w": return new int[]{-1, 0};
            case "s": return new int[]{1, 0};
            case "a": return new int[]{0, -1};
            case "d": return new int[]{0, 1};
            default: return new int[0];
        }
    }

    private boolean isWin() {
        for (int i = 0; i < matrixSize; i++) {
            for (int j = 0; j < matrixSize; j++) {
                if (i == matrixSize - 1 && j == matrixSize - 1) {
                    if (gameMap[i][j] != 0) return false;
                } else {
                    int expected = i * matrixSize + j + 1;
                    if (gameMap[i][j] != expected) return false;
                }
            }
        }
        return true;
    }

    private void checkWin() {
        if (isWin()) {
            gameTimer.stop();

            showWinDialog();

            if (currentUser != null) {
                int currentBest = currentUser.getBestScore(matrixSize);
                if (currentBest == -1 || moveCount < currentBest) {
                    DatabaseManager.updateBestScore(currentUser.getId(), matrixSize, moveCount);
                    currentUser.setBestScore(matrixSize, moveCount);
                    JOptionPane.showMessageDialog(this, "恭喜你创造了新的最佳成绩！", "新纪录", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }

    private void showWinDialog() {
        String message = String.format(
            "恭喜通关!\n\n矩阵大小: %dx%d\n移动步数: %d 步\n用时: %s",
            matrixSize, matrixSize, moveCount, formatTime(gameTime)
        );

        JOptionPane.showMessageDialog(this, message, "恭喜通关", JOptionPane.INFORMATION_MESSAGE);
    }
}


