import java.util.Scanner;

public class TaskFive {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();

        for (int i = 0; i < text.length(); i++) {
            char current = text.charAt(i);

            if (text.indexOf(current) == text.lastIndexOf(current)) {
                System.out.println(current);
                return;
            }
        }

        System.out.println("Нет неповторяющихся символов");
    }
}