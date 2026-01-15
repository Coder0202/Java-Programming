//Q30. Write a java program to display 1 to nth Prime Number.
import java.util.*;
class printPrimeNumber
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter Number:");
int num=sc.nextInt();
int i=2;
while(i<=num)
{
int count=0;
int j=1;
while(j<=i)
{
if(i%j==0)
count++;
j++;
}
if(count==2)
System.out.println("Prime:"+i);
i++;
}
}
}