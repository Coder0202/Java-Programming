/* Q25. Two strings are anagrams if they contain same characters with same frequency.
 Input : listen, silent
 Output : Anagram
 */
import java.util.*;
class StringAnagrams
{
 public static void main(String x[])
 {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter String:");
   String s=sc.nextLine();
   System.out.print("Enter String:");
   String s1=sc.nextLine();
    
     char []ch=s.toCharArray();
     char []ch1=s1.toCharArray();
	 if(ch.length!=ch1.length)
	 {
	 System.out.print("Not Anagram");
	 }
	 boolean flag=false;
	 for(int i=0;i<ch.length;i++)
	 {
	   for(int j=0;j<ch1.length;j++)
	      {
		  if(ch[i]==ch1[j])
		   {
			   flag=true;
			   break;
		   }
		  }
	 }
	 if(flag)
	 {
	 System.out.print("Anagram");
		   }
		   else
		   {
		    System.out.print("Not Anagram");
		   }
 }
}