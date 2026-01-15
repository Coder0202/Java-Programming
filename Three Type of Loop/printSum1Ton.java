//6.Write a C program to find the sum of all natural numbers between 1 to n.
import java.util.*;
class printSum1Ton
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int i=1;
int sum=0;
System.out.print("Enter A Value:");
int ch=sc.nextInt();
while(i<=ch)
{
sum =sum+i;
i++;
}
System.out.println("Total Value :"+sum);

}
}