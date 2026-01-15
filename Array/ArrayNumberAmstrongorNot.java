//Q23. Write a java program to find the armstrong number of an array. 
  import java.util.*;
class ArrayNumberAmstrongorNot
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
          { int no=a[i];
           int temp=no;
           int sum=0,count=0;
	   while(no!=0)
	   {  ++count;
	      no=no/10;
	   }
	   no=temp;
	   while(no!=0)
	   {  int rem = no % 10;
		 no  = no /10;
		 int p=1,j=1;
		 while( j<=count)
		 {       p = p * rem;   
			   j++;
		 }
		 sum = sum+p;
	   }
        
	       
           if(sum==temp)
            System.out.println("Amstrong Number:"+a[i]);
             else
             System.out.println("Not Amstrong Number:"+a[i]);
          
     }
   }
}
