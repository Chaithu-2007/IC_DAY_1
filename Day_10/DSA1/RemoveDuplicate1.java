
package DSA1;

public class RemoveDuplicate1 {
    public static void main(String[] args) {
        int arr[] = {10, 10, 20, 20, 30};
        int temp[] = new int[arr.length];
        int k = 0;

        for (int i = 0; i < arr.length; i++) {
            boolean found = false;

            for (int j = 0; j < k; j++) {
                if (temp[j] == arr[i]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                temp[k++] = arr[i];
            }
        }

        for (int i = 0; i < k; i++) {
            System.out.print(temp[i] + " ");
        }
    }
}
