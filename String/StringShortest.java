import java.util.*;
class StringShortest
{ public static void main(String b[])
    { Scanner sc=new Scanner(System.in);
     String shot=sc.nextLine();
     int y=0;
        int x=0;
     for(int i=0;i<shot.length();i++)
     { 
        char at =shot.charAt(i);
        if(at=='S')
        {
          y--;
        }else if(at=='N')
        {
            y++;
        }else if(at=='W')
        {
            x--;
        }else{
            x--;
        }
     }
     int x2=x*x;
     int y2=y*y;
     int  result=(int)Math.sqrt(x2+y2);
     System.out.println(result);
    }

}