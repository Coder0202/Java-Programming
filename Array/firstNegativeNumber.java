//Find First Negative Number in Every Window of Size K
//For each window of size k, find the first negative number.
import java.util.*;
class firstNegativeNumber
{ public static void main(String c[])
  { Scanner sc=new Scanner(System.in);
    System.out.print("Enter Arrays Element");
    for(int i=0;i<a.length;i++)
    {
    a[i]=sc.nextInt();
    }
    for(int i=0;i<length-k+1;i++)
     { for(int j=0;j<i+k;j++)
     {
        if(a[i]>0)
          {
          System.out.print(a[i]+" ");
           break;
          }
       }
     }
  }
} 
