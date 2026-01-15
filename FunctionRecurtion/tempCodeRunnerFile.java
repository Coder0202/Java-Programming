import java.util.*;
public class exFunctonRecurtion 
{
    public static void main(String[] args) 
    { Scanner sc=new Scanner(System.in);
        int b=sc.nextInt();
        show(1,b);
        
    }
    public static void show(int x,int b) 
    {
        if(x<=10)
        {
            System.out.println("End");
        }else{
            System.out.println(x*b);
            show(++x,b);
        }
        
    }
    
}
