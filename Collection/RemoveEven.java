/* Q7. Write a java program to Remove all even numbers from an integer ArrayList.
Explanation:
 This teaches:
Removing elements using remove(index)
Handling shifting of elements after removal
Reverse loop concept */
import java.util.*;
class RemoveEven
{
  public static void main (String x[])
  {
   ArrayList list =new ArrayList();
    list.add(10);
	list.add(11);
	list.add(12);
	list.add(13);
	list.add(14);
	for(int i=0;i<list.size();i++)
	{
	 if((int)list.get(i)%2==0)
	 {
	 list.remove(i);
	 }
	}
	for(int i=0;i<list.size();i++)
	{
     System.out.println(list.get(i));
	}
  }
}