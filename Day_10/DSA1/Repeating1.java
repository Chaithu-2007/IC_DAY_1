
package DSA1;

public class Repeating1 {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 20, 40};

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println("First Repeating: " + arr[i]);
                    return;
                }
            }
        }

        System.out.println("No Repeating Element");
    }
}
