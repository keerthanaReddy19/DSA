package dsa.binarysearch;

public class MatrixSearch {
    
public boolean searchMatrix(int[][] matrix, int target)
{
   int row_length = matrix.length;
   int col_length = matrix[0].length;

   int low = 0;
   int high = (row_length*col_length)-1;

   int mid;

   while(low<=high)
   {
    mid = low + (high-low)/2;

    int row_index = mid/col_length;
    int col_index = mid%col_length;

    if(matrix[row_index][col_index]==target)
    {
        return true;
    }
    else if(target<matrix[row_index][col_index])
    {
        high = mid-1;
    }
    else
    {
    low = mid+1;
   }
   }

   return false;
 
}



