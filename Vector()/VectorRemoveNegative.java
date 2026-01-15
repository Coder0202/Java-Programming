/*
Q5. Create a Vector of 10 integers (including negative numbers).
 Remove all negative values and print the updated Vector.
Condition: num < 0
Removing elements
Using loop carefully when removing values
Explanation
Negative numbers are less than 0.
 You can use a loop with index backward to safely remove elements.
*/
import java.util.*;
class VectorRemoveNegative
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    Vector v=new Vector();
	for(int i=0;i<6;i++)
	{
	System.out.print("Enter Value:");
	int value=sc.nextInt();
	v.add(value);
	}
	for(int i=v.size()-1;i>0;i--)
	{ int num=(int)v.get(i);
	if(num<0)
	{
		v.remove(i);
	}
	}
	 System.out.println("\nUpdated Vector (no negative numbers):");
        System.out.println(v);

  
  }

}