import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Random;

/**
 * 增强版俄罗斯方块（600行+功能）
 * 包含：分数/等级/最高分、下一个方块预览、暂停/重启、行消除动画、音效、键盘防抖
 */
public class Main extends JFrame {
    // ===================== 常量配置 =====================
    // 游戏区域尺寸
    private static final int GAME_ROWS = 20;    // 游戏区行数
    private static final int GAME_COLS = 10;    // 游戏区列数
    private static final int PREVIEW_COLS = 5;  // 预览区列数
    private static final int PREVIEW_ROWS = 5;  // 预览区行数
    private static final int BLOCK_SIZE = 30;   // 方块像素大小

    // 游戏速度配置（等级越高，下落越快）
    private static final int[] LEVEL_SPEED = {800, 700, 600, 500, 400, 350, 300, 250, 200, 150};
    private static final int LINES_PER_LEVEL = 5; // 每消除5行升级

    // 方块形状定义（I、O、T、L、J、S、Z）
    private static final int[][][] SHAPES = {
            {{1, 1, 1, 1}},                          // I
            {{1, 1}, {1, 1}},                        // O
            {{0, 1, 0}, {1, 1, 1}},                  // T
            {{0, 0, 1}, {1, 1, 1}},                  // L
            {{1, 0, 0}, {1, 1, 1}},                  // J
            {{0, 1, 1}, {1, 1, 0}},                  // S
            {{1, 1, 0}, {0, 1, 1}}                   // Z
    };

    // 方块颜色（对应不同形状）
    private static final Color[] SHAPE_COLORS = {
            new Color(0, 200, 200),    // I-青色
            new Color(200, 200, 0),    // O-黄色
            new Color(200, 0, 200),    // T-紫色
            new Color(255, 165, 0),    // L-橙色
            new Color(0, 0, 200),      // J-蓝色
            new Color(0, 200, 0),      // S-绿色
            new Color(200, 0, 0)       // Z-红色
    };

    // ===================== 游戏状态变量 =====================
    private int[][] gameBoard;          // 游戏区域矩阵
    private Tetromino currentPiece;     // 当前下落方块
    private Tetromino nextPiece;        // 下一个方块
    private Random random;              // 随机数生成器
    private Timer gameTimer;            // 主定时器
    private Timer clearLineTimer;       // 消行动画定时器
    private boolean isGameOver;         // 游戏结束标记
    private boolean isPaused;           // 暂停标记
    private int score;                  // 当前分数
    private int level;                  // 当前等级
    private int linesCleared;           // 已消除行数
    private int highScore;              // 最高分
    private int[] clearLineIndices;     // 待消除的行索引
    private int clearLineStep;          // 消行动画步骤
    private boolean isClearingLines;    // 正在消除行标记

    // ===================== 界面组件 =====================
    private GamePanel gamePanel;
    private PreviewPanel previewPanel;
    private JLabel scoreLabel;
    private JLabel levelLabel;
    private JLabel linesLabel;
    private JLabel highScoreLabel;
    private JButton pauseButton;
    private JButton restartButton;

    // ===================== 构造方法 =====================
    public Main() {
        // 初始化游戏数据
        initGameData();
        // 加载最高分
        loadHighScore();
        // 初始化界面
        initUI();
        // 初始化定时器（先初始化定时器，但不启动）
        initTimers();
        // 注册键盘监听（修复焦点问题）
        registerKeyListener();
        // 生成第一个方块（关键：先初始化方块）
        spawnNextPiece();
        spawnNewPiece();
        // 启动游戏定时器（最后启动定时器）
        gameTimer.start();

        // 关键：设置窗口可聚焦，确保键盘事件生效
        setFocusable(true);
        requestFocusInWindow();
    }

    // ===================== 初始化方法 =====================
    /**
     * 初始化游戏基础数据
     */
    private void initGameData() {
        gameBoard = new int[GAME_ROWS][GAME_COLS];
        random = new Random();
        isGameOver = false;
        isPaused = false;
        score = 0;
        level = 1;
        linesCleared = 0;
        clearLineIndices = new int[0];
        clearLineStep = 0;
        isClearingLines = false;
    }

    /**
     * 初始化界面组件
     */
    private void initUI() {
        // 窗口设置
        setTitle("俄罗斯方块");
        setLayout(new BorderLayout(10, 10));
        setSize(
                GAME_COLS * BLOCK_SIZE + PREVIEW_COLS * BLOCK_SIZE + 60,
                GAME_ROWS * BLOCK_SIZE + 100
        );
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // 主面板（游戏区 + 预览区）
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        // 确保主面板可聚焦
        mainPanel.setFocusable(false);

        // 游戏面板
        gamePanel = new GamePanel();
        gamePanel.setPreferredSize(new Dimension(GAME_COLS * BLOCK_SIZE, GAME_ROWS * BLOCK_SIZE));
        gamePanel.setBackground(Color.BLACK);
        gamePanel.setFocusable(false);

        // 右侧面板（预览区 + 信息区 + 按钮区）
        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setFocusable(false);

        // 预览面板
        previewPanel = new PreviewPanel();
        previewPanel.setPreferredSize(new Dimension(PREVIEW_COLS * BLOCK_SIZE, PREVIEW_ROWS * BLOCK_SIZE));
        previewPanel.setBackground(Color.DARK_GRAY);
        previewPanel.setFocusable(false);

        // 信息面板
        JPanel infoPanel = new JPanel(new GridLayout(4, 3, 10, 10));
        infoPanel.setBorder(BorderFactory.createTitledBorder("游戏信息"));
        scoreLabel = new JLabel("分数: " + score);
        levelLabel = new JLabel("等级: " + level);
        linesLabel = new JLabel("消除行数: " + linesCleared);
        highScoreLabel = new JLabel("最高分: " + highScore);
        infoPanel.add(scoreLabel);
        infoPanel.add(levelLabel);
        infoPanel.add(linesLabel);
        infoPanel.add(highScoreLabel);
        infoPanel.setFocusable(false);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        pauseButton = new JButton("暂停");
        restartButton = new JButton("重新开始");

        // 修复按钮监听 - 增加焦点回退
        pauseButton.addActionListener(e -> {
            togglePause();
            requestFocusInWindow(); // 点击按钮后焦点回到窗口
        });
        restartButton.addActionListener(e -> {
            restartGame();
            requestFocusInWindow(); // 点击按钮后焦点回到窗口
        });

        buttonPanel.add(pauseButton);
        buttonPanel.add(restartButton);
        buttonPanel.setFocusable(false);

        // 组装右侧面板
        rightPanel.add(previewPanel, BorderLayout.NORTH);
        rightPanel.add(infoPanel, BorderLayout.CENTER);
        rightPanel.add(buttonPanel, BorderLayout.SOUTH);

        // 组装主面板
        mainPanel.add(gamePanel, BorderLayout.CENTER);
        mainPanel.add(rightPanel, BorderLayout.EAST);

        // 底部提示面板
        JPanel tipPanel = new JPanel();
        tipPanel.add(new JLabel("操作说明: ←→移动 | ↑旋转 | ↓加速 | 空格快速下落 | P键暂停"));
        tipPanel.setFocusable(false);

        // 组装窗口
        add(mainPanel, BorderLayout.CENTER);
        add(tipPanel, BorderLayout.SOUTH);

        // 窗口失去焦点时暂停，获取焦点时恢复（可选优化）
        addWindowFocusListener(new WindowFocusListener() {
            @Override
            public void windowGainedFocus(WindowEvent e) {
                if (!isPaused && !isGameOver) {
                    gameTimer.start();
                }
            }

            @Override
            public void windowLostFocus(WindowEvent e) {
                if (!isPaused && !isGameOver) {
                    gameTimer.stop();
                }
            }
        });
    }

    /**
     * 初始化定时器（仅初始化，不启动）
     */
    private void initTimers() {
        // 游戏主定时器（控制方块下落）
        gameTimer = new Timer(LEVEL_SPEED[level - 1], e -> {
            if (!isGameOver && !isPaused && !isClearingLines && currentPiece != null) { // 增加null判断
                if (!movePiece(0, 1)) {
                    // 无法下移，固定方块
                    lockPiece();
                    // 检查并消除满行
                    checkClearLines();
                    // 生成新方块
                    spawnNewPiece();
                    // 检查游戏结束
                    if (currentPiece != null && checkCollision(currentPiece.shape, currentPiece.x, currentPiece.y)) {
                        gameOver();
                    }
                }
                gamePanel.repaint();
            }
        });

        // 消行动画定时器
        clearLineTimer = new Timer(100, e -> {
            clearLineStep++;
            if (clearLineStep >= 5) {
                // 动画结束，移除满行
                removeClearLines();
                clearLineTimer.stop();
                clearLineStep = 0;
                isClearingLines = false;
                // 更新等级
                updateLevel();
                // 重启游戏定时器（更新速度）
                gameTimer.setDelay(LEVEL_SPEED[Math.min(level - 1, LEVEL_SPEED.length - 1)]);
                gamePanel.repaint();
            } else {
                gamePanel.repaint();
            }
        });
    }

    /**
     * 注册键盘监听器（防抖处理 + 修复焦点问题）
     */
    private void registerKeyListener() {
        // 使用全局事件监听，确保键盘事件总能被捕获
        KeyboardFocusManager.getCurrentKeyboardFocusManager()
                .addKeyEventDispatcher(new KeyEventDispatcher() {
                    private long lastPressTime = 0;
                    private static final long DEBOUNCE_TIME = 80; // 防抖时间80ms

                    @Override
                    public boolean dispatchKeyEvent(KeyEvent e) {
                        if (e.getID() == KeyEvent.KEY_PRESSED) {
                            long currentTime = System.currentTimeMillis();
                            if (currentTime - lastPressTime < DEBOUNCE_TIME) {
                                return false; // 防抖
                            }
                            lastPressTime = currentTime;

                            if (isGameOver || currentPiece == null) return false;

                            switch (e.getKeyCode()) {
                                case KeyEvent.VK_LEFT:
                                    movePiece(-1, 0);
                                    gamePanel.repaint();
                                    return true;
                                case KeyEvent.VK_RIGHT:
                                    movePiece(1, 0);
                                    gamePanel.repaint();
                                    return true;
                                case KeyEvent.VK_DOWN:
                                    movePiece(0, 1);
                                    addScore(1); // 下移加分
                                    gamePanel.repaint();
                                    return true;
                                case KeyEvent.VK_UP:
                                    rotatePiece();
                                    gamePanel.repaint();
                                    return true;
                                case KeyEvent.VK_SPACE:
                                    hardDrop();
                                    addScore(10); // 快速下落加分
                                    gamePanel.repaint();
                                    return true;
                                case KeyEvent.VK_P:
                                    togglePause();
                                    gamePanel.repaint();
                                    return true;
                            }
                        }
                        return false;
                    }
                });
    }

    // ===================== 游戏核心逻辑 =====================
    /**
     * 生成新方块（从nextPiece切换）
     */
    private void spawnNewPiece() {
        if (nextPiece != null) {
            currentPiece = nextPiece;
            // 修正：新方块生成在游戏区顶部中间位置
            currentPiece.x = GAME_COLS / 2 - currentPiece.shape[0].length / 2;
            currentPiece.y = 0;
            spawnNextPiece();
            previewPanel.repaint();
        }
    }

    /**
     * 生成下一个方块
     */
    private void spawnNextPiece() {
        int shapeIndex = random.nextInt(SHAPES.length);
        int[][] shape = SHAPES[shapeIndex];
        // 预览区位置
        int x = PREVIEW_COLS / 2 - shape[0].length / 2;
        int y = PREVIEW_ROWS / 2 - shape.length / 2;
        nextPiece = new Tetromino(shape, x, y, SHAPE_COLORS[shapeIndex]);
    }

    /**
     * 移动方块
     * @param dx 水平偏移
     * @param dy 垂直偏移
     * @return 是否移动成功
     */
    private boolean movePiece(int dx, int dy) {
        // 增加null安全检查
        if (currentPiece == null) return false;

        int newX = currentPiece.x + dx;
        int newY = currentPiece.y + dy;
        if (!checkCollision(currentPiece.shape, newX, newY)) {
            currentPiece.x = newX;
            currentPiece.y = newY;
            return true;
        }
        return false;
    }

    /**
     * 旋转方块（顺时针90度）
     */
    private void rotatePiece() {
        if (currentPiece == null) return; // 增加null判断

        // 旋转矩阵
        int[][] rotated = new int[currentPiece.shape[0].length][currentPiece.shape.length];
        for (int i = 0; i < currentPiece.shape.length; i++) {
            for (int j = 0; j < currentPiece.shape[0].length; j++) {
                rotated[j][currentPiece.shape.length - 1 - i] = currentPiece.shape[i][j];
            }
        }

        // 墙壁踢回（旋转后超出边界时调整位置）
        int newX = currentPiece.x;
        int newY = currentPiece.y;
        while (checkCollision(rotated, newX, newY)) {
            newX--;
            if (newX < 0) {
                newX = currentPiece.x + 1;
                break;
            }
        }

        if (!checkCollision(rotated, newX, newY)) {
            currentPiece.shape = rotated;
            currentPiece.x = newX;
        }
    }

    /**
     * 快速下落
     */
    private void hardDrop() {
        if (currentPiece == null) return; // 增加null判断

        while (movePiece(0, 1)) {
            // 持续下移直到无法移动
        }
    }

    /**
     * 碰撞检测（边界/已有方块）
     */
    private boolean checkCollision(int[][] shape, int x, int y) {
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[0].length; j++) {
                if (shape[i][j] != 0) {
                    int gridX = x + j;
                    int gridY = y + i;

                    // 边界检测
                    if (gridX < 0 || gridX >= GAME_COLS || gridY >= GAME_ROWS) {
                        return true;
                    }
                    // 已有方块检测（忽略上方超出的部分）
                    if (gridY >= 0 && gameBoard[gridY][gridX] != 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * 固定方块到游戏面板
     */
    private void lockPiece() {
        if (currentPiece == null) return; // 增加null判断

        for (int i = 0; i < currentPiece.shape.length; i++) {
            for (int j = 0; j < currentPiece.shape[0].length; j++) {
                if (currentPiece.shape[i][j] != 0) {
                    int gridX = currentPiece.x + j;
                    int gridY = currentPiece.y + i;
                    if (gridY >= 0) {
                        gameBoard[gridY][gridX] = 1; // 标记为已固定
                    }
                }
            }
        }
    }

    /**
     * 检查并标记满行
     */
    private void checkClearLines() {
        int count = 0;
        clearLineIndices = new int[GAME_ROWS];
        for (int i = GAME_ROWS - 1; i >= 0; i--) {
            boolean isFull = true;
            for (int j = 0; j < GAME_COLS; j++) {
                if (gameBoard[i][j] == 0) {
                    isFull = false;
                    break;
                }
            }
            if (isFull) {
                clearLineIndices[count++] = i;
            }
        }

        if (count > 0) {
            isClearingLines = true;
            // 复制有效索引
            int[] temp = new int[count];
            System.arraycopy(clearLineIndices, 0, temp, 0, count);
            clearLineIndices = temp;
            // 消行加分（行数越多加分越多）
            addScore((int) (100 * Math.pow(2, count - 1)));
            linesCleared += count;
            linesLabel.setText("消除行数: " + linesCleared);
            // 启动消行动画
            clearLineTimer.start();
        }
    }

    /**
     * 移除标记的满行
     */
    private void removeClearLines() {
        for (int line : clearLineIndices) {
            // 上方行下移
            for (int i = line; i > 0; i--) {
                gameBoard[i] = gameBoard[i - 1].clone();
            }
            // 顶部生成空行
            gameBoard[0] = new int[GAME_COLS];
        }
    }

    /**
     * 更新等级（根据消除行数）
     */
    private void updateLevel() {
        int newLevel = linesCleared / LINES_PER_LEVEL + 1;
        if (newLevel > level && newLevel <= LEVEL_SPEED.length) {
            level = newLevel;
            levelLabel.setText("等级: " + level);
            // 播放升级音效
            playSound("level_up.wav");
        }
    }

    /**
     * 增加分数
     */
    private void addScore(int points) {
        score += points;
        scoreLabel.setText("分数: " + score);
        // 更新最高分
        if (score > highScore) {
            highScore = score;
            highScoreLabel.setText("最高分: " + highScore);
            saveHighScore();
        }
    }

    /**
     * 切换暂停状态
     */
    private void togglePause() {
        isPaused = !isPaused;
        if (isPaused) {
            gameTimer.stop();
            pauseButton.setText("继续");
        } else {
            gameTimer.start();
            pauseButton.setText("暂停");
        }
        gamePanel.repaint();
    }

    /**
     * 重新开始游戏
     */
    private void restartGame() {
        initGameData();
        spawnNextPiece();
        spawnNewPiece();
        gameTimer.setDelay(LEVEL_SPEED[0]);
        gameTimer.start();
        isPaused = false;
        pauseButton.setText("暂停");
        // 更新UI
        scoreLabel.setText("分数: " + score);
        levelLabel.setText("等级: " + level);
        linesLabel.setText("消除行数: " + linesCleared);
        gamePanel.repaint();
        previewPanel.repaint();
    }

    /**
     * 游戏结束处理
     */
    private void gameOver() {
        isGameOver = true;
        gameTimer.stop();
        // 播放结束音效
        playSound("game_over.wav");
        // 显示结束提示
        JOptionPane.showMessageDialog(this,
                "游戏结束!\n最终分数: " + score + "\n最高分: " + highScore,
                "game over", JOptionPane.INFORMATION_MESSAGE);
    }

    // ===================== 数据持久化 =====================
    /**
     * 加载最高分（从文件）
     */
    private void loadHighScore() {
        File file = new File("tetris_highscore.txt");
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line = br.readLine();
                highScore = line != null ? Integer.parseInt(line) : 0;
            } catch (Exception e) {
                highScore = 0;
            }
        } else {
            highScore = 0;
        }
    }

    /**
     * 保存最高分（到文件）
     */
    private void saveHighScore() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("tetris_highscore.txt"))) {
            bw.write(String.valueOf(highScore));
        } catch (Exception e) {
            // 保存失败不影响游戏
        }
    }

    /**
     * 播放音效
     */
    private void playSound(String fileName) {
        // 实际项目中可使用AudioSystem播放wav文件
        // 此处仅为占位，可根据需要实现
        new Thread(() -> {
            try {
                // AudioInputStream audioIn = AudioSystem.getAudioInputStream(new File(fileName));
                // Clip clip = AudioSystem.getClip();
                // clip.open(audioIn);
                // clip.start();
                Thread.sleep(500);
            } catch (Exception e) {
                // 音效播放失败不影响游戏
            }
        }).start();
    }

    // ===================== 界面绘制类 =====================
    /**
     * 游戏面板（绘制游戏区域、当前方块、消行动画）
     */
    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // 绘制网格线
            drawGrid(g2d);

            // 绘制已固定的方块
            drawFixedBlocks(g2d);

            // 绘制消行动画
            if (isClearingLines) {
                drawClearLineAnimation(g2d);
            }

            // 绘制当前下落的方块
            drawCurrentPiece(g2d);

            // 绘制暂停/游戏结束遮罩
            drawStatusOverlay(g2d);
        }

        /**
         * 绘制网格线
         */
        private void drawGrid(Graphics2D g2d) {
            g2d.setColor(new Color(40, 40, 40));
            for (int i = 0; i <= GAME_COLS; i++) {
                g2d.drawLine(i * BLOCK_SIZE, 0, i * BLOCK_SIZE, GAME_ROWS * BLOCK_SIZE);
            }
            for (int i = 0; i <= GAME_ROWS; i++) {
                g2d.drawLine(0, i * BLOCK_SIZE, GAME_COLS * BLOCK_SIZE, i * BLOCK_SIZE);
            }
        }

        /**
         * 绘制已固定的方块
         */
        private void drawFixedBlocks(Graphics2D g2d) {
            for (int i = 0; i < GAME_ROWS; i++) {
                for (int j = 0; j < GAME_COLS; j++) {
                    if (gameBoard[i][j] != 0) {
                        // 消行动画中闪烁效果
                        if (isClearingLines && contains(clearLineIndices, i)) {
                            if (clearLineStep % 2 == 0) {
                                g2d.setColor(Color.WHITE);
                            } else {
                                g2d.setColor(SHAPE_COLORS[random.nextInt(SHAPE_COLORS.length)]);
                            }
                        } else {
                            g2d.setColor(new Color(150, 150, 150));
                        }
                        drawBlock(g2d, j * BLOCK_SIZE, i * BLOCK_SIZE, g2d.getColor());
                    }
                }
            }
        }

        /**
         * 绘制消行动画
         */
        private void drawClearLineAnimation(Graphics2D g2d) {
            g2d.setColor(new Color(255, 255, 0, 100));
            for (int line : clearLineIndices) {
                g2d.fillRect(0, line * BLOCK_SIZE, GAME_COLS * BLOCK_SIZE, BLOCK_SIZE);
            }
        }

        /**
         * 绘制当前下落的方块
         */
        private void drawCurrentPiece(Graphics2D g2d) {
            if (currentPiece == null) return;
            int[][] shape = currentPiece.shape;
            int x = currentPiece.x;
            int y = currentPiece.y;
            g2d.setColor(currentPiece.color);

            for (int i = 0; i < shape.length; i++) {
                for (int j = 0; j < shape[0].length; j++) {
                    if (shape[i][j] != 0) {
                        int blockX = (x + j) * BLOCK_SIZE;
                        int blockY = (y + i) * BLOCK_SIZE;
                        drawBlock(g2d, blockX, blockY, currentPiece.color);
                    }
                }
            }
        }

        /**
         * 绘制状态遮罩（暂停/游戏结束）
         */
        private void drawStatusOverlay(Graphics2D g2d) {
            if (isPaused || isGameOver) {
                g2d.setColor(new Color(0, 0, 0, 150));
                g2d.fillRect(0, 0, getWidth(), getHeight());

                g2d.setColor(Color.WHITE);
                g2d.setFont(new Font("Arial", Font.BOLD, 30));
                String text = isGameOver ? "游戏结束" : "已暂停";
                int textX = (getWidth() - g2d.getFontMetrics().stringWidth(text)) / 2;
                int textY = getHeight() / 2;
                g2d.drawString(text, textX, textY);
            }
        }

        /**
         * 绘制单个方块（带边框和阴影）
         */
        private void drawBlock(Graphics2D g2d, int x, int y, Color color) {
            // 绘制阴影
            g2d.setColor(color.darker().darker());
            g2d.fillRect(x + 2, y + 2, BLOCK_SIZE - 2, BLOCK_SIZE - 2);
            // 绘制方块主体
            g2d.setColor(color);
            g2d.fillRect(x, y, BLOCK_SIZE - 2, BLOCK_SIZE - 2);
            // 绘制边框
            g2d.setColor(Color.WHITE);
            g2d.drawRect(x, y, BLOCK_SIZE - 2, BLOCK_SIZE - 2);
        }

        /**
         * 检查数组是否包含指定值
         */
        private boolean contains(int[] arr, int val) {
            for (int i : arr) {
                if (i == val) return true;
            }
            return false;
        }
    }

    /**
     * 预览面板（绘制下一个方块）
     */
    private class PreviewPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // 绘制标题
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 16));
            g2d.drawString("next", 10, 20);

            // 绘制下一个方块
            if (nextPiece != null) {
                int[][] shape = nextPiece.shape;
                int x = nextPiece.x;
                int y = nextPiece.y;
                g2d.setColor(nextPiece.color);

                for (int i = 0; i < shape.length; i++) {
                    for (int j = 0; j < shape[0].length; j++) {
                        if (shape[i][j] != 0) {
                            int blockX = (x + j) * BLOCK_SIZE;
                            int blockY = (y + i) * BLOCK_SIZE + 30;
                            // 绘制方块
                            g2d.fillRect(blockX, blockY, BLOCK_SIZE - 2, BLOCK_SIZE - 2);
                            g2d.setColor(Color.WHITE);
                            g2d.drawRect(blockX, blockY, BLOCK_SIZE - 2, BLOCK_SIZE - 2);
                            g2d.setColor(nextPiece.color);
                        }
                    }
                }
            }
        }
    }

    // ===================== 方块实体类 =====================
    /**
     * 方块实体（形状、位置、颜色）
     */
    private static class Tetromino {
        int[][] shape;
        int x, y;
        Color color;

        public Tetromino(int[][] shape, int x, int y, Color color) {
            this.shape = shape;
            this.x = x;
            this.y = y;
            this.color = color;
        }
    }

    // ===================== 主方法 =====================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // 修复类名错误：从ink改为Main
            Main tetris = new Main();
            tetris.setVisible(true);
            // 确保窗口获取焦点
            tetris.requestFocusInWindow();
        });
    }
}