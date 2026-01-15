import java.util.*;
class giveGoodOrBad
{
public static void main(String c[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter A Mark:");
int mark=sc.nextInt();
String Str=mark>=90?"Excellent":mark>=75?"Good":mark>=50?"Average":mark<=50?"poor":"Fail";
System.out.print(Str);
}
}