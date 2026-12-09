class Solution {
    public int search(int[] a, int target) 
    {
        
        int left=0;
        int right=a.length-1;
        boolean flag=false;
        int mid=-1;
        while(left<=right)
        {
             mid=left+(right-left)/2;
            if(a[mid]==target)
            {
                flag=true;
                break;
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
        if(flag==true)
            return mid;
        else
            return -1;
        
    }
}