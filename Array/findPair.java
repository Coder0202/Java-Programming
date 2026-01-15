/*2. Problem:
Count all pairs in an array whose sum is equal to a given number.
Input: arr = [1, 5, 7, -1, 5], sum = 6
Output: 3 (pairs: (1,5), (7,-1), (1,5))

*/
import java.util.*;
class findPair{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a[]=new int[5];
        System.out.println("Enter Value of Array:");
        for(int i=0;i<a.length;i++)
        {
            a[i]=sc.nextInt();

        }
        System.out.println("Enter Key Value:");
        int key=sc.nextInt();
        for(int i=0;i<a.length;i++)
        {
            for(int j=i+1;j < a.length;j++)
            {
                if(a[i]+a[j]==key)
                {
                    System.out.println("("+a[i]+" "+a[j]+")");
                }
            }
        }


    }
}