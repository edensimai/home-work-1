import java.util.Scanner;

public class Ex3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("הכנס מספר שלם:");
        int num = scanner.nextInt();
        int sum = 0;

        while (num != 0) {
            sum += num % 10;
            num = num / 10;
        }

        System.out.println("הסכום הוא: " + sum);
        scanner.close();
    }
}

