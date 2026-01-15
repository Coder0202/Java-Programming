/*Q25. Write a java program to Check Number Is Armstrong Number or Not.
Example : A number is thought of as an Armstrong number if the sum of its own digits raised to the power number of digits gives the number itself.
      For example, 0, 1, 153, 370, 371, 407 are three-digit Armstrong numbers and, 1634, 8208, 9474 are four-digit Armstrong numbers and there are many more.
*/
import java.util.*;
public class checkNumberIsArmstrongNumberOrNot
{  public static void main(String x[])
   {  Scanner xyz  = new Scanner(System.in);
       int no,count=0,temp,sum=0;
	   System.out.println("Enter number");
	   no=xyz.nextInt();
	   temp=no;
	   while(no!=0)
	   {  ++count;
	      no=no/10;
	   }
	   no=temp;
	   while(no!=0)
	   {         int rem = no % 10;
			 no  = no /10;
			 int p=1;
			 for(int j=1; j<=count ; j++)
			 {       p = p * rem;   
			 }
			 sum = sum+p;
	   }
	   String msg = temp ==sum?"Armstrong":"Not Armstrong";
	   System.out.println(msg);
   }
}
