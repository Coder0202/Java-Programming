import java.util.*;
class findMaxNumberByThree
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter Second Number:");
int B=sc.nextInt();
System.out.print("Enter First Number:");
int A=sc.nextInt();

System.out.print("Enter Third Number:");
int C=sc.nextInt();
String str=A>=B&&A>=C?"A Is Max Value":B>=A&&B>=C?"B Is Max Value":"C Is Max Value";
System.out.println(str);
}
}