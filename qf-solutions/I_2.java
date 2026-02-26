import java.util.Scanner;

public class I_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int xR = Integer.MIN_VALUE;
        int xL = Integer.MAX_VALUE;
        int yR = Integer.MIN_VALUE;
        int yL = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            int h = sc.nextInt();
            xR = Math.max(xR, x + h);
            xL = Math.min(xL, x - h);
            yR = Math.max(yR, y + h);
            yL = Math.min(yL, y - h);
        }
        int с = Math.max(xR - xL, yR - yL);
        int height = (с + 1) / 2;
        int cenX = (xL + xR) / 2;
        int cenY = (yL + yR) / 2;
        System.out.println(cenX + " " + cenY + " " + height);
    }
}
