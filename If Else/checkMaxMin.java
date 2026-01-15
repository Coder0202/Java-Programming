//Q36. Compare two numbers: greater, smaller, or equal.
 
  //  Input: Two integers
    //Logic: if-else if
   // Output: Greater, smaller, or equal.

import java.util.*;
class checkMaxMin
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A NUM :");
int Num=sc.nextInt();
System.out.print("Enter A NUM :");
int Num1=sc.nextInt();

if(Num>Num1)
{
System.out.print("Num is Greater");
}
else if(Num==Num1)
{
System.out.print("Both Are Equal");
}
else
{
System.out.print("Num Is Smaller");

}

}
}