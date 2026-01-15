class patternNameLass2
{ public static void main(String x[])
  {  for(int i=1;i<=5;i++)
    { char ch='A';
      for(int j=1;j<=2*i-1;j++)
      {

      if(j<=i)
         {
        System.out.print(ch+" ");
        if(j<i)
          {
          ++ch;
          }
        else
          {
          --ch;
          }
         }else{
        System.out.print(ch--+" ");
         } 
        }
      System.out.println();
   }
  }
}