//Q19. Write a java program to find the sum of the first and last digit of a number.
import java.util.*;
class sumOfFirstAndLast
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Number :");
int num=sc.nextInt();
int last=num%10;
int first=0;
while(num!=0)
{
first=num%10;
num=num/10;
}
System.out.print("Sum of First And Last :"+(last+first));

}
}