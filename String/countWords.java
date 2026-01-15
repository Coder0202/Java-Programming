/* Q10. Write a program to count total words in a string.
 Input : Java is easy
 Output : 3
 */
import java.util.*;
class countWords
{
  public static void main(String x[])
  {
   Scanner sc=new Scanner(System.in);
   String s=" Java is easy";
   
   String words[]=s.trim().split("\\s+");
   
   
   System.out.print(words.length);
   
  }
}