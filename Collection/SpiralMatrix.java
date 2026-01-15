/*
6. Spiral Matrix
Description:
Return all elements of a matrix in spiral order using ArrayList.
Example:
Input: [[1,2,3],[4,5,6],[7,8,9]]
Output: [1,2,3,6,9,8,7,4,5]

*/

import java.util.*;
class SpiralMatrix
{   public static void main(String x[])
    {
	int nums[][]={
	             {1,2,3},
	             {4,3,2},
				 {6,1,4}
				 };
	System.out.print(Spiral(nums));
	}
	public static List Spiral(int matrix[][])
      {
		    List result = new ArrayList<>();
	   int top=0;
	   int bottom = matrix.length - 1;
       int left = 0;
       int right = matrix[0].length - 1;
	   
	   while(top<=bottom&&left<=right)
	   {
	    for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;

            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }

        return result;
    }	
}