class Solution {
    public int[] searchRange(int[] a, int target) 
    {
        int r[]={-1,-1};
        //first occurance
        int left=0;
        int right=a.length-1;
        while(left<=right)
        {
            int mid=left+(right-left)/2;
            if(a[mid]==target)
            {
                r[0]=mid;
                right=mid-1;

            }
            else if(a[mid]>target)
            {
                right=mid-1;
            }
            else if(a[mid]<target)
            {
                left=mid+1;
            }
        }

        //last occurance
         left=0;
         right=a.length-1;
        while(left<=right)
        {
            int mid=left+(right-left)/2;
            if(a[mid]==target)
            {
                r[1]=mid;
                left=mid+1;

            }
            else if(a[mid]>target)
            {
                right=mid-1;
            }
            else if(a[mid]<target)
            {
                left=mid+1;
            }
        }
        return r;
    }
}