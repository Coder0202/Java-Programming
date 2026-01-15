/*Q2. Create a Vector of integers.
Store 10 numbers and count how many numbers are greater than 50.
Iteration
Logical comparison: num > 50
Counter concept
Explanation
Use a counter that increases each time the number is greater than 50.
*/
import java.util.*;
class Vectorcomparison
{
  public static void main(String x[])
  {
   Scanner sc=new Scanner(System.in);
   Vector v=new Vector();
   for(int i=0;i<10;i++)
      {
       System.out.print("Enter Value:");
       int value=sc.nextInt();
       v.add(value);
     
      }
      int count=0;
     for(int i=0;i<10;i++)
      {
       int v1=(int)v.get(i);
       if(v1>=50)
         {
         count++;
         }
      }
 
   System.out.print("Count of Number Greater Than 50 Is:"+count);
  


  }
}