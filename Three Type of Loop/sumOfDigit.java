//Q11. Write a java program to calculate the sum of digits of a number.
import java.util.*;
class sumOfDigit
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
int sum=0,rem;

while(num>0)
{
rem=num%10;//
sum=sum+rem;
num=num/10;
}
System.out.print(sum);
}
} 