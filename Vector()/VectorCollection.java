import java.util.*;
class VectorCollection
{
public static void main(String x[])
{
Collection c= new ArrayList();
c.add(12);
c.add(12);
c.add(12);
c.add(12);
c.add(12);

Vector v=new Vector(c);
System.out.print(v);
}
}