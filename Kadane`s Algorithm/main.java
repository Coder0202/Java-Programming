
class main
{
public static void main(String x[])
{
amm a=null;
a=new app;
a.det(12,32);
a=new apq;
a.det(12,43);

}

}

abstract class amm
{
   int a,b;
   void setData(int s,int b)
         {
          this.a=s;
          this.b=b;
         
         }
 abstract void det();
          
}
class app extends amm
{
 void det()
           {
           System.out.print(a-b);
           }

}
class apq extends amm
{
 void det()
           {
           System.out.print(a*b);
           }

}
