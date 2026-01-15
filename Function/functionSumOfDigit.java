//Write a function to find the sum of digits of a given number.
import java.util.*;
class functionSumOfDigit
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    System.out.print("Enter Value :");
    int a=sc.nextInt();
    DigitSum(a);
  }
 public static void DigitSum(int no)
  { int sum=0;
   while(no!=0)
      {
       int r=no%10;
       sum=sum+r;
       no=no/10;
      }
     System.out.print("Sum Of Digit Is: "+sum);
      
  }


}