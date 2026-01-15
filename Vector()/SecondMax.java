/*
Q5. Take an integer array, store it in a Vector, and determine the second largest number without sorting.
What you practice:
Max/second-max tracking
Using Vector get() method
Efficient single-pass logic

*/
import java.util.*;
class SecondMax
{  public static void main(String x[])
   {Scanner sc=new Scanner(System.in);
   int arr[]=new int[5];
    for(int i=0;i<arr.length;i++)
	 {
	 System.out.print("Enter Value:");
	 arr[i]=sc.nextInt();
	 }
	 int max=arr[0];
	 int smax=Integer.MIN_VALUE;
	 Vector<Integer> v =new Vector();
	 for(int num:arr)
	 {
	 v.add(num);
	 }
	 
	 for(int i=0;i<v.size();i++)
	 {int val= v.get(i);
	 if(val>max)
	   {
	   smax=max;
	   max=val;
	   }
	 else if(val!=max&&val>smax)
	        {
			smax=val;
			}
	 }
	 System.out.print("Second Max:"+smax);
   }
  
}