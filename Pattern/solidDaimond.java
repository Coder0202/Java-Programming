class solidDaimond
{ public static void main(String x[])
  {  for(int i=1;i<=10;i++)
    { boolean flag=true;
      for(int j=1;j<=9;j++)
      {

      if(((j>=6-i&&j<=4+i&&i<=5)||(j>=i-5&&j<=15-i&&i>5))&&flag)
         {
        System.out.print("*");
            flag=false;
          }else{
        System.out.print(" ");
           flag=true;
         } 
        }
      System.out.println();
   }
  }
}