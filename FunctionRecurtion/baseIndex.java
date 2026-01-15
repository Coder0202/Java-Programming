//input two values consider first as base and second index and calculate its power using recursion 

import java.util.Scanner;

class baseIndex
{
    public static void main(String[] args) 
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Base Value:");
        int base=sc.nextInt();
        System.out.println("Enter Index Value:");
        int index =sc.nextInt();
        getData(base, index, 1);
        
    }
    public static void getData(int base,int index,int p)
     {
        if(index!=0)
        {
            p=p*base;
            getData(base, --index, p);
        }
        else
        {
            System.out.println(p);
        }
        
    }
}