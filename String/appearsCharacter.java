/*Q21. Traverse the string and count how many times each character appears.
 Input : programming
 Output : p=1 r=2 o=1 g=2 a=1 m=2 i=1 n=1
*/

import java.util.*;
class appearsCharacter
{
  public static void main(String c[])
  {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter String:");
   String s=sc.nextLine();
   char []a=s.toCharArray();
   for(int i=0;i<a.length;i++)
   { int count=0;
       
	   if(a[i]=='@')
	   {
		   continue;
	   }
	   char ch = a[i]; 
      for(int j=0;j<a.length;j++)
      {
	  if(a[j]==ch)
	    {
		count++;
		a[j]='@';
		}
      }
	  System.out.println(ch+":"+count);
	  
   }
  
  }
}