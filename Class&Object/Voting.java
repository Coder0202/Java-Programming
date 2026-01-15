//7. Implement Voting Eligibility
//Create a class Voter with a method isEligible that checks if a person (age provided) is eligible to vote.
//Explanation: Introduces basic logical validation.

import java.util.*;
class Voter
{
void isEligible(int a)
{
if(a>=18)
{
System.out.print("Eligible for Voting");
}
else if(a>=15)
{
System.out.print("Not Eligible Teengere");
}
else
{
System.out.print("Not Eligible Kids");
}
}

}
class Voting
{ public static void main(String x[])
  { Scanner sc=new Scanner(System.in);
    Voter v1=new Voter();
    System.out.print("Enter Value of A:");
    int a=sc.nextInt();
    v1.isEligible(a);
  
  }

}