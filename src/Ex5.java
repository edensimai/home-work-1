import java.util.Scanner;

public class Ex5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("הכנס מספר: ");
        int num = scanner.nextInt();
        if (checkFibonacci(num)) {
            System.out.println(num + " מסדרת פיבונאצי");
        } else {
            System.out.println(num + " לא מסדרת פיבונאצ'י");
        }
        scanner.close();
    }

    public static boolean checkFibonacci(int num) {
        if (num < 0) return false;
        int first = 0;
        int second = 1;
        if (num == 0 || num == 1) return true;
        for (int next = first + second; next <= num; next = first + second) {
            if (next == num) return true;
            first = second;
            second = next;
        }
        return false;
    }
}