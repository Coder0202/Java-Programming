//6. Count Number of Even and Odd Elements
// Problem:
//Count how many even and odd elements are present.
//Example:
//Input: [1, 2, 3, 4, 5, 6]  
//Output: Even: 3, Odd: 3
import java.util.*;
class countNumberofEvenandOdd
{ public static void main(String x[])
  { Scanner sc =new Scanner(System.in);
    int a[]=new int[6];
    for(int i=0;i<a.length;i++)
       {
     a[i]=sc.nextInt();
       }
    int count=0;
    int count1=0;
   for(int i=0;i<a.length;i++)
       {
     if(a[i]%2==0)
       {count++;}else{count1++;}
       }
   System.out.println("Even Count:"+count);
   System.out.println("Odd Count:"+count1);

  } 
}