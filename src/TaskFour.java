import java.util.Scanner;

public class TaskFour {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine().trim();

        int count = text.isEmpty() ? 0 : text.split("\\s+").length;

        System.out.println("Words = " + count);
    }
}