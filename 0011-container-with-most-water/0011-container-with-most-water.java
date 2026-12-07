class Solution {
    public int maxArea(int[] a)
    {
        int left=0;
        int right=a.length-1;
        int area=0;
        while(left<right)
        {
            
            
            area=Math.max(area,Math.min(a[left],a[right])*Math.abs(left-right));
            if(a[left]>=a[right])
            {
                right--;
            }
            else
            {
                left++;
            }
        }
        return area;
    }
}