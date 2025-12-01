import java.util.Scanner;
public class Ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("הכנס a");
        double a = scanner.nextInt();
        System.out.println("הכנס b");
        double b = scanner.nextInt();
        System.out.println("הכנס c");
        double c = scanner.nextInt();
        double delta = b * b - 4 * a * c;
        if (delta > 0) {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("נמצאו שני פתרונות למשוואה:");
            System.out.println("x1 = " + x1);
            System.out.println("x2 = " + x2);
        } else if (delta == 0) {
            double x = -b / (2 * a);
            System.out.println("נמצא פתרון אחד למשוואה:");
            System.out.println("x = " + x);
        } else {
            System.out.println("לא נמצא פתרון למשוואה הריבועית.");
        }
    }
}