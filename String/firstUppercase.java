/* Q24. Write a java program to convert first character of each word to uppercase.
 Input : java is easy
 Output : Java Is Easy
 */
import java.util.*;
class firstUppercase
{
 public static void main(String x[])
 {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter String:");
   String s=sc.nextLine();

   String [] word=s.split(" ");
   String result="";

   for(int i=0;i<word.length;i++)
   {
     if(word[i].length()>0)
     {
       result = result 
              + word[i].substring(0,1).toUpperCase()
              + word[i].substring(1)
              + " ";
     }
   }
   System.out.print(result.trim());
 }
}
