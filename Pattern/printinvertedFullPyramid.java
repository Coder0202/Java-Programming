class printinvertedFullPyramid
{ public static void main(String x[])
  {
   for(int i=5;i>=1;i--)
   { Boolean flag=true;
     for(int j=9;j>=1;j--)
     {  if(j>=6-i&&j<=4+i&&flag)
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