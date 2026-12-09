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
            else if(a[mid]>target)
            {
                right=mid-1;
            }
            else if(a[mid]<target)
            {
                left=mid+1;
            }
            
        }
        return -1;  
    }
}