/*Q6. Write a java program to Check whether a given number exists in an ArrayList.
Explanation:
 You learn:
Linear search logic
Use of flag variable
Comparison using loop
*/

import java.util.*;
class FindNumber
{ public static void main(String x[])
  {
  ArrayList list =new ArrayList();
  list.add(12);
  list.add(13);
  list.add(15);
  list.add(11);
  list.add(17);
  list.add(19);
  list.add(12);
  list.add(18);
  
  int key=10;
  boolean flag =false;
  for(int i=0;i<list.size();i++)
  {
  int m=(int)list.get(i);
  if(m==key)
  {
  flag=true;
  break;
  }
  }
  if(flag)
  {
  System.out.print("Found");
  }else
  {
  System.out.print("Not Found");
  }
  
  }
}