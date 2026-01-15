import java.util.*;
class CollectionsMAX 
{ public static void main(String x[])
  {
  List list=new ArrayList();
  list.add(40);
  list.add(50);
  list.add(60);
  list.add(70);
  list.add(80);
  
  Object maxv=Collections.max(list);
  Object minv=Collections.min(list);
  System.out.println("MAX NUMBER:"+maxv);
  System.out.println("MIN NUMBER:"+minv);
  System.out.println("Before Swapping:"+list);
  Collections.swap(list,1,3);
  System.out.println("After Swapping:"+list);
  System.out.println("Before Reverse:"+list);
  Collections.reverse(list);
   System.out.println("After Reverse:"+list);
  
  
  }
}