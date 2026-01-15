//2.Write a C program to print all natural numbers in reverse (from n to 1). - using while loop
import java.util.*;
class allNaturalNumbersInReverse 
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A value Of n:");
int n=sc.nextInt();
while(n!=0)
{
System.out.println(n);
n--;
}
}
}