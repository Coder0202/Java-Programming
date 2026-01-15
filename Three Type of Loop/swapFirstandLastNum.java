//Q20. Write a java program to swap first and last digits of a number.

import java.util.*;
class swapFirstandLastNum
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Number:");
int num=sc.nextInt();
int first,last,p,temp,count=0;
temp=num;
while(num!=0)
{
++count;
num=num/10;
}
num=temp;
last=num%10;//last digit
p=(int)Math.pow(10,--count);
first=num/p;
num=num%p;
num=num/10;
last=last*p;
num=num*10;

num=last+num+first;
System.out.print(num);
}
}