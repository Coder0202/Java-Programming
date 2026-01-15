import java.util.*;
import java.util.Arrays;
public class CountFrequencyObj {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int len = sc.nextInt();

        // Handle edge case: zero or negative size
        if (len <= 0) {
            System.out.println("Invalid array size. Must be greater than 0.");
            return;
        }

        int[] arr = new int[len];
        System.out.println("Enter values in array:");
        for (int i = 0; i < len; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("\nArray Values: " + Arrays.toString(arr));

        ArrayFrequency freq = new ArrayFrequency();
        freq.inputArray(arr);
        freq.countFrequency();

        sc.close();
    }
}

class ArrayFrequency {
    private int[] a;

    public void inputArray(int[] arr) {
        a = arr;
    }

    public void countFrequency() {
        boolean[] visited = new boolean[a.length];

        for (int i = 0; i < a.length; i++) {
            if (visited[i]) continue;

            int count = 1;

            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            // Mark the current element as visited
            visited[i] = true;

            System.out.println(a[i] + " : " + count);
        }
    }
}
