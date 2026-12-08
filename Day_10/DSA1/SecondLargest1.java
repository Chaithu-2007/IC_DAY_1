
package DSA1;

import java.util.Arrays;

public class SecondLargest1 {
    public static void main(String[] args) {
        int arr[] = {10, 50, 30, 40, 50};

        Arrays.sort(arr);

        int largest = arr[arr.length - 1];
        boolean found = false;

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] < largest) {
                System.out.println("Second Largest: " + arr[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Second Largest Not Found");
        }
    }
}
