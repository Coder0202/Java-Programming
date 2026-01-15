//Q2. Write a java program to print 1 to nth Strong number. 
import java.util.*;
class StrongNumber
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter a number:");
int num=sc.nextInt();
int i=1;
while(i<=num){//145<=200
int no=i;
int f=1,sum=0;
int temp=no;
while(no!=0)
{    
    int r=no%10;//5
    no=no/10;// 14
    f=1;
    for(int j=1;j<=r;j++)
    {
        f=f*j;
    }
    sum=sum+f;

}

if(sum==temp)
System.out.println("Strong  Number"+i);
i++;
}
}
}
