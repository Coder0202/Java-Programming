//Q32. Write a java program to display 1 to nth Duck Number.
import java.util.*;
class nThDuckNumber
{
public static void main(String x[])
  {
Scanner sc=new Scanner(System.in);
int no =sc.nextInt();
int rem=0,i=1,count=0;
while(i<=no)
     { 
  boolean flag=false;  
   int j=i;
   while(j!=0)
         {  rem=j%10;
            j=j/10;
      
        if(rem==0)
              {
                flag=true;
                 break;
               }

          } 

     if(flag)
        {
         ++count;
           }     
      i++;
  
    } 
    System.out.print("Total Number Of DuckNumber:"+count);  
  }
}