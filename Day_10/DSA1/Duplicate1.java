
package DSA1;

public class Duplicate1 {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 20, 40};
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    found = true;
                    break;
                }
            }
        }

        if (found) {
            System.out.println("Duplicate Elements Found");
        } else {
            System.out.println("No Duplicates");
        }
    }
}
