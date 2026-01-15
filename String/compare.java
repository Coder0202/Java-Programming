/* Q13. Write a program to compare two strings.
 Input: String1- Java, String2- Java
 Output : Strings are equal
 */
import java.util.*;
class compare 
{
  public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  System.out.print("Enter String:");
  String s1=sc.nextLine();
   System.out.print("Enter String:");
   String s2=sc.nextLine();
   if(s1.equals(s2))
   {
    System.out.print("Equal");
   }
   else
   {
    System.out.print("Not Equal");
   }
  
  }
}