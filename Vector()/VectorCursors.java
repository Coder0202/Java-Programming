 
import java.util.*;
class VectorCursors
{
public static void main(String x[])
{
Vector c=new Vector();
c.add(12);
c.add(13);
c.add(14);
c.add(15);
c.add(16);

Iterator i = c.iterator();

while(i.hasNext())
{
Object obj=i.next();
System.out.println(obj);

}

}
}