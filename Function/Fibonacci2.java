//Write a function to generate the Fibonacci series up to n terms.
class Fibonacci
{
    static void fibo(int n)
    {
        int a=0,b=1,c;
        for(int i=1;i<=n;i++)
        {
        c=a+b;
        System.out.print(c);
        a=b;
        b=c;
        }

    }
    public static void main(String x[])
     {
        fibo(10);
     }
}