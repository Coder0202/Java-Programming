//Q8. Write a java program to calculate the sum of even or odd numbers.
import java.util.*;
class sumOfEvenAndOdd{
 public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
   int a[]=new int[5];
   System.out.print("Enter Array element:");
   for(int i=0;i<a.length;i++)
      {
      a[i]=sc.nextInt();
      }
    int osum=0;
    int esum=0;
   for(int i=0;i<a.length;i++)
      {
      if(a[i]%2==0)
       {
        esum+=a[i];
       }else{
        osum+=a[i];
            }
      }

   System.out.println("Even Number Sum:"+esum);
   System.out.println("Odd Number Sum:"+osum);

 }
}