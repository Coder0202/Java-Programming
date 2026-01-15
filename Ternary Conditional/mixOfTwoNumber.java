import java.util.*;
class mixOfTwoNumber
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter First Number:");
int num1=sc.nextInt();
System.out.print("Enter Second Number:");
int num2=sc.nextInt();

String str = num1>=num2?"Number One Is Bigger":"Number Two Is Bigger";

System.out.println(str);

}
}