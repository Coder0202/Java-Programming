/* Q3. Write a program to find the maximum value from an integer ArrayList.
Explanation:
 You will learn:
How to compare elements
Store maximum value manually
Logical thinking without built-in methods */

import java.util.*;
class maximum
{  public static void main(String x[])
    {
	 ArrayList list =new ArrayList();
	 list.add(11);
	 list.add(12);
	 list.add(13);
	 list.add(14);
	 list.add(15);
	 list.add(16);
	 int max=Integer.MIN_VALUE;
	 for(int i=0;i<list.size();i++)
	 {int m=(int)list.get(i);
	   if(m>max)
	   {
	   max=m;
	   }
	 }
	 System.out.print(max);
	}
} 