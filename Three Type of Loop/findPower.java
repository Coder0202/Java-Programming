//Q16. Write a java program to find power of a number.

import java.util.*;
class findPower
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Number :");
int num=sc.nextInt();
System.out.print("Enter A Power Of Number :");
int power=sc.nextInt();
int i=1; 
int result=1;
while(i<=power)
{
result=result*num;
i++;
}
System.out.print("Power Of Number:"+result);
}
}