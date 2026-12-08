
package DSA1;

public class Armstrong1 {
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

        int arr[] = new int[digits];

        for (int i = 0; i < digits; i++) {
            arr[i] = temp % 10;
            temp = temp / 10;
        }

        for (int i = 0; i < digits; i++) {
            int power = 1;

            for (int j = 1; j <= digits; j++) {
                power = power * arr[i];
            }

            sum = sum + power;
        }

        if (sum == n) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }
}
