/* Q28. Write a java program to Check character whose frequency is 1 and appears first.
 Input : swiss
 Output : w

 */
import java.util.*;
class StringPrintFrequency1
{
 public static void main(String x[])
 {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter String:");
   String s=sc.nextLine();
   char []a=s.toCharArray();
   for(int i=0;i<a.length;i++)
	 { 
	    int count=0;
	   for(int j=0;j<a.length;j++)
	      {
		  if(a[i]==a[j])
		     {
			 count++;
			
			 }
		  }
		   if(count==1)
			   {
			   System.out.print(a[i]);
			   break;
			   }
	}
 }
} 