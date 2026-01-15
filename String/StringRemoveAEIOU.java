/* Q29. Write a java program to remove a, e, i, o, u from the string.
 Input : education
 Output : dctn
 */
import java.util.*;
class StringRemoveAEIOU
{
 public static void main(String x[])
 {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter String:");
   String s=sc.nextLine();
   String r="";
   
   for(int i=0;i<s.length();i++)
   {
	   char ch=s.charAt(i);
     if(!(ch=='o'||ch=='i'||ch=='e'||ch=='a'||ch=='u'||
          ch=='O'||ch=='I'||ch=='E'||ch=='A'||ch=='U'))
		  {
			  r=r+ch;
		  }
   }
   System.out.print(r);
 }
}