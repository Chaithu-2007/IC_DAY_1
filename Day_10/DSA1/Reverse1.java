
package DSA1;

public class Reverse1 {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int temp[] = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            temp[i] = arr[arr.length - 1 - i];
        }

        for (int i = 0; i < temp.length; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}
