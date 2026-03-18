import java.util.Scanner;

public class 数字华容道 {
    public static void main(String[] args) {
        // 定义变量，记录空格位置
        //开发一个命令行版的数字华容道游戏
        System.out.println("欢迎来到数字华容道游戏！");
        System.out.println("请输入矩阵大小");
        int c = new Scanner(System.in).nextInt();
        int[][] map = new int[c][c];
        for (int i = 0; i< c; i++) {
            for (int j = 0; j< c; j++) {
                if(i == c -1 && j == c -1){
                    map[i][j] = 0;
                }else {
                    map[i][j] = i * c + j + 1;
                }
            }
        }
        int[] emptyPos={c -1, c -1};
        initMap(map,emptyPos,c);
        while (true){
            printMap(map);
            //键盘录入移动方向
            String direction = nextDirection();
            //移动棋子
            tryMove(map, direction, emptyPos,c);
            if (isWin(map, c)){
                System.out.println("恭喜你，游戏结束！");
                break;
            }
        }
    }

    public static boolean isWin(int[][] map,int number) {
        for (int i=0; i<number; i++) {
            for (int j=0; j<number; j++) {
                if (i==number-1 && j==number-1){
                    int c=0;
                    if (map[i][j]!=c) return false;
                }else{
                    int c=i*number+j+1;
                    if (map[i][j]!=c) return false;
                }
            }
        }
        return true;
    }

    public static void initMap(int[][] map,int[] emptyPos,int number) {
        String[] directions = {"w","a","s","d"};
        for (int i = 0; i < 1000; i++) {
            int index = (int)(Math.random()*4);
            String direction = directions[index];
            tryMove1(map, direction, emptyPos,number);
        }
    }

    public static String nextDirection() {
        Scanner sc = new Scanner(System.in);
        //提示用户输入方向
        System.out.println("请输入移动方向：w(上) s(下) a(左) d(右)");
        return sc.next();
    }

    public static void printMap(int[][] map) {
        System.out.println("--------------------");
        for (int i=0; i<map.length; i++) {
            int[] row = map[i];
            System.out.print("| ");
            for (int j=0; j<row.length; j++) {
                int num = row[j];
                String numstring = num==0?"  ":(num<10?num+" ":num+"");
                System.out.print(numstring+" | ");
            }
            System.out.println();
            System.out.println("--------------------");
        }

    }

    public static void tryMove(int[][] map, String direction, int[] emptyPos,int number) {
        //实现移动逻辑
        int[] offset=switch (direction) {
            case "w" -> new int[]{-1, 0};
            case "s" -> new int[]{1, 0};
            case "a" -> new int[]{0, -1};
            case "d" -> new int[]{0, 1};
            default -> new int[0];
        };
        if(offset.length==0){
            System.out.println("无效的方向");
            return;
        }
        // 2.计算目标棋子的索引
        //2.1获取空格位置索引
        int emptyRow=emptyPos[0];
        int emptyCol=emptyPos[1];
        //计算目标棋子索引
        int targetRow=emptyRow+offset[0];
        int targetCol=emptyCol+offset[1];
        //索引越界
        if(targetRow<0||targetRow>=number||targetCol<0||targetCol>=number){
            System.out.println("无效的方向");
            return;
        }
        System.out.println(map[targetRow][targetCol]);
        //将空格与目标棋子交换位置
        //把目标棋子位置的数字赋给空格位置
        map[emptyRow][emptyCol]=map[targetRow][targetCol];
        map[targetRow][targetCol]=0;
        //更新空格位置索引
        emptyPos[0]=targetRow;
        emptyPos[1]=targetCol;

    }
    public static void tryMove1(int[][] map, String direction, int[] emptyPos,int number) {
        //实现移动逻辑
        int[] offset=switch (direction) { // Switch expression
            case "w" -> new int[]{-1, 0};
            case "s" -> new int[]{1, 0};
            case "a" -> new int[]{0, -1};
            case "d" -> new int[]{0, 1};
            default -> new int[0]; // Switch expression must produce a result
        };
        if(offset.length==0){
            return;
        }
        // 2.计算目标棋子的索引
        //2.1获取空格位置索引
        int emptyRow=emptyPos[0];
        int emptyCol=emptyPos[1];
        //计算目标棋子索引
        int targetRow=emptyRow+offset[0];
        int targetCol=emptyCol+offset[1];
        //索引越界
        if(targetRow<0||targetRow>=number||targetCol<0||targetCol>=number){
            return;
        }
        //将空格与目标棋子交换位置
        //把目标棋子位置的数字赋给空格位置
        map[emptyRow][emptyCol]=map[targetRow][targetCol];
        map[targetRow][targetCol]=0;
        //更新空格位置索引
        emptyPos[0]=targetRow;
        emptyPos[1]=targetCol;
        return;
    }
}