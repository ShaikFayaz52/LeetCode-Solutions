class Solution {
    public int removeElement(int[] a, int val)
    {
        
        int r=0;
        for(int i=0;i<a.length;i++)
        {
                if(a[i]!=val)
                {
                    a[r]=a[i];
                    r++;
                }
        }
        return r;
    }
}