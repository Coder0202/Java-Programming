/*
Q2. Create two ArrayLists containing integers. Merge them into a new ArrayList but avoid adding repeated numbers.
What you practice:
Merging lists
Checking for duplicates (contains)
Building logical flow to avoid sets

*/
import java.util.*;
class MergeArrayLists
{  
  public static void main(String x[])
  {
   ArrayList<Integer> list1=new ArrayList();
   list1.add(20);
   list1.add(30);
   list1.add(40);
   list1.add(60);
   
   ArrayList<Integer> list2=new ArrayList();
   list2.add(20);
   list2.add(50);
   list2.add(70);
   list2.add(90);
   
  ArrayList<Integer> merge=new ArrayList();
  for(int num:list1)
      {
		 merge.add(num);
	  }
	  for(int num:list2)
      {
	  if(!merge.contains(num))
	     {
		 merge.add(num);
		 }
	  }
	  System.out.print(merge);
  }

}