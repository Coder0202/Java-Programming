//Q21. Write a java program to find duck number of a array.
import java.util.*;
class findDuckNumber
{
public static void main(String x[])
 { Scanner sc=new Scanner(System.in);
   int a[]=new int[5];
 for(int i=0;i<a.length;i++)
     {
    a[i]=sc.nextInt();
     }
   for(int i=0;i<a.length;i++)
     { int num=a[i];
      int temp=num;
       boolean flag=false;
      while(temp!=0)
       {
        int rev=temp%10;
    if(rev==0){
          flag=true;
          break;
              }
      temp=temp/10;

 
       }
 if(flag&&num>=10)
   {System.out.println("Duck Number:"+num);}else{System.out.println("Not Duck Number:"+num);}
    }
  }
}