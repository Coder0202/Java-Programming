class halfHollowPyramidEnd5
{ public static void main(String x[])
  { for(int i=1;i<=5;i++)
     {
      for(int j=1;j<=5;j++)
        if(j==6-i||i==1||j==1)
         {
         System.out.print(i+j-1);
         }else {
       System.out.print(" ");
           }
       System.out.println();
     }
  }
}