package DSA1;

public class Armstrong2 {
    public static void main(String[] args) {
        int n = 153;
        int temp = n;
        int digits = 0;
        int sum = 0;

        int x = n;

        while (x != 0) {
            digits++;
            x = x / 10;
        }

        while (temp != 0) {
            int digit = temp % 10;
            int power = 1;

            for (int i = 1; i <= digits; i++) {
                power = power * digit;
            }

            sum = sum + power;
            temp = temp / 10;
        }

        if (sum == n) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }
}
