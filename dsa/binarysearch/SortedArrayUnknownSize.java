 package dsa.binarysearch;
/* LC 702
 * Binary search approach
 * Double the high index until the target is within range.
 * TC O(logT) T: index of target value, SC: O(1)
 */
interface ArrayReader {
    // Returns the element at index.
    // If index is out of bounds, it returns a large value (e.g., 2^31 - 1).
    public int get(int index);
}
public class SortedArrayUnknownSize
{
public int search(ArrayReader reader, int target) {
        //ArrayReader.get(i)

        int low = 0;
        int high = 1;
        int mid;

        while(reader.get(high) < target)
        {
           low = high;
           high = high * 2;
        }


       //target in boundary
        while(low<=high)
        {
            mid = low+(high-low)/2;
            if(reader.get(mid)==target)
            {
                return mid;
            }
            if(target<reader.get(mid))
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