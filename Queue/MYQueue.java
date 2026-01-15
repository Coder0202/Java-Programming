import java.util.*;
class MYQueue
{
   private int q[]=new int[5];
   int front=0,rear=-1;
   
   void insert(int value)
   {
       if(rear==(q.length-1))
	   { System.out.println("Qeueue is full");
	   }
	   else{
	     rear=rear+1;
		 q[rear]=value;
	   }
   }
   void delete(){
   
     if((front==0 && rear==-1)||(front==(rear+1))){
	     System.out.println("Queue is empty");
		 front=0;
		 rear=-1;
	 }
	 else{
	  int value=q[front];
	  front=front+1;
	  System.out.printf("Removed value %d\n",value);
	 }
   }
   void display(){
   
     if((front==0 && rear==-1)||(front==(rear+1))){
	     System.out.println("Queue is empty");
		 front=0;
		 rear=-1;
	 }
	 else{
	   for(int i=front; i<=rear;i++)
	   { System.out.printf("%d\t",q[i]);
	   }
	 }
   }
}
public class MyQAPP
{
  public static void main(String x[])
  {
     MYQueue qu=new MYQueue();
	 do{
	   Scanner xyz  = new Scanner(System.in);
	   System.out.println("1:INSERT");
	   System.out.println("2:DELETE");
	   System.out.println("3:DISPLAY");
	   System.out.println("4:EXIT");
	   System.out.println("Enter your choice");
	   int choice=xyz.nextInt();
	   switch(choice)
	   {
	      case 1:
		  System.out.println("Enter value in queue");
		  int value=xyz.nextInt();
		  qu.insert(value);
		  break;
		  case 2:
		  qu.delete();
		  break;
		  case 3:
		  qu.display();
		  break;
		  case 4:
		  System.exit(0);
		  break;
		  default:
		  System.out.println("Wrong choice");
	   }
	 }while(true);
  }
}


 

  

































