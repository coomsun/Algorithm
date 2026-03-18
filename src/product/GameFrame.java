package product;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private LoginPanel loginPanel;
    private MainMenuPanel mainMenuPanel;
    private GamePanel gamePanel;
    private LeaderboardPanel leaderboardPanel;
    private User currentUser;

    public GameFrame() {
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
        setFrameProperties();
    }

    private void initializeComponents() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        loginPanel = new LoginPanel(this);
        mainMenuPanel = new MainMenuPanel(this);
        gamePanel = new GamePanel(this);
        leaderboardPanel = new LeaderboardPanel(this);
    }

    private void layoutComponents() {
        setLayout(new BorderLayout());
        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(mainMenuPanel, "MAIN_MENU");
        mainPanel.add(gamePanel, "GAME");
        mainPanel.add(leaderboardPanel, "LEADERBOARD");
        add(mainPanel, BorderLayout.CENTER);
        cardLayout.show(mainPanel, "LOGIN");
    }

    private void setFrameProperties() {
        setTitle("数字华容道");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }

    public void showLogin() {
        cardLayout.show(mainPanel, "LOGIN");
    }

    public void showMainMenu() {
        cardLayout.show(mainPanel, "MAIN_MENU");
    }

    public void showGame(int matrixSize) {
        gamePanel.startNewGame(matrixSize);
        cardLayout.show(mainPanel, "GAME");
    }

    public void showLeaderboard() {
        leaderboardPanel.refreshData();
        cardLayout.show(mainPanel, "LEADERBOARD");
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        mainMenuPanel.updateUserInfo(user);
        gamePanel.setUser(user);
    }

    public User getCurrentUser() {
        return currentUser;
    }
    private void setupEventHandlers() {

    }

}
