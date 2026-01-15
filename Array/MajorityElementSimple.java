public class MajorityElementSimple {
    public static void main(String[] args) {
        int[] arr = {5, 1, 1, 4, 3, 2, 2};
        int n = arr.length;
        int majorityCount = n / 2;

        boolean found = false;

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (arr[j] == arr[i]) {
                    count++;
                }
            }
            if (count > majorityCount) {
                System.out.println("Majority Element: " + arr[i]);
                found = true;
                break; 
            }
        }

        if (!found) {
            System.out.println("No Majority Element found.");
        }
    }
}
