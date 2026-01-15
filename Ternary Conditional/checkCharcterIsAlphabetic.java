import java.util.*;
class checkCharcterIsAlphabetic
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
char N=sc.next().charAt(0);
int B = (int)N;
String str=(B>=97&&B<=122)||(B>=65&&B<=90)?"Alphabetic":" Charater";
System.out.println(str);
}
}