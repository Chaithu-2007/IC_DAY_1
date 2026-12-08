package DSA1;

public class Palindrome2 {
    public static void main(String[] args) {
        int n = 12321;
        int temp = n;
        boolean flag = true;
        int divisor = 1;

        while (n / divisor >= 10) {
            divisor = divisor * 10;
        }

        while (n > 0) {
            int first = n / divisor;
            int last = n % 10;

            if (first != last) {
                flag = false;
                break;
            }

            n = (n % divisor) / 10;
            divisor = divisor / 100;
        }

        if (flag) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
