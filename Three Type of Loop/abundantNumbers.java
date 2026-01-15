/*Q46. Write a Java program to find all Abundant numbers up to n.
 An Abundant number is a number for which the sum of its proper divisors is greater than the number itself.
 Example: 12 is abundant because its proper divisors are 1, 2, 3, 4, 6 → sum = 16 > 12.
Explanation:
 Use nested loops: outer for numbers from 1 to n; inner for finding proper divisors and summing them. Compare sum with the number.
*/
import java.util.*;
class abundantNumbers
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    System.out.print("Enter Number:");
    int num=sc.nextInt();
    int i=1;
    int sum=0;
    while(i<=num/2)
     {
      if(num%i==0)
       {
        sum=sum+i;
       }
      i++;
     }
   System.out.println("Sum of Divisor Is:"+sum);
   if(sum>num)
     { 
     System.out.print("Abundant numbers");
     }
   else
     { 
     System.out.print("Not Abundant numbers");
     }

  }
}