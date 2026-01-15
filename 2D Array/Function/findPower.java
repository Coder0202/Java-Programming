//create function name as int getPow(int base,int index): this function can accept two values of type integer and calculate its power and return it.

import java.util.*;
class findPower
{
 public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    System.out.print("Enter Base:");
    int b=sc.nextInt();
    System.out.print("Enter Index:");
    int v=sc.nextInt();
    int rev=pow(b,v);
    System.out.print(rev);
  }
 public static int pow(int base,int index){
   int p=1;
  for(int i=1;i<index;i++)
    {
     p=p*base;
     
    }
    
  return p;
                                         }

}