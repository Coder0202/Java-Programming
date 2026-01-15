//Q5. Write a java program to input any character and check whether it is alphabet, digit or special 
//character.
import java.util.*;
class checkAlphabetOrDigit
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.print("Enter character :");
char ch=sc.next().charAt(0);
int value=(int)ch;
String str=(value<=65 && value>=90 || value<=97 && value>=122)?"alphabet":"digit or special";
System.out.print(str);
}
}
