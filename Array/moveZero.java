//1. Problem:
//Move all 0’s to the end of the array without changing the order of non-zero elements.
//Input: arr = [0, 1, 0, 3, 12]
//Output: arr = [1, 3, 12, 0, 0]

class moveZero
{
public static void main(String x[])
{
int arr[]={0,1,0,3,12};
int temp[]=new int[arr.length];
int j=0;
for(int i=0;i<arr.length;i++)
{
if(arr[i]>0)
{
   temp[j++]=arr[i];
}
}
while (j<arr.length) {
   temp[j++]=0;
   
}

for(int i=0;i<arr.length;i++)
{
System.out.print(temp[i]+" ");
}
}
}
