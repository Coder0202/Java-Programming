/* Q23. Split the string into words and find the word with maximum length.
 Input : Java is very powerful
 Output : powerful
 */
import java.util.*;
class maximumWord
{
  public static void main(String x[])
  {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter String");
   String s=sc.nextLine();
   
   String []word= s.split(" ");
   
   String maxWord=word[0];
   
   for(int i=0;i<word.length;i++)
   {
   if(word[i].length()>maxWord.length())
   {
   maxWord=word[i];
   }
  
   }
   System.out.print(maxWord);
  }
}