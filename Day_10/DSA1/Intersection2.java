
package DSA2;

import java.util.HashSet;

public class Intersection2 {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 40};
        int b[] = {20, 40, 50};

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < a.length; i++) {
            set.add(a[i]);
        }

        for (int i = 0; i < b.length; i++) {
            if (set.contains(b[i])) {
                System.out.print(b[i] + " ");
                set.remove(b[i]);
            }
        }
    }
}
