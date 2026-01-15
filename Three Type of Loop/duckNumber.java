//Q23. Write a java program to Check Number Is Duck Number or Not.
//Example : A Duck number is a positive number which has zeroes present in it, For example 3210, 8050896, 70709 are all Duck numbers.

import java.util.*;
class duckNumber
{
public static void main(String x[])
   {
Scanner sc=new Scanner(System.in);
int no=sc.nextInt();
boolean flag=false;
int rem=0;
while(no!=0)
          {
           rem=no%10;
            no=no/10;
           if(rem==0)
                  {
                flag=true;
                  break;
                  }
          }
              if(flag)
                    {
              System.out.println("Duck Number");
                    }
                 else
                    {
              System.out.println("Not Duck Number");
                    }

   }
}