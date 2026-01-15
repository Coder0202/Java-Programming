//Write a function to check whether a number is prime or not.
import java.util.*;
class primeNumberUsingFunction
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
     System.out.print("Enter Value :");
     int a=sc.nextInt();
   Prime(a);
  }
   public static void Prime(int n)
  { int count=0;
    for(int i=1;i<=n;i++)
       {
         if(n%i==0)
           {
           count++;
           }
        
       }
      if(count==2)
        {
        System.out.print("Prime number");
        }else{
             System.out.print("Prime Not number");
             }
   
  }

 
}