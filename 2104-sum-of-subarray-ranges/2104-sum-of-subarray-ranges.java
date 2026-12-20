class Solution {
    public long subArrayRanges(int[] a) 
    {
        
        long sum=0;
       
        for(int i=0;i<a.length;i++ )
        {
                int lar=a[i];
                int small=a[i];
            for(int j=i;j<a.length;j++)
            {
                
                if(a[j]>lar)
                {
                    lar=a[j];
                }
                if(a[j]<small)
                {
                    small=a[j];
                }
             
             sum=sum+(lar-small);
            }
        }
      return sum;
    }
}