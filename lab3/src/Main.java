import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        if (args.length > 0) {
            try {
                random = new Random(Long.parseLong(args[0]));
            } catch (NumberFormatException e) {
                System.out.println("Seed должен быть числом, беру случайный.");
            }
        }
        new Scenario(random).run();
    }
}
