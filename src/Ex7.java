public class Ex7 {
    public static void main(String[] args) {
            for (int num = 1; num <= 1000; num++) {
                int temporary = num;
                int sum = 0;
                int count = 0;
                while (temporary > 0) {
                    count++;
                    temporary = temporary / 10;
                }
                temporary = num;
                while (temporary > 0) {
                    int power = temporary % 10;
                    int first = 1;
                    for (int i = 0; i < count; i++) {
                        first *= power;
                    }

                    sum += first;
                    temporary = temporary / 10;
                }


                if (sum == num) {
                    System.out.println(num);
                }
            }
        }
    }

