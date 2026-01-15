//8.Write a C program to find the sum of all odd numbers between 1 to n.
import java.util.*;
class printSumAllOdd
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int i=1;
int sum=1;
int c=sc.nextInt();
while(i<=c)
{
if(i%2!=0)
{
Sum=sum+i;
}
i++;
}
System.out.println("Sum Of All Even Number :"+i);

}
}