/*
Q3. Take an ArrayList of integers, convert it to a Vector, then sort the Vector in ascending order manually (without using Collections.sort).
What you practice:
ArrayList → Vector conversion
Manual sorting (bubble sort / selection sort)
Vector methods like add(), get(), set()

*/
import java.util.*;
class SortArraylist
{
  public static void main(String x[])
   {
   ArrayList<Integer> list=new ArrayList();
    list.add(200);
    list.add(800);
	list.add(40);
    list.add(100);
    list.add(60);
    list.add(70); 
	
	 Vector<Integer> v=new Vector(list);
	 
	 for(int i=0;i<v.size();i++)
	    {
		 for(int j=0;j<v.size()-1-i;j++)
		 {
		 if(v.get(j)>v.get(j+1))
		 {
		 int temp=v.get(j);
		 v.set(j,v.get(j+1));
		 v.set(j+1,temp);
		 }
		 }
		}
		System.out.print(v);
	 
    
   }
}