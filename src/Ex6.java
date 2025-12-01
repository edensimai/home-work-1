import java.util.Scanner;

public class Ex6 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int number;
        do {
            System.out.print("הכנס מספר חיובי, אי-זוגי וגדול מ-3: ");
            number = scanner.nextInt();
        } while (number <= 3 || number % 2 == 0);
        int sum = number / 2;
        for (int line = 0; line <= sum; line++) {
            int spaces = sum -  line;
            int stars = 1 + (2 * line);
            for (int i = 0; i < spaces; i++) {
                System.out.print(" ");
            }
            for (int i = 0; i < stars; i++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int line = sum - 1; line >= 0; line--) {
            int spaces = sum - line;
            int stars = 1 + 2 * line;
            for (int i = 0; i < spaces; i++) {
                System.out.print(" ");
            }
            for (int i = 0; i < stars; i++) {
                System.out.print("*");
            }
            System.out.println();
        }

        scanner.close();
    }
}
