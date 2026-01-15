//Q18. Write a java program to find the first and last digit of a number.
import java.util.*;
class findFirstAndLast
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Number :");
int num=sc.nextInt();
int first=0;
int last=num%10;
while(num!=0)
{
first=num%10;
num=num/10;

}
System.out.println("First Number:"+first);
System.out.print("Last Number:"+last);
}
}