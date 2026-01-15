/* Q11. Write a program to print the first character of a string.
 Input : Apple
 Output : A
 */
 
 import java.util.*;
class firstCharacter
{
  public static void main(String x[])
  {
	  Scanner sc=new Scanner(System.in);
  String s=sc.nextLine();
  char a=s.charAt(0);
  System.out.print(a);
  }
}