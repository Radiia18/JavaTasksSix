import java.util.Scanner;

public class TaskEleven {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine().toLowerCase();

        StringBuilder result = new StringBuilder();
        boolean newWord = true;

        for (char c : text.toCharArray()) {
            if (Character.isWhitespace(c)) {
                result.append(c);
                newWord = true;
            } else {
                result.append(newWord ? Character.toUpperCase(c) : c);
                newWord = false;
            }
        }

        System.out.println(result);
    }
}