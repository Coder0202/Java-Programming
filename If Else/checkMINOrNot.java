//Q15. Write a java program to find the minimum between two numbers.

import java.util.*;

class checkMINOrNot
{
public static void main (String x[])
{
Scanner sc =new Scanner(System.in);
System.out.print("Enter A Number");
int A=sc.nextInt();
System.out.print("Enter B Number");
int B=sc.nextInt();
if(A<B)
{
System.out.print("A IS Minimun number");
}
else
{
System.out.print("B IS Minimun number");
}
}
}