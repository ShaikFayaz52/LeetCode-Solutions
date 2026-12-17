class Solution {
    public int numOfSubarrays(int[] a, int k, int threshold) 
    {
       int count=0;
       int sum=0;
       double avg=0.0;
       for(int i=0;i<k;i++)
       {
         sum=sum+a[i];
       }
       avg=sum/k;
       if(avg>=threshold)
       {
        count++;
       }
       for(int i=k;i<a.length;i++)
       {
        sum=sum-a[i-k]+a[i];
        avg=sum/k;
        if(avg>=threshold)
        {
           count++;
        }
       }
    return count;
    }
}