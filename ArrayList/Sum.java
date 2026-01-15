/* Q2. Create an ArrayList of integers and calculate the sum of all elements.

	Explanation:
	 This question practices:
Iterating over ArrayList
Performing arithmetic operations
Using get(index) method */

import java.util.*;
class Sum
{
   public static void main(String x[])
    {
	ArrayList list=new ArrayList();
	list.add(12);
	list.add(13);
	list.add(14);
	list.add(15);
	list.add(16);
	int sum=0;
	for(int i=0;i<list.size();i++)
	{
		sum=sum+(int)list.get(i);
	}
	System.out.print(sum);
	}
}