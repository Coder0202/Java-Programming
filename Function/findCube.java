//create function name getValue(int x) this function accept single value and calculate its square , cube and return from function 
import java.util.*;
class findCube
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    int value=sc.nextInt();
    int b[]=getCube(value);
    System.out.println("Cube:"+b[0]);
    System.out.println("Square:"+b[1]);
  }
  public static int[] getCube(int value)
  { int a[]=new int[2];
    
   int cube=value*value*value; 
   int square=value*value; 
   a[0]=cube;
   a[1]=square;
   return a;
   

  }

}