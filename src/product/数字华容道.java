package product;

import java.util.List;
import java.util.Scanner;

public class 数字华容道 {
    private static User currentUser = null;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        DatabaseManager.createTables();

        handleUserLogin();

        if (currentUser == null) {
            System.out.println("登录失败，游戏退出。");
            return;
        }

        System.out.println("欢迎 " + currentUser.getUsername() + " 来到数字华容道游戏！");

        while (true) {
            printMainMenu();

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    startGame();
                    break;
                case 2:
                    showPersonalBestScores();
                    break;
                case 3:
                    showLeaderboard();
                    break;
                case 4:
                    System.out.println("感谢游戏，再见！");
                    return;
                default:
                    System.out.println("无效选择，请重新输入。");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           数字华容道游戏");
        System.out.println("=".repeat(50));
        System.out.println("欢迎 " + currentUser.getUsername() + " !");
        System.out.println("=".repeat(50));
        System.out.println("  1. 开始游戏");
        System.out.println("  2. 查看个人最佳成绩");
        System.out.println("  3. 查看排行榜");
        System.out.println("  4. 退出游戏");
        System.out.println("=".repeat(50));
        System.out.print("请选择操作 (1-4): ");
    }

    private static void handleUserLogin() {
        while (true) {
            printLoginMenu();

            int choice = scanner.nextInt();
            scanner.nextLine();

            System.out.print("请输入用户名: ");
            String username = scanner.nextLine();

            System.out.print("请输入密码: ");
            String password = scanner.nextLine();

            switch (choice) {
                case 1:
                    currentUser = DatabaseManager.loginUser(username, password);
                    if (currentUser != null) {
                        System.out.println("登录成功！");
                        return;
                    } else {
                        System.out.println("用户名或密码错误，请重试。");
                    }
                    break;
                case 2:
                    User newUser = new User(username, password);
                    if (DatabaseManager.registerUser(newUser)) {
                        System.out.println("注册成功，请登录。");
                    } else {
                        System.out.println("注册失败，用户名可能已存在。");
                    }
                    break;
                default:
                    System.out.println("无效选择，请重新输入。");
            }
        }
    }

    private static void printLoginMenu() {
        System.out.println("\n" + "*".repeat(40));
        System.out.println("        用户登录/注册");
        System.out.println("*".repeat(40));
        System.out.println("  1. 用户登录");
        System.out.println("  2. 用户注册");
        System.out.println("*".repeat(40));
        System.out.print("请选择操作 (1-2): ");
    }

    private static void startGame() {
        System.out.println("请输入矩阵大小 (3-6):");
        int matrixSize = scanner.nextInt();
        scanner.nextLine();

        if (matrixSize < 3 || matrixSize > 6) {
            System.out.println("矩阵大小应在3-6之间！");
            return;
        }

        int[][] map = new int[matrixSize][matrixSize];
        for (int i = 0; i < matrixSize; i++) {
            for (int j = 0; j < matrixSize; j++) {
                if (i == matrixSize - 1 && j == matrixSize - 1) {
                    map[i][j] = 0;
                } else {
                    map[i][j] = i * matrixSize + j + 1;
                }
            }
        }

        int[] emptyPos = {matrixSize - 1, matrixSize - 1};
        initMap(map, emptyPos, matrixSize);

        long startTime = System.currentTimeMillis();
        int moveCount = 0;

        while (true) {
            printMap(map);
            String direction = nextDirection();
            if (tryMove(map, direction, emptyPos, matrixSize)) {
                moveCount++;
            }

            if (isWin(map, matrixSize)) {
                long endTime = System.currentTimeMillis();
                long timeUsed = (endTime - startTime) / 1000; // 转换为秒

                showGameResult(moveCount, timeUsed, matrixSize);

                if (currentUser != null) {
                    int currentBest = currentUser.getBestScore(matrixSize);
                    if (currentBest == -1 || moveCount < currentBest) {
                        DatabaseManager.updateBestScore(currentUser.getId(), matrixSize, moveCount);
                        currentUser.setBestScore(matrixSize, moveCount);
                        System.out.println("恭喜你创造了新的最佳成绩！");
                    }
                }
                break;
            }
        }
    }

    private static void showGameResult(int moveCount, long timeUsed, int matrixSize) {
        System.out.println("\n" + "🎉".repeat(15));
        System.out.println("         恭喜通关!");
        System.out.println("🎉".repeat(15));
        System.out.printf("  矩阵大小: %dx%d%n", matrixSize, matrixSize);
        System.out.printf("  移动步数: %d 步%n", moveCount);
        System.out.printf("  用时: %d 秒%n", timeUsed);

        if (currentUser != null) {
            int currentBest = currentUser.getBestScore(matrixSize);
            if (currentBest == -1 || moveCount < currentBest) {
                System.out.println("  恭喜你创造了新的最佳成绩!");
            } else {
                System.out.printf("  当前最佳: %d 步%n", currentBest);
            }
        }
        System.out.println("🎉".repeat(15));
    }

    private static void showPersonalBestScores() {
        System.out.println("\n" + "-".repeat(40));
        System.out.println("        个人最佳成绩");
        System.out.println("-".repeat(40));

        var scores = currentUser.getAllBestScores();
        boolean hasRecord = false;

        for (int size = 3; size <= 6; size++) {
            int score = scores.get(size);
            if (score != -1) {
                System.out.printf("  %dx%d 矩阵: %d 步%n", size, size, score);
                hasRecord = true;
            } else {
                System.out.printf("  %dx%d 矩阵: 无记录%n", size, size);
            }
        }

        if (!hasRecord) {
            System.out.println("  您还没有任何成绩记录。");
        }
        System.out.println("-".repeat(40));
    }

    private static void showLeaderboard() {
        System.out.println("\n请选择要查看的排行榜:");
        System.out.println("  1. 3x3 矩阵排行榜");
        System.out.println("  2. 4x4 矩阵排行榜");
        System.out.println("  3. 5x5 矩阵排行榜");
        System.out.println("  4. 6x6 矩阵排行榜");
        System.out.print("请选择 (1-4): ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        int matrixSize = choice + 2;
        if (matrixSize < 3 || matrixSize > 6) {
            System.out.println("无效选择！");
            return;
        }

        List<UserRank> leaderboard = DatabaseManager.getLeaderboard(matrixSize);

        System.out.println("\n" + "=".repeat(40));
        System.out.printf("      %dx%d 矩阵排行榜%n", matrixSize, matrixSize);
        System.out.println("=".repeat(40));

        if (leaderboard.isEmpty()) {
            System.out.println("  暂无排名记录");
        } else {
            System.out.printf("  %-4s %-15s %-10s%n", "排名", "用户名", "步数");
            System.out.println("-".repeat(40));
            for (UserRank rank : leaderboard) {
                System.out.printf("  %-4d %-15s %-10d%n",
                        rank.getRank(), rank.getUsername(), rank.getScore());
            }
        }
        System.out.println("=".repeat(40));
    }

    public static boolean isWin(int[][] map, int number) {
        for (int i = 0; i < number; i++) {
            for (int j = 0; j < number; j++) {
                if (i == number - 1 && j == number - 1) {
                    if (map[i][j] != 0) return false;
                } else {
                    int expected = i * number + j + 1;
                    if (map[i][j] != expected) return false;
                }
            }
        }
        return true;
    }

    public static void initMap(int[][] map, int[] emptyPos, int number) {
        String[] directions = {"w", "a", "s", "d"};
        for (int i = 0; i < 1000; i++) {
            int index = (int) (Math.random() * 4);
            String direction = directions[index];
            tryMove1(map, direction, emptyPos, number);
        }
    }

    public static String nextDirection() {
        System.out.println("\n移动方向:");
        System.out.println("  ⬆️  W (上)");
        System.out.println("  ⬅️  A (左)  ➡️  D (右)");
        System.out.println("  ⬇️  S (下)");
        System.out.print("请输入方向 (W/A/S/D): ");
        return scanner.next().toLowerCase();
    }

    public static void printMap(int[][] map) {
        int size = map.length;
        System.out.println("┌" + "──────┬".repeat(size - 1) + "──────┐");

        for (int i = 0; i < size; i++) {
            System.out.print("│");
            for (int j = 0; j < size; j++) {
                if (map[i][j] == 0) {
                    System.out.print("      │");
                } else {
                    System.out.printf(" %2d   │", map[i][j]);
                }
            }
            System.out.println();

            if (i < size - 1) {
                System.out.println("├" + "──────┼".repeat(size - 1) + "──────┤");
            } else {
                System.out.println("└" + "──────┴".repeat(size - 1) + "──────┘");
            }
        }
    }

    public static boolean tryMove(int[][] map, String direction, int[] emptyPos, int number) {
        int[] offset = switch (direction) {
            case "w" -> new int[]{-1, 0};
            case "s" -> new int[]{1, 0};
            case "a" -> new int[]{0, -1};
            case "d" -> new int[]{0, 1};
            default -> new int[0];
        };
        if (offset.length == 0) {
            System.out.println("无效的方向");
            return false;
        }
        int emptyRow = emptyPos[0];
        int emptyCol = emptyPos[1];
        int targetRow = emptyRow + offset[0];
        int targetCol = emptyCol + offset[1];
        if (targetRow < 0 || targetRow >= number || targetCol < 0 || targetCol >= number) {
            System.out.println("无效的方向");
            return false;
        }
        map[emptyRow][emptyCol] = map[targetRow][targetCol];
        map[targetRow][targetCol] = 0;
        emptyPos[0] = targetRow;
        emptyPos[1] = targetCol;
        return true;
    }

    public static void tryMove1(int[][] map, String direction, int[] emptyPos, int number) {
        int[] offset = switch (direction) {
            case "w" -> new int[]{-1, 0};
            case "s" -> new int[]{1, 0};
            case "a" -> new int[]{0, -1};
            case "d" -> new int[]{0, 1};
            default -> new int[0];
        };
        if (offset.length == 0) {
            return;
        }
        int emptyRow = emptyPos[0];
        int emptyCol = emptyPos[1];
        int targetRow = emptyRow + offset[0];
        int targetCol = emptyCol + offset[1];
        if (targetRow < 0 || targetRow >= number || targetCol < 0 || targetCol >= number) {
            return;
        }
        map[emptyRow][emptyCol] = map[targetRow][targetCol];
        map[targetRow][targetCol] = 0;
        emptyPos[0] = targetRow;
        emptyPos[1] = targetCol;
    }
}


