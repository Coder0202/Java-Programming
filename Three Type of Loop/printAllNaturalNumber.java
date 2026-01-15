//1.Write a C program to print all natural numbers from 1 to n. - using while loop

import java.util.*;
class printAllNaturalNumber
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Value Of N: ");
int i=0;
int n=sc.nextInt();
while(i<=n)
{
System.out.println(i);
i++;
}
}
}