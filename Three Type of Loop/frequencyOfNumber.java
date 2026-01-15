  //Q35. Write a java program to find the frequency of each digit in a given integer.

import java.util.*;
class frequencyOfNumber
{
public static void main(String[] args) {
       int a[]={10,20,10,30,20,40,40};
                 
       for(int i=0;i<a.length;i++)
       {
           int x=a[i];
           int count=0;
           if(x==-1)
           continue;
        for(int j=0;j<a.length;j++)
        
          {
              if(a[j]==x)
              {
                  count++;
                  a[j]=-1;
              }
          }
           System.out.println(x+"Frequance:"+count);  
       }
     
    }
}