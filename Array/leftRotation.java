//write a program create array with size of 5 preform left rotation by 1
import java.util.*;
class leftRotation
{ public static void main(String x[])
  { Scanner sc =new Scanner(System.in);
     int a[]= new int[5];
    for(int i=0;i<a.length;i++)
    {
     a[i]=sc.nextInt();
    } int temp=0;
    for(int i=0;i<a.length-1;i++)
      {
      if(i==0){
      temp=a[i];
       a[i]=a[i+1];
      }else{
     a[i]=a[i+1];
      }
     }
     a[a.length-1]=temp;
      for(int j=0;j<a.length;j++)
      {
       System.out.print(a[j]+" ");
       }

   }
}