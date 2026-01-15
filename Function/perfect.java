//Write a function to check if a number is a perfect number.
class perfect {
    public static void fact(int n)
    {
     int sum=0;
     for(int i=1;i<n;i++)
     {
        if(n%i==0)
        {
            sum=sum+i;
        }
     } 
        if(sum==n)
        System.out.print("Perfect Number");
        else
        System.out.print("Not Perfect Number");
    }
    public static void main(String x[])
    {
        fact(28);
    }
}