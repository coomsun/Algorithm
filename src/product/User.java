package product;

import java.util.HashMap;
import java.util.Map;

public class User {
    private int id;
    private String username;
    private String password;
    private Map<Integer, Integer> bestScores; // 按矩阵大小存储最佳成绩

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.bestScores = new HashMap<>();
        for (int size = 3; size <= 6; size++) {
            this.bestScores.put(size, -1);
        }
    }

    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.bestScores = new HashMap<>();
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


    public int getBestScore(int matrixSize) {
        return bestScores.getOrDefault(matrixSize, -1);
    }


    public void setBestScore(int matrixSize, int bestScore) {
        this.bestScores.put(matrixSize, bestScore);
    }


    public Map<Integer, Integer> getAllBestScores() {
        return new HashMap<>(bestScores);
    }
}

