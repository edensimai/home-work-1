import java.util.Scanner;

public class Ex4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("הכנס מספר: ");
        int N = scanner.nextInt();
        int count = 0;
        int num = 2;

        while (count < N) {
            if (PrimeNumberCheck(num)) {
                System.out.print(num + " ");
                count++;
            }
            num++;
        }

        scanner.close();
    }

    public static boolean PrimeNumberCheck(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }
}
