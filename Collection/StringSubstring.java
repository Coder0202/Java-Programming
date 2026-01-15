/* Q20. Write a program to check whether a string contains a substring.
 Input: Java Programming, 
Java
 Output : Substring found
  */
import java.util.*;
class StringSubstring
{
  public static void main(String x[])
  {
   Scanner sc=new Scanner(System.in);
   
   System.out.print("Enter String:");
   String s=sc.nextLine();
   String s1=s.substring(0,5);
   System.out.print(s1);
  
  
  }
}