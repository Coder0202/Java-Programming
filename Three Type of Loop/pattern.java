import java.util.*;
class pattern{
public static void main(String x[]){
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
for(int i=1;i<=num;i++)
   {
  for(int j=1;j<=num;j++)
       { 
        if(i<=j)
        System.out.print("*");
        }
   System.out.println();
      }
  }
}
//output
//*****
//****
//***
//**
//*