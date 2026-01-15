//Sort Colors (Dutch National Flag Problem)
//Sort an array of 0s, 1s, and 2s using two/three pointers.
import java.util.*;
class sortColors
{ public static void main(String x[])
  {  Scanner sc=new Scanner(System.in);
    int a[]=new int[6];
    System.out.print("Enter Array Element");
     for(int i=0;i<a.length;i++)
        {
        a[i]=sc.nextInt();
        }int low = 0;
         int mid = 0;
         int high = a.length - 1;
        while (mid <= high) {
            if (a[mid] == 0) {
                int temp = a[low];
                a[low] = a[mid];
                a[mid] = temp;
                low++;
                mid++;
            } else if (a[mid] == 1) {
                mid++;
            } else if (a[mid] == 2) {
                int temp = a[mid];
                a[mid] = a[high];
                a[high] = temp;
                high--;
            }
        }
   for(int i=0;i<a.length;i++)
        {
  System.out.print(a[i]+" ");
        }

  }
}