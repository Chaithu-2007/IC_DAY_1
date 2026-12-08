
package DSA1;

import java.util.Arrays;

public class Merge1 {
    public static void main(String[] args) {
        int a[] = {10, 30, 50};
        int b[] = {20, 40, 60};

        int c[] = new int[a.length + b.length];

        for (int i = 0; i < a.length; i++) {
            c[i] = a[i];
        }

        for (int i = 0; i < b.length; i++) {
            c[a.length + i] = b[i];
        }

        Arrays.sort(c);

        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i] + " ");
        }
    }
}
