/* Q1. Create an ArrayList of integers. Add 5 numbers and display all elements using a loop.
Explanation:
	This helps you understand:
How to declare an ArrayList
How to add elements using add()
How to traverse an ArrayList using for loop */
import java.util.*;
class add1
{
	public static void main(String x[])
	{
		ArrayList list =new ArrayList();
		list.add(12);
		list.add(13);
		list.add(14);
		list.add(15);
		list.add(16);
		list.add(17);
		
		for(int i=0;i<list.size();i++)
		{
			System.out.print(list.get(i)+"\t");
		}
	}
}