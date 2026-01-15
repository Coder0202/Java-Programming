/* Q22. Print only unique characters while maintaining original order.
 Input : banana
 Output : ban
 */
import java.util.*;
class uniqueCharacters
{
   public static void main(String x[])
   {
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter String:");
   String s=sc.nextLine();
   char []a=s.toCharArray();
   
   for(int i=0;i<a.length;i++)
   {
   boolean flag=true;
   for(int j=0;j<i;j++)
   {
   if(a[i]==a[j])
   {
    flag=false;
	break;
   }
   }
   if(flag)
   {
    System.out.print(a[i]);
   }
   }
   }
}