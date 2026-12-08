
package DSA1;

public class Largest1 {
    public static void main(String[] args) {
        int n = 58329;
        int temp = n;
        int count = 0;

        while (temp != 0) {
            count++;
            temp = temp / 10;
        }

        int arr[] = new int[count];

        for (int i = 0; i < count; i++) {
            arr[i] = n % 10;
            n = n / 10;
        }

        int largest = arr[0];

        for (int i = 1; i < count; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        System.out.println("Largest Digit: " + largest);
    }
}
