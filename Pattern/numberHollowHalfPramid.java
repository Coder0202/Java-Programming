class numberHollowHalfPramid
{ public static void main(String x[])
  { for(int i=1;i<=5;i++)
     { boolean flag=true;
      for(int j=1;j<=5;j++)
        if((j==i||j==1)||(i==5))
         {
         System.out.print(j);
         }else {
       System.out.print(" ");
           }
       System.out.println();
     }
  }
}