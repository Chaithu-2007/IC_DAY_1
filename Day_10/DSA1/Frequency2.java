
package DSA1;

import java.util.HashMap;

public class Frequency2 {
    public static void main(String[] args) {
        int arr[] = {10, 20, 10, 30, 10, 40};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        int key = 10;

        System.out.println("Frequency: " + map.getOrDefault(key, 0));
    }
}
