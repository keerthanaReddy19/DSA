package dsa.binarysearch;
/*
 In RSA, left half elements are always greater than right half elements
 if mid > high: 
 mid is in left half; move to right (smaller elements);
 else: 
 mid is in right half, which is in ascending order; smallest element could be low to mid i.e in left half

 TC: O(logn)
 SC: O(1)
 */
public class MinInRSA {
    public int findMin(int[] nums) {

        if(nums.length==0)
        {
            return -1;
        }

        int low = 0;
        int high = nums.length-1;
        
        int mid;

    
        while(low<high)
        {
            mid = low+(high-low)/2;
        
          if(nums[mid]>nums[high])
          {
            low = mid+1;
          }
          else
          {
            
            high = mid;
          }

        }
      return nums[low];
        
}
}
