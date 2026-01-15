/* Q18. Write a program to replace a character in a string.
 Input: banana, 
replace a with o
 Output : bonono */
import java.util.*;
class replaceCharacter
{
  public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  System.out.print("Enter String:");
  String s=sc.nextLine();
  String s2=s.replace('a','o');
  System.out.print(s2);
  
  }
}