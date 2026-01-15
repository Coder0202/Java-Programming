/* Q12. Write a program to print the last character of a string.
 Input : India
 Output : a
 */
import java.util.*;
class lastCharacter
{
  public static void main(String x[])
  {
	  Scanner sc=new Scanner(System.in);
  String s=sc.nextLine();
  char a=s.charAt(s.length()-1);
  System.out.print(a);
  }
}