//15. Write program to create array of size 5 and reverse it
import java.util.*;
class reverse{
    public static void main(String x[])
    {
        Scanner sc=new Scanner(System.in);
        int a[]=new int[4];
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        for(int i=0,j=a.length-1;i<j;i++,j--)
        {
            int temp=a[i];
            a[i]=a[j];
            a[j]=temp;
        }
        for(int i=0;i<a.length;i++)
        { 
            System.out.print(" "+a[i]);
        }
    }
}