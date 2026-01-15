//Q24. Write a java program to Check Number Is Strong Number or Not.
//Example : A strong number is one in which the factorial of the digits equals the number itself. 1, 2, 145,

import java.util.*;
class Strong
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter a number:");
int no=sc.nextInt();
int f=1,sum=0;
int temp=no;
while(no!=0)
{    
    int r=no%10;
    no=no/10;
    f=1;
    for(int j=1;j<=r;j++)
    {
        f=f*j;
    }
    sum=sum+f;

}
String str=(sum==temp)?"Strong  Number":" Strong not Number";
System.out.print(str);
}
}
