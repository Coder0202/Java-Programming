import java.util.*;
 class RemoveDuplicatesfromSortedArray
 { public static void main(String x[])
   { Scanner sc=new Scanner(System.in);
     int a[]=new int[5];
     System.out.print("Enter Array element");
     for(int i=0;i<a.length;i++)
        {
        a[i]=sc.nextInt();
        }
      Arrays.sort(a);
      for(int i=0,j=1;i<j;)
         {
          if(a[i]!=a[j])
            {
            System.out.print(a[i]);
            i++;
            j++;
            }else{
                  j++;
                 }
         }

   }
 }
 