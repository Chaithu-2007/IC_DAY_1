
package DSA1;

public class Intersection1 {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 40};
        int b[] = {20, 40, 50};

        for (int i = 0; i < a.length; i++) {
            boolean found = false;

            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.print(a[i] + " ");
            }
        }
    }
}
