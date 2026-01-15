/* Q27. Reverse each word but keep word order same.
 Input : Java is fun
 Output : avaJ si nuf
 */
import java.util.*;
class StringReverseWord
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
		  
		  System.out.print(rev+" ");
		  
	}
 }
 
} 