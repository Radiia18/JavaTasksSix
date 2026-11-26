import java.util.Scanner;

public class TaskTwelve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] parts = scanner.nextLine().split("\\s+");

        double a = Double.parseDouble(parts[0]);
        String operation = parts[1];
        double b = Double.parseDouble(parts[2]);
        double result;

        switch (operation) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                if (b == 0) {
                    System.out.println("На ноль делить нельзя");
                    return;
                }
                result = a / b;
                break;
            default:
                System.out.println("Неизвестная операция");
                return;
        }

        System.out.println(result);
    }
}