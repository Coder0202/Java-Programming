//Q5. Write a Java program to display the following series using function :  
// 3   6   12   24   48   96  192  
// (Each term doubles from the previous term starting at 3)

class display
{
 public static void main(String x[])
  {
  display(3);
  }
public static void display(int num)
  {
   for(int i=num;i<=192;i*=2 )
      {
       System.out.print(" "+i+" ");
      }
  }
  


}