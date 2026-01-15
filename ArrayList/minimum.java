/* Q4. Create an ArrayList and find the minimum element.
Explanation:
 Similar to max logic, this improves:
Conditional checking
Traversal logic
 */
 import java.util.*;
class minimum
{
  public static void main(String x[])
   {
    ArrayList list =new ArrayList();
	 list.add(11);
	 list.add(12);
	 list.add(13);
	 list.add(14);
	 list.add(15);
	 list.add(16);
	 int min=Integer.MAX_VALUE;
	 for(int i=0;i<list.size();i++)
	 {int m=(int)list.get(i);
	   if(m<min)
	   {
	   min=m;
	   }
	 }
	 System.out.print(min);
   }
}