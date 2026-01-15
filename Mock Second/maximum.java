//Q9. Write a Java program to find the maximum of all subarrays of size k. 
 
  //Example: 
    //Input: arr = [1,-1,3,-3,4,6,6,7], k = 3 
//    Output: [3,3,5,5,6,7] 
  //  Explanation: Each window gives a maximum →  
    //[1,3,-1] → 3   
    //[3,-1,-3] → 3   
    //[-1,-3,5] → 5   
    //[-3,5,3] → 5   
    //[5,3,6] → 6   
    //[3,6,7] → 7

public class maximum  {
    public static void main(String[] args) {
        int[] arr = {1,-1,3,-3,4,6,6,7};
        int k = 3;

        int n = arr.length;
        for (int i = 0; i <= n - k; i++) {
            int max = arr[i];
            for (int j = 1; j < k; j++) {
                if (arr[i + j] > max) {
                    max = arr[i + j];
                }
            }
            System.out.print(max+" ");
               }
        
        
    }
}
