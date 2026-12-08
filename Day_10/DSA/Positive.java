
package DSA;

public class Positive{
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                count++;
            }
        }

        if (count == arr.length) {
            System.out.println("All elements are positive");
        } else {
            System.out.println("All elements are not positive");
        }
    }
}
