import java.util.*;
class map
{ 
  public static void main(String x[])
  {
  TreeMap m=new TreeMap();
  m.put(2,"A");
  m.put(1,"B");
  m.put(4,"C");
  m.put(3,"D");
  m.put(8,"E");
  m.put(1,"F");
   
   Set<Map.Entry> set=m.entrySet();
   for(Map.Entry map:set)
   {
   System.out.println(map.getKey()+"\t"+map.getValue());
   System.out.println();
   }
  }
}