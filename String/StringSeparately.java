/* Q26. Write a java program to check each word separately to see if it reads same forward and backward.
 Input : madam level noon java
 Output : madam level noon
 */
import java.util.*;
class StringSeparately
{
 public static void main(String x[])
 {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter String:");
   String s=sc.nextLine();
   
   String []word=s.split(" ");
   
   for(int i=0;i<word.length;i++)
	 {
	   String w=word[i];
	   String rev="";
	   for(int j=w.length()-1;j>=0;j--)
	      {
		  rev=rev+w.charAt(j);
		  }
		  if(w.equals(rev))
		  {
		  System.out.print(w+" ");
		  }
	}
 }
 
} 