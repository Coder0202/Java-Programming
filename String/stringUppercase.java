/* Q8. Write a program to convert a string into uppercase.
 Input : java
 Output : JAVA
 */
import java.util.*;
class stringUppercase
{
  public static void main(String x[])
  {
  Scanner sc=new Scanner(System.in);
  String s=sc.nextLine();
  String s2=s.toUpperCase();
  System.out.print("Upper Case:"+s2);
  
  }
}