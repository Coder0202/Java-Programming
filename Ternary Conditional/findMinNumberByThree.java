import java.util.*;
class findMinNumberByThree
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter First Number:");
int A=sc.nextInt();
System.out.print("Enter Second Number:");
int B=sc.nextInt();
System.out.print("Enter Third Number:");
int C=sc.nextInt();
String str=A<=B&&A<=C?"A Is Min Value":B<=A&&B<=C?"B Is Min Value":"C Is Min Value";
System.out.println(str);
}
}