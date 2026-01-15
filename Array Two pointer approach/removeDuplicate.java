import java.util.Arrays;
import java.util.Scanner;

class removeDuplicate
{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
         int a[]=new int[5];
        System.out.println("Enter Array Element");
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();
        }
        int temp1=0;
        for(int k=0;k<a.length;k++)
        {
             for(int j=(k+1);j<a.length;j++)
        {   if(a[k]>a[j]){
              temp1=a[k];
             a[k]=a[j];
             a[j]=temp1;
           }
        }
    }
       int temp[]=new int[a.length];
       int j=0;
       temp[j++]=a[0];
       for(int i=0;i<a.length-1;i++)
       {
        if(a[i]!=a[i+1])
        {
            temp[j]=a[i+1];
            j++;
        }
       }
       
       System.out.println("Before Duplicate Remove");
       for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }
        System.out.println("");
       System.out.println("After Duplicate Remove");
       for(int i=0;i<j;i++)
        {
            System.out.print(temp[i]+" ");
        }
    }
}
