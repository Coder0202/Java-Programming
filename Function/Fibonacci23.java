//Write a function to generate the Fibonacci series up to n terms.
class Fibonacci23
{
    static void fibo(int n)
    {
        int a=0,b=1,c;
           System.out.print(a+" "+b+" ");
        for(int i=1;i<=n;i++)
        {
        c=a+b;
        System.out.print(c+" ");
        a=b;
        b=c;
        }

    }
    public static void main(String x[])
     {
        fibo(10);
     }
}