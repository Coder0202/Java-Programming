/*
4. Product of Array Except Self
Description:
Return a list output where each element is the product of all other elements. No division allowed.
Example:
Input: [1,2,3,4]
Output: [24,12,8,6]
*/
import java.util.*;
class ProductArrayExcept
{  
   public static void main(String x[])
   {
   ArrayList list=new ArrayList();
   list.add(10);
   list.add(11);
   list.add(12);
   list.add(13);
   list.add(14);
   ArrayList ans= Product( list);
   System.out.print(ans);
   }
   public static ArrayList Product(ArrayList list)
   {
   ArrayList result=new ArrayList();
   for(int i=0;i<list.size();i++)
   { int p=1;
      for(int j=0;j<list.size();j++)
      {
	  if(i!=j)
	    {
         p=p*(int)list.get(j);
		 }
       }
	   result.add(p);
   }
   return result;
   }
}