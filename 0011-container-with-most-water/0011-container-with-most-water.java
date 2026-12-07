class Solution {
    public int maxArea(int[] a)
    {
        int left=0;
        int right=a.length-1;
        int area=0;
        while(left<right)
        {
            int h=Math.min(a[left],a[right]);
            int w=right-left;
            area=Math.max(area,h*w);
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