/* Q5. Store numbers in an ArrayList and count how many are even and how many are odd.
Explanation:
 This helps practice:
Modulus operator %
Condition-based counting
Iteration over collections */

import java.util.*;
class EvenOdd
{
  public static void main(String x[])
   {
    ArrayList list =new ArrayList();
	 list.add(11);
	 list.add(12);
	 list.add(13);
	 list.add(14);
	 list.add(15);
	 list.add(17);
	 int Ecount=0;
	 int Ocount=0;
	 for(int i=0;i<list.size();i++)
	 {int m=(int)list.get(i);
	   if(m%2==0)
	   {
	   Ecount++;
	   }
	   else
	   {
	   Ocount++;
	   }
	 }
	 System.out.println("Even:"+Ecount);
	 System.out.println("ODD:"+Ocount);

   }
}