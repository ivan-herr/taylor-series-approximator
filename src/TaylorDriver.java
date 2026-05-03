import series.Cosine;
import series.Exponential;
import series.NaturalLog;
import series.Sine;
import java.util.Scanner;

public class TaylorDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while(true) {
            System.out.println("Choose a function:");
            System.out.println("1. sin");
            System.out.println("2. cos");
            System.out.println("3. e^x");
            System.out.println("4. ln(1+x)");
            System.out.println("5. Exit Program");
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();

            if (choice == 5) {
                System.out.println("Good Bye!");
                System.exit(0);
            }

            System.out.print("Enter x: ");
            double x = scanner.nextDouble();

            if (choice == 4) {
                try {
                    NaturalLog.verifyXValue(x);
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                    System.out.println();
                    continue;
                }
            }

            System.out.print("Enter number of terms: ");
            int terms = scanner.nextInt();

            switch (choice) {
                case 1 -> compare("sin", Sine.calculateSine(x, terms), Math.sin(x));
                case 2 -> compare("cos", Cosine.calculateCosine(x, terms), Math.cos(x));
                case 3 -> compare("e^x", Exponential.calculateExponential(x, terms), Math.exp(x));
                case 4 -> compare("ln(1+x)", NaturalLog.calculateNaturalLog(x, terms), Math.log(1 + x));
                default -> System.out.println("Invalid choice.");
            }
            System.out.println();
        }
    }

    private static void compare(String name, double approximation, double builtin) {
        System.out.printf("%-10s | approx: %.15f | builtin: %.15f | error: %.2e%n",
                name, approximation, builtin, Math.abs(approximation - builtin));
    }
}


