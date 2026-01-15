/*Q3. Store any 7 integers in a Vector.
 Calculate and print the sum of all elements.
Addition operation
Looping through Vector
*/
import java.util.*;
class VectorSum1
{  
  public static void main(String x[])
  {
   Scanner sc=new Scanner(System.in);
   Vector v=new Vector();
   for(int i=0;i<5;i++)
      {
      System.out.print("Enter valure:");
	  int value=sc.nextInt();
	  v.add(value);
      }
	  int sum=0;
	 for(int i=0;i<5;i++)
	 {
	 int num=(int)v.get(i);
	 sum=sum+num;
	 }
	 System.out.print("Sum of All Number:"+sum);
  }
}