class Solution {
    public List<List<Integer>> subsets(int[] nums) 
    {
          List<List<Integer>> outerarray=new ArrayList<>();
          List<Integer> innerarray=new ArrayList<>();

        fun(nums,0,innerarray,outerarray);
        return outerarray;
    }
    static void fun(int []nums,int i,List<Integer> innerarray,List<List<Integer>> outerarray)
    {
        if(i==nums.length)
        {
            outerarray.add(new ArrayList<>(innerarray));
            return;
        }
       
        fun(nums,i+1,innerarray,outerarray);
         innerarray.add(nums[i]);
        fun(nums,i+1,innerarray,outerarray);
        innerarray.remove(innerarray.size()-1);
    }
}