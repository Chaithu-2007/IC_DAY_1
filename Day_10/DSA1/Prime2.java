
package DSA1;

public class Prime2 {
    public static void main(String[] args) {
        int n = 17;
        int count = 0;

        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                count++;
                break;
            }
        }

        if (count == 0 && n > 1) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }
    }
}
