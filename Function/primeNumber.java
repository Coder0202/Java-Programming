//Check Prime Number
//Write a function isPrime(int n) that checks if a number is prime or not.
//Use it in main() to test different inputs.

import java.util.*;
class primeNumber
{
 public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
    System.out.print("Enter Value:");
    int b=sc.nextInt();
   findPrime(b,0);
  }  
 public static void findPrime(int num ,int count)
 { 
  for(int i=1;i<=num;i++)
   {
   if(num%i==0)
     {
      count++;
     }
   }
   String str=(count==2)?"prime":"Not Prime";
   System.out.print(str);
   }
}