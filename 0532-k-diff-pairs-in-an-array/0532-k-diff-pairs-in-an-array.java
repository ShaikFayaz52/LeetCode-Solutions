class Solution {
    public int findPairs(int[] nums, int k) 
    { 
        Arrays.sort(nums);
        int left=0;
        int right=1;
        
        int n=nums.length;
        HashSet<Integer>  set=new HashSet<>();
        while(right<n)
        {      if(left==right)
                {
                    right++;
                    continue;
                }       

                int diff=(nums[right]-nums[left]);
                if(diff==k)
                {
                    set.add(nums[left]+nums[right]);
                    right++;
                }
                else if(diff>k)
                {
                    left++;
                }
                else if(diff<k)
                {
                    right++;
                }
        }
        return set.size();
    }
}