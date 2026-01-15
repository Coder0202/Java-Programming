
import java.util.*;
class kThLargerNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
     int a[]=new int[5];
     for(int i=0;i<a.length;i++)
     {
         a[i]=sc.nextInt();
     }
     System.out.print("Enter k:");
     int k=sc.nextInt();
      int temp=0;
      for(int i=0;i<a.length;i++)
      {
           for(int j=i+1;j<a.length;j++)
           {
              if(a[i]<a[j])
              {
               temp=a[i];
               a[i]=a[j];
               a[j]=temp;
              }
           }
     
      }
      System.out.print(a[k-1]);
    }
}