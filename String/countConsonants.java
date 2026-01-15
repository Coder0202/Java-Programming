/* Q5. Write a program to count consonants in a string.
 Input: Computer
 */
import java.util.*;
class countConsonants
{
  public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter String");
  String s=sc.nextLine();
  int count=0;
  for(int i=0;i<s.length();i++)
  {
	  char ch = s.charAt(i);
  if(!(ch=='o'||ch=='i'||ch=='e'||ch=='a'||ch=='u'||
 ch=='O'||ch=='I'||ch=='E'||ch=='A'||ch=='U'))
  {
  count++;
  }
  }
  System.out.print(count);
  }
}