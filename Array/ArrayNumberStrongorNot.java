//Q22. Write a java program to find a strong number of an array.
import java.util.*;
class ArrayNumberStrongorNot
{
    public static void main(String x[])
    {   Scanner sc=new Scanner(System.in);
        int a[]=new int[5];
        System.out.print("Enter Array Element");
        for(int i=0;i<a.length;i++)
          {
          a[i]=sc.nextInt();
          }
       for(int i=0;i<a.length;i++)
          { 
            int num=a[i];
            int temp=num;
            int sum=0,r=0,f=1;
         
           while(num!=0)
              {
                 r=num%10;
                  num=num/10;
                  f=1;
                }
                 for(int j=1;j<=r;j++)
                    {
                    f=f*j;
                    }
                   sum=sum+f;
               
           if(sum==temp)
            System.out.println("Strong Number:"+a[i]);
             else
             System.out.println("Not Strong Number:"+a[i]);
          
         
          }
     
    }
}