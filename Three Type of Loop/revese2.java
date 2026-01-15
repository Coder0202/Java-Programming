//Q13. Write a java program to enter a number and print its reverse.
import java.util.*;
class revese2
{
public static void main(String x[])
{
int num=1534236469;
int rev=0,rem=1;
while(num!=0)
{
rem=num%10;//
rev=rev*10+rem;//
num=num/10;//
}
System.out.print(rev);
}
}