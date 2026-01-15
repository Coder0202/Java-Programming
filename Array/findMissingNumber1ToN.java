//5. Find Missing Number in 1 to N
//Problem:
//Find a missing number from 1 to N in array of N-1 size.
//Example:
//Input: [1, 2, 4, 5], N = 5  
//Output: 3
import java.util.*;
class findMissingNumber1ToN
{ public static void main(String x[])
  { Scanner sc =new Scanner(System.in);
    System.out.print("Enter Value of N");
   int n=sc.nextInt();
    int a[]=new int[n-1];
   for(int i=0;i<n-1;i++)
    {
    a[i]=sc.nextInt();
    }
    int i=0;
    int num=a[0];
   while(num <= n && i < n - 1)
    {
    if(a[i]==num)
      {
       i++;
           } else {
        System.out.println("Missing Number:"+num+" ");
            }
      num++; 
   }
 if(num<=n)
 System.out.println("Missing Number"+num);

  }
}
