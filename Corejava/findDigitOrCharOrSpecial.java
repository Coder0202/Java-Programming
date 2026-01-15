import java.util.*;
class findDigitOrCharOrSpecial
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
char ch=sc.next().charAt(0);
String str=ch>='a'&&ch<='z'&&ch>='A'&&ch<='Z'?"Alphabet":ch>='0'&&ch<='9'?"Number":"Special charectar";
System.out.println(str);
}
}