/*
Q4. Take a Vector and add 8 integers.
 Accept a number from the user and check if it exists in the Vector.
Searching using loop
Logical condition:
 if (vector.get(i) == searchValue)


Explanation
Compare each element with the search number.
 If matched, set a boolean flag to true.

*/

import java.util.*;
class VectorNumberExists
{
   public static void main(String x[])
   {
   Scanner sc=new Scanner(System.in);
   Vector v=new Vector();
   for(int i=0;i<6;i++)
   {
   System.out.print("Enter Value:");
   int value=sc.nextInt();
   v.add(value);
   }
    System.out.print("Enter Value Key:");
   int key=sc.nextInt();
   Iterator i=v.iterator();
   boolean flag=false;
   while(i.hasNext())
   {
   Object obj=i.next();
   int num=(int)obj;
   if(num==key)
   {
	   flag=true;
   }
   
   }
   if(flag){
   System.out.print("Key found"+key);
   }
   else
   {
	System.out.print("Key Not found");   
   }
   }

} 