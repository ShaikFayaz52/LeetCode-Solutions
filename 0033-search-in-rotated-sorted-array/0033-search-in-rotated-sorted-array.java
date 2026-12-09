class Solution {
    public int search(int[] a, int target)
     {
        int left=0;
        int right=a.length-1;
        while(left<=right)
        {
            int mid=left+(right-left)/2;
            if(a[mid]==target)
            {
                return mid;
            }
            else if(a[left]<=a[mid])
            {
                if(target>=a[left] && target<=a[mid])
                {
                    right=mid-1;
                }
                else
                {
                    left=mid+1;
                }
            }
            else if(a[right]>=a[mid])
            {
                if(target<=a[right] && target>=a[mid])
                {
                    left=mid+1;
                }
                else
                {
                    right=mid-1;
                }
            }
        
        }
        return -1;
    }
}