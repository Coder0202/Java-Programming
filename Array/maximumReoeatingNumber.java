//Q10. Write a program in java to find the maximum repeating number in a given array.
//The array range is [0..n-1] and the elements are in the range [0..k-1] and k<=n..
// Expected Output:
// The given array is:
// 2 3 3 5 3 4 1 7 7 7 7
// The maximum repeating number is: 7

import java .util.*;
class maximumReoeatingNumber
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    System.out.print("Enter Array Element");
    for(int i=0;i<a.length;i++)
       {
       a[i]=sc.nextInt();
       } int count=0;
    for(int i=0;i<a.length-1;i++)
       {  if(a[i]==a[i+1])
              {
                 count++;
              }
            
        if(count>2){
        System.out.print("Number of repting:"+count);
        break;
        }else{
        System.out.print("No Repting Element");
          break;
             }
   
       }
    }
  
}

