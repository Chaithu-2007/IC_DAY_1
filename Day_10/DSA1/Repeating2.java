
package DSA1;

import java.util.HashMap;

public class Repeating2 {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 20, 40};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for (int i = 0; i < arr.length; i++) {
            if (map.get(arr[i]) > 1) {
                System.out.println("First Repeating: " + arr[i]);
                return;
            }
        }

        System.out.println("No Repeating Element");
    }
}
