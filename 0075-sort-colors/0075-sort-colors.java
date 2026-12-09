class Solution {
    public void sortColors(int[] a) 
    {
         int left=0;
        int right=a.length-1;
        int mid=0;
        while(mid<=right)
        {
            if(a[mid]==0)
            {
                int temp=a[mid];
                a[mid]=a[left];
                a[left]=temp;
                mid++;
                left++;
            }
            else if(a[mid]==1)
            {
                mid++;
            }
            else if(a[mid]==2)
            {
                int temp=a[mid];
                a[mid]=a[right];
                a[right]=temp;
                right--;
            }
        }
        System.out.println(Arrays.toString(a));
    }
}