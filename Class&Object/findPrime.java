//14. Check for Prime Numbers
//Create a class PrimeChecker with a method isPrime to check if a number is prime.
//Explanation: Introduces number theory logic.

import java.util.*;
class PrimeChecker
{
 Scanner sc=new Scanner(System.in);
int a;
void setData()
{
System.out.print("Enter Value :");
 a=sc.nextInt();
}
void isPrime()
 {
 if(a==1){
 System.out.print("Prime Number");
   }else{
 int count=0;
 for(int i=1;i<=a;i++)
  {
   if(a%i==0)
    {
    count++;
    }
  }
 if(count==2){
 System.out.print("Prime Number");
 }
 else
 {
 System.out.print("Not Prime Number");
  }
 }
}
}
class findPrime
{ public static void main(String x[])
  {PrimeChecker p1=new PrimeChecker();
    p1.setData();
    p1.isPrime();
   
  }
 
}