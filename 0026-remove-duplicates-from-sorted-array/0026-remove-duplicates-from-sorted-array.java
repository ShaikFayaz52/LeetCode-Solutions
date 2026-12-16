class Solution {
    public int removeDuplicates(int[] nums) 
    {  int slow=0;
       int fast=1;
        int n=nums.length;
        
        while(fast<n)
        {
            if(nums[slow]==nums[fast])
            {
                fast++;
            }
            else if(nums[slow]!=nums[fast])
            {
                slow++;
                nums[slow]=nums[fast];
                fast++;
            }
        }
        return slow+1;      
    }
}


// class Solution {
//     public int removeDuplicates(int[] arr)
//     {
//         ArrayList<Integer> a=new ArrayList<>();
        
//         a.add(arr[0]);
//         for(int i=1;i<arr.length;i++)
//         {
//             if(arr[i]!=arr[i-1])
//             a.add(arr[i]);
//         }
//          for(int i=0;i<a.size();i++)
//          {
//              arr[i]=a.get(i);
//         }
//         return a.get();
        
//     }
// }
