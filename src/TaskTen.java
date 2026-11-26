import java.util.Scanner;

public class TaskTen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine().trim();

        String longest = "";

        if (!text.isEmpty()) {
            for (String word : text.split("\\s+")) {
                if (word.length() > longest.length()) {
                    longest = word;
                }
            }
        }

        System.out.println(longest);
    }
}