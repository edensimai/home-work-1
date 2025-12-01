import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("הכנס את האיבר הראשון בסדרה:");
        int num1 = scanner.nextInt();
        System.out.println("הכנס את ההפרש בין איברים:");
        int num2 = scanner.nextInt();
        int num3;
        do {
            System.out.println("הכנס את כמות האיברים(מספר חיובי בלבד):");
            num3 = scanner.nextInt();
        } while (num3 <= 0);
        for (int i = 0; i < num3; i++) {
            System.out.print(num1 + i * num2 + " ");
        }

    }
}

