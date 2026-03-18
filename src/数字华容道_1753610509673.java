import java.util.Scanner;

public class 数字华容道_1753610509673 {
    private static final Scanner scanner = new Scanner(System.in);
    private static final int SHUFFLE_COUNT = 1000;

    public static void main(String[] args) {
        System.out.println("欢迎来到数字华容道游戏！");
        System.out.println("请输入矩阵大小");

        int c = scanner.nextInt();
        if (c <= 1) {
            System.out.println("矩阵大小必须大于1");
            return;
        }

        int[][] map = new int[c][c];
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < c; j++) {
                if (i == c - 1 && j == c - 1) {
                    map[i][j] = 0;
                } else {
                    map[i][j] = i * c + j + 1;
                }
            }
        }

        int[] emptyPos = {c - 1, c - 1};
        initMap(map, emptyPos, c);

        while (true) {
            printMap(map);
            String direction = nextDirection();
            tryMove(map, direction, emptyPos, c, true);
            if (isWin(map, c)) {
                System.out.println("恭喜你，游戏结束！");
                break;
            }
        }

        scanner.close();
    }

    public static boolean isWin(int[][] map, int number) {
        for (int i = 0; i < number; i++) {
            for (int j = 0; j < number; j++) {
                int expected = (i == number - 1 && j == number - 1) ? 0 : i * number + j + 1;
                if (map[i][j] != expected) return false;
            }
        }
        return true;
    }

    public static void initMap(int[][] map, int[] emptyPos, int number) {
        String[] directions = {"w", "a", "s", "d"};
        for (int i = 0; i < SHUFFLE_COUNT; i++) {
            int index = (int) (Math.random() * 4);
            String direction = directions[index];
            tryMove(map, direction, emptyPos, number, false);
        }
    }

    public static String nextDirection() {
        System.out.println("请输入移动方向：w(上) s(下) a(左) d(右)");
        String input;
        do {
            input = scanner.next();
            if (!"w s a d".contains(input)) {
                System.out.println("无效方向，请重新输入：");
            }
        } while (!"w s a d".contains(input));
        return input;
    }

    public static void printMap(int[][] map) {
        System.out.println("--------------------");
        for (int[] row : map) {
            System.out.print("| ");
            for (int num : row) {
                String numStr = (num == 0) ? "  " : (num < 10 ? num + " " : String.valueOf(num));
                System.out.print(numStr + " | ");
            }
            System.out.println();
            System.out.println("--------------------");
        }
    }

    public static void tryMove(int[][] map, String direction, int[] emptyPos, int number, boolean printError) {
        int[] offset = switch (direction) {
            case "w" -> new int[]{-1, 0};
            case "s" -> new int[]{1, 0};
            case "a" -> new int[]{0, -1};
            case "d" -> new int[]{0, 1};
            default -> new int[0];
        };

        if (offset.length == 0) {
            if (printError) System.out.println("无效的方向");
            return;
        }

        int emptyRow = emptyPos[0];
        int emptyCol = emptyPos[1];
        int targetRow = emptyRow + offset[0];
        int targetCol = emptyCol + offset[1];

        if (targetRow < 0 || targetRow >= number || targetCol < 0 || targetCol >= number) {
            if (printError) System.out.println("无效的方向");
            return;
        }

        // 交换空格与目标数字
        map[emptyRow][emptyCol] = map[targetRow][targetCol];
        map[targetRow][targetCol] = 0;
        emptyPos[0] = targetRow;
        emptyPos[1] = targetCol;
    }
}
