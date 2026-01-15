/* Q8. Write a java program to Reverse an integer ArrayList without using inbuilt reverse method.
Explanation:
 This improves:
Index manipulation
Swapping logic
Understanding list size

 */
import java.util.*;
class Reverse
{
  public static void main(String x[])
  {
  ArrayList<Integer> list=new <Integer> ArrayList();
  list.add(12);
  list.add(13);
  list.add(14);
  list.add(15);
  list.add(26);
  int size=list.size();
   System.out.println("Before");
   for(int i=0;i<list.size();i++)
  {
  System.out.println("\t"+list.get(i));
  }
  for(int i=0;i<size/2;i++)
  {
  int temp=list.get(i);
  list.set(i,list.get(size-1-i));
  list.set(size-1-i,temp);
  }
  System.out.println("Aftre");
   for(int i=0;i<list.size();i++)
  {
  System.out.println("\t"+list.get(i));
  }
  }
  
}