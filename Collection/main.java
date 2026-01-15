import java.util.*;
class main
{
  public static void main(String x[])
  {
  Vector v=new Vector();
  pojo p1= new pojo("Avi",120);
  pojo p2= new pojo("Avi",120);
  pojo p3= new pojo("Avi",120);
  pojo p4= new pojo("Avi",120);
  pojo p5= new pojo("Avi",120);
  v.add(p1);
  v.add(p2);
  v.add(p3);
  v.add(p4);
  v.add(p5);
   Iterator i= v.iterator();
    while(i.hasNext())
	{
	Object obj = i.next();
	   pojo e=(pojo)obj;
	   System.out.println(e.getId()+"\t"+e.getName());

	}
  }
}
class pojo
{
  private String name;
  private int id;
  pojo()
  {
	  
  }
  pojo(String name,int id)
  {                
	this.name=name;
    this.id=id;	
  }
  public void setName(String name)
  {
  this.name=name;
  }
  public String getName()
  {
  return name;
  }
  public void setId(int id)
  {
  this.id=id;
  }
  public int getId()
  {
  return id;
  }
}