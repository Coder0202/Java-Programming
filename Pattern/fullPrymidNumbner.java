class fullPrymidNumbner
{ public static void main(String x[])
  { for(int i=1;i<=5;i++)
     { int n=i;
      for(int j=1;j<=9;j++)
      { 
        if(j>=6-i&&j<=4+i)
          {
         System.out.print(n+" ");
         if(j<5)
           {
           ++n;
           }else{
           --n;
            }
           
         }else{
          System.out.print(" "); 
           } 
       
      }   
       
       System.out.println();
     }
  }
}
/*   1
   2 3 2
  3 4 5 4 3
 4 5 6 7 6 5 4
5 6 7 8 9 8 7 6 5*/