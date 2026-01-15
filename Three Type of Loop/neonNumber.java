//Q26. Write a java program to Check Number Is Neon Number or Not.
//Example : A neon number is a number where the sum of digits of the square of the number is equal to the number.

import java.util.*;
class neonNumber
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter a number:");
int no=sc.nextInt();
int Sq=no*no;
int p=0;
int temp=Sq;
int sum=0;
while(Sq!=0)
{
sum=sum+Sq%10;
Sq=Sq/10;

}
String str=(sum==no)?"Neon":"Not Neon";
System.out.print(str);
}
}