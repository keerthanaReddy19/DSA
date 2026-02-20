package dsa.binarysearch;
/*
 * binary search approach
 * Check if the left or right half is sorted and narrow search.
 * O(logn), O(1)
 */
public class RotatedSortedArray
{
public int search(int[] nums, int target) 
{
 if(nums.length == 0)
 {
    return -1;
 }
 int low = 0;
 int high = nums.length-1;
 int mid;

 while(low<=high)
 {
     mid = low+(high-low)/2;
 
     if(nums[mid] == target)
     {
        return mid;
     }


     //left is sorted
     if(nums[low]<=nums[mid])
     {
        //check if target in left boundary
        if(nums[mid]>target && nums[low]<=target)
        {
        high = mid-1;
        }
        else
        {
          low = mid+1;
        }
     }

     //if left is unsorted
     else
     {
         //check if target could lie in right
       if(nums[mid]<target && nums[high]>=target)
       {
        low = mid+1;
       }
       else
       {
        high =mid-1;
       }
     }

}

 return -1;
}
}

