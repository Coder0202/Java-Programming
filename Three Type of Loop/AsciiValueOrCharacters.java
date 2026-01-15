//Q15. Write a java program to print all ASCII characters with their values

import java.util.*;
class AsciiValueOrCharacters
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);

char ch='a';
while(ch<='z')
{
System.out.print(ch+"=");
int a=(int)ch;
System.out.println(a);
ch++;
}
}

}