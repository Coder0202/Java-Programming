 //Q1. Task: For a number n, calculate: 
   //Sum of digits at even places (from right) 
   //Sum of digits at odd places (from right) 
   //Finally print the difference of these sums. 
   //Example: n = 572631 → even places sum = 7+6+1 = 14,  
//odd places sum = 5+2+3 = 10 → difference = 4. 

public class Sum {
    public static void main(String[] args) {
        int n = 572631;
        int oddSum = 0, evenSum = 0;
        int pos = 1;

        while (n > 0) {
            int digit = n % 10;

            if (pos % 2 == 0) {
                evenSum += digit;
            } else {
                oddSum += digit;
            }

            n /= 10;
            pos++;
        }

        int diff = Math.abs(oddSum - evenSum);
        System.out.println("Difference = " + diff);  // Output: 4
    }
}
