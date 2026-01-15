/*
Q17. Write a program to find ASCII value of a character from a string.
 Input : A
 Output : 65
*/
import java.util.*;
class ASCLLValue
{
  public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  System.out.print("Enter String:");
  String s=sc.nextLine();
  for(int i=0;i<s.length();i++)
  {
  int ch=s.charAt(i);
  System.out.println("ASCLL Value Is:"+s.charAt(i)+"-->"+ch);
  }
  
  }
}