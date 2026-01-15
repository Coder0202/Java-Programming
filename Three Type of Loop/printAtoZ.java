//3.Write a C program to print all alphabets from a to z. - using while loop
import java.util.*;
class printAtoZ
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Charactar Value :");
char ch=sc.next().charAt(0);

while(ch<='Z'||ch<='z')
{
System.out.println(ch);
ch++;
}
}
}