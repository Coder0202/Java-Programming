/* Q19. Write a program to count occurrence of a given character in a string.
  Input: programming, 
 	Character→ g
  Output: 2
 */
import java.util.*;
class countOccurrence
{
  public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  System.out.print("Enter String:");
  String s=sc.nextLine();
  System.out.print("Enter Key:");
  char ch=sc.next().charAt(0);
  int count=0;
  for(int i=0;i<s.length();i++)
  {
  char c=s.charAt(i);
  if(c==ch)
  {
  count++;
  }
  }
  System.out.print("character Occurrence:"+count);
 }
}