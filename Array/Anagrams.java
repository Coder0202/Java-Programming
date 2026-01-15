//Check if Two Strings Are Anagrams (Using Sorting and Two Pointers)
//Check if two strings are anagrams using sorting and comparing via two pointers.
import java.util.*;
class Anagrams
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int a[]=new int[5];
    int b[]=new int[5];
    System.out.print("Enter First Array element");
    for(int i=0;i<a.length;i++)
       {
       a[i]=sc.nextInt();
       }
    System.out.print("Enter Second Array element");
    for(int i=0;i<b.length;i++)
       {
       b[i]=sc.nextInt();
       }
     Arrays.sort(a);
     Arrays.sort(b);    
    boolean flag=true;
   for(int i=0;i<a.length;i++)
      {
        if(a[i]!=b[i])
         { flag=false;
          break;
         }
      }
    if(flag)
    System.out.print("Anagram");
    else
    System.out.print("Not Anagram");
  }
}