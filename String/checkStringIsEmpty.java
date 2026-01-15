/* 14. Write a program to check whether a string is empty or not.
 Input : " "
 Output : String is empty
 */
import java.util.*;
class checkStringIsEmpty
{
  public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  System.out.print("Enter String");
  String s=sc.nextLine();
  boolean s3=s.isEmpty();
  if(s3)
  {
   System.out.print("String Empty");
  }
  else
  {
  System.out.print(" String Is NOTEmpty");
  }
  
  }
}