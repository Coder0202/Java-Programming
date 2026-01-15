/*3. Problem:
Return union of two unsorted arrays (unique elements only).
Input: [1, 2, 3] and [2, 3, 4, 5]
Output: [1, 2, 3, 4, 5]
*/

import java.util.Scanner;

class union
{
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
        int arr1[]=new int[5];
        int arr2[]=new int[5];
        System.out.print("Enter Value Of Array First:");
        for(int i=0;i<arr1.length;i++)
        {
            arr1[i]=sc.nextInt();
        }
        System.out.print("Enter Value Of Array Second:");
        for(int i=0;i<arr1.length;i++)
        {
            arr2[i]=sc.nextInt();
        }

         for(int i=0;i<arr1.length;i++)
        {
            System.out.print(arr1[i]+" ");
        }

         for(int i=0;i<arr2.length;i++)
        {
           boolean flag=false;
            for(int j=0;j<arr1.length;j++)
            {
                if(arr2[i]==arr1[j])
                    {
                     flag = true;
                        break;
                    }
                
            }
       
       if(!flag)
        {
            System.out.print(arr2[i]+" ");
        }
        }
       
    }
} 