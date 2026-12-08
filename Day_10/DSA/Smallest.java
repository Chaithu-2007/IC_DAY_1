
package DSA;

public class Smallest {
    public static void main(String[] args) {
        int a = 12345;
        int smallest = 9;

        for (int i = a; a != 0; i--) {
            int digit = a % 10;

            if (digit < smallest) {
                smallest = digit;
            }

            a = a / 10;
        }

        System.out.println("Smallest: " + smallest);
    }
}
