//Q3. Write a java program to enter two angles of a triangle and find the third angle.  
import java.util.*;
class findThirdSide
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter First Side:");
int A=sc.nextInt();
System.out.print("Enter Second Side:");
int B=sc.nextInt();

int C=A+B;
System.out.print("Third Side Is:"+C);
}
}