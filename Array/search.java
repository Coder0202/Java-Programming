//13. Write program to create array of size 5 and input search key value and search value in array
import java.util.*;
class search{
    public static void main(String x[])
    { Scanner sc=new Scanner(System.in);
        int a[]=new int[5];

        System.out.print("Enter Value Of Array:");
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
         System.out.print("Enter Skey :");
        int skey=sc.nextInt();
        boolean flag=false;
        int b=0;
        for(int i=0;i<a.length;i++)
        { 
            if(a[i]==skey)
            {
                 b=a[i];
               flag=true;
               break;
            }
           
        }
        if(flag)
        {
            System.out.print("Skey Found");
        }
        else
        {
            System.out.print("Skey Not Found");
        }
    }
}