package game;
import java.util.Scanner;

/**
 * @author Georgiy Korneev (kgeorgiy@kgeorgiy.info)
 */
public class Main {
    public static void main(String[] args) {
        int result;
        int m, n, k, d, p;
        Game game;
        try (Scanner sc = new Scanner(System.in)) {
            // :NOTE: 1 - ромб
            String field = readString(sc, "Введите тип поля (ромб/прямоугольник): ");
            p = readInt(sc, "Введите количество полуходов: ");
            if (field.equals("ромб")) {
                m = readInt(sc, "Введите сторону m: ");
                k = readInt(sc, "Введите k (количество символов в ряд): ");
                n = m;
                d = 2 * m - 1;
                game = new Game(true, new HumanPlayer(), new HumanPlayer());
            } else {
                m = readInt(sc, "Введите сторону m: ");
                n = readInt(sc, "Введите сторону n: ");
                k = readInt(sc, "Введите k (количество символов в ряд): ");
                game = new Game(true, new HumanPlayer(), new HumanPlayer());
            }
            do {
                result = game.play(field.equals("ромб") ? new RhomdBoard(m, n, k, field, p)
                        : new RectangleBoard(m, n, k, field, p));
                System.out.println("Результат игры: " + result);
            } while (result != 0);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public static int readInt(Scanner sc, String message) {
        int number;
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) {
                number = sc.nextInt();
                sc.nextLine();
                if (number >= 1) return number;
            }
            System.out.println("Введите, пожалуйста, коректное натуральное число!");
            sc.nextLine();
        }
    }

    public static String readString(Scanner sc, String message) {
        String string;
        while (true) {
            System.out.print(message);
            string = sc.nextLine();
            if (string.equals("ромб") || string.equals("прямоугольник")) break;
            System.out.println("Введите пожалуйста корректный тип поля (ромб/прямоугольник)");
        }
        return string;
    }
}
