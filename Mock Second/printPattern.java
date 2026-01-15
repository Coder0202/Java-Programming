 //Q4. Write a java program to print this pattern. 
 
   class printPattern
   {
   public static void main(String x[])
   { 
    for(int i=1;i<=9;i++)
    { for(int j=1;j<=18;j++)
     {
      if(i==5||j==5||j==6-i||j==4+i||j==14-i||i==j+4)
         {
        System.out.print("*");
          
          }
         else
          {
            System.out.print(" ");
            
           }
      }
     System.out.println("");
     }
    }
   }