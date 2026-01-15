//Q34. Write a java program to display 1 to nth Armstrong Number.

 import java.util.*;
 class nThArmstrongNumber
{
public static void main(String x[])
   { 
        Scanner sc=new Scanner(System.in);
       System.out.println("Enter number");
	  int num =sc.nextInt();
	 
  for(int i=1;i<=num;i++)
        {
             int no=i;
            int count=0,sum=0;
            int temp=no;
            while(no!=0)
	            {  ++count;
	                no=no/10;

                    }

	               no=temp;
	                 while(no!=0)
	                          {        
                               int rem = no % 10;
			          no  = no /10;
		               	   int p=1,j=1;
                                   
			          while( j<=count)
			                  {   
                                          p = p * rem;   
				              j++;
			                   }
			                  sum = sum+p;
	                            }
	                            if(temp==sum)
                                           {
	                                  System.out.println(sum);
                                            }   
                      
           }
   }
}
