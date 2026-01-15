class hollowFullPyramid
{ public static void main(String x[])
  { for(int i=1;i<=5;i++)
     { boolean flag=true;
      for(int j=1;j<=9;j++)
        if((j==6-i||j==4+i)||(i==5&&j%2!=0))
         {
         System.out.print("*");
         }else {
       System.out.print(" ");
           }
       System.out.println();
     }
  }
}