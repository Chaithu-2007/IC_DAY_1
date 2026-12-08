
package DSA1;

public class RemoveDuplicate2 {
    public static void main(String[] args) {
        int arr[] = {10, 10, 20, 20, 30};

        int k = 1;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[k - 1]) {
                arr[k] = arr[i];
                k++;
            }
        }

        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
