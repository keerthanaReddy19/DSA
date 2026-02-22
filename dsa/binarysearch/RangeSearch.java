package dsa.binarysearch;

public class RangeSearch {
    public int[] searchRange(int[] nums, int target) {

        if(nums.length==0)
        {
            return new int[]{-1,-1};
        }
           int  first_index = searchFirst(nums, 0, nums.length-1, target);
           if(first_index == -1)
           {
            return new int[] {-1,-1};
           }
           int second_index = searchLast(nums, first_index, nums.length-1, target);

           return new int[] {first_index,second_index};
    }


      public int searchFirst(int[] nums, int start, int end, int target)
      {
            int low = start;
            int high = end;
            int mid;

            while(low<=high)
            {
                mid = low + (high-low)/2;
                 
                if(target == nums[mid])
                {
                    if(mid == 0 || nums[mid-1]!=target)
                    {
                    return mid;
                    }
                    else
                    {
                    high = mid-1;
                }
                }

                else if(target<nums[mid])
                {
                    high = mid-1;
                }
                else
                {
                    low = mid+1;
                }

            }

            return -1;

      }


      public int searchLast(int[] nums, int start, int end, int target)
      {
            int low = start;
            int high = end;
            int mid;

            while(low<=high)
            {
                mid = low + (high-low)/2;
                 
                if(target == nums[mid])
                {
                    if(mid == nums.length-1 || nums[mid+1]!=target)
                    {
                    return mid;
                    }
                    else
                    {
                    low = mid+1;
                }
                }

                else if(target<nums[mid])
                {
                    high = mid-1;
                }
                else
                {
                    low = mid+1;
                }

            }

            return -1;

      }
}
