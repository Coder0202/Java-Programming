/* Q15. Write a program to count digits in a string.
 Input : abc123
 Output : 3 */
import java.util.*;
class countDigit
{
  public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  System.out.print("Enter String:");
  String s=sc.nextLine();
  int count=0;
  for(int i=0;i<s.length();i++)
  {
  char ch=s.charAt(i);
   if(ch>='0'&&ch<='9')
   {
   count++;
   }
  
  }
 System.out.print(count);
  }
}