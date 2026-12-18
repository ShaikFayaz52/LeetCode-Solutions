class Solution {
    public int dominantIndex(int[] a) 
    {
        int lar=a[0];
        int flag=0;
        int id=0;
        for(int i=1;i<a.length;i++)
        {
            if(a[i]>lar)
            {   
                lar=a[i];
                id=i;
            }
        }
            for(int i=0;i<a.length;i++)
            { 
             if(i!=id && lar <2*a[i])
             {
                   return -1;
             }
             
        }
        return id;
    }
}