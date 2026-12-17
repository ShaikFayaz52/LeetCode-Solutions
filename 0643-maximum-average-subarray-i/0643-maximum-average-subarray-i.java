class Solution {
    public double findMaxAverage(int[] a, int k) 
    {
        int sum=0;
        
        int max=0;
        for(int i=0;i<k;i++)
        {
            sum=sum+a[i];
        }
        max=sum;
        for(int i=k;i<a.length;i++)
        {
            sum=sum-a[i-k]+a[i];
            if(max<sum)
            {
                max=sum;
            }
        }
        return (double)max/k;
    }
}