package product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String URL = "jdbc:mysql://localhost:3306/huarongdao?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Qq415149147";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public static void createTables() {

        String createUserTable = "CREATE TABLE IF NOT EXISTS users (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "username VARCHAR(50) UNIQUE NOT NULL, " +
                "password VARCHAR(50) NOT NULL)";


        String createScoreTable = "CREATE TABLE IF NOT EXISTS scores (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "user_id INT NOT NULL, " +
                "matrix_size INT NOT NULL, " +
                "best_score INT DEFAULT -1, " +
                "FOREIGN KEY (user_id) REFERENCES users(id), " +
                "UNIQUE KEY unique_user_matrix (user_id, matrix_size))";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createUserTable);
            stmt.execute(createScoreTable);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean registerUser(User user) {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            int result = pstmt.executeUpdate();

            if (result > 0) {
                ResultSet generatedKeys = pstmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    int userId = generatedKeys.getInt(1);
                    initializeUserScores(userId);
                }
            }
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static void initializeUserScores(int userId) {
        String sql = "INSERT IGNORE INTO scores (user_id, matrix_size, best_score) VALUES (?, ?, -1)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            for (int size = 3; size <= 6; size++) {
                pstmt.setInt(1, userId);
                pstmt.setInt(2, size);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static User loginUser(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                User user = new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password")
                );
                loadUserBestScores(user);
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private static void loadUserBestScores(User user) {
        String sql = "SELECT matrix_size, best_score FROM scores WHERE user_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, user.getId());
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                int matrixSize = rs.getInt("matrix_size");
                int bestScore = rs.getInt("best_score");
                user.setBestScore(matrixSize, bestScore);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static boolean updateBestScore(int userId, int matrixSize, int bestScore) {
        String sql = "UPDATE scores SET best_score = ? WHERE user_id = ? AND matrix_size = ? " +
                "AND (best_score = -1 OR best_score > ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, bestScore);
            pstmt.setInt(2, userId);
            pstmt.setInt(3, matrixSize);
            pstmt.setInt(4, bestScore);
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<UserRank> getLeaderboard(int matrixSize) {
        String sql = "SELECT u.username, s.best_score " +
                "FROM scores s JOIN users u ON s.user_id = u.id " +
                "WHERE s.matrix_size = ? AND s.best_score > 0 " +
                "ORDER BY s.best_score ASC LIMIT 10";

        List<UserRank> leaderboard = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, matrixSize);
            ResultSet rs = pstmt.executeQuery();

            int rank = 1;
            while (rs.next()) {
                leaderboard.add(new UserRank(
                        rank++,
                        rs.getString("username"),
                        rs.getInt("best_score")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return leaderboard;
    }
}



