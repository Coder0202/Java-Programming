// Q11. Write a java program to find a maximum between three numbers.

 import java.util.*;
class checkMaxInThreeNumberElseIf
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter First Number:");
int A=sc.nextInt();
System.out.print("Enter Second Number:");
int B=sc.nextInt();
System.out.print("Enter Third Number:");
int C=sc.nextInt();

if(A>B&&A>C)
{
System.out.print("A Is Max Number");

}
else if(B>A&&B>C)
{
System.out.print("B Is Max Number");

}
else
{
System.out.print("C Is Max Number");

}

}
}