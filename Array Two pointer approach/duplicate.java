import java.util.Arrays;
import java.util.Scanner;

class apnaCollege
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a[]=new int[7];
        System.out.println("Enter Array Element");
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        Arrays.sort(a);
         for(int i=0;i<a.length;i++)
        {
        
             System.out.print("\t"+a[i]);
        }
        System.out.println("");
        int k=0;
        for(int j=1;j<a.length-1;j++)
        {
            if(a[k]<a[j])
            {
                int temp=a[k+1];
                a[k+1]=a[j];
                a[j]=temp;
                k++;
            }
        }
        for(int i=0;i<a.length;i++)
        {
             System.out.print("\t"+a[i]);
        }
       
    }
}