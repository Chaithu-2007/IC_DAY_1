
package DSA1;

import java.util.HashSet;

public class Duplicate2 {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 20, 40};
        HashSet<Integer> set = new HashSet<>();
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (!set.add(arr[i])) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Duplicate Elements Found");
        } else {
            System.out.println("No Duplicates");
        }
    }
}
