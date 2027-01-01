class Solution {
    public boolean isPalindrome(String s)
     {
        String e=s.toLowerCase();
        int left=0;
        int right=e.length()-1;
        while(left<right)
        {
            while(left<right && !Character.isLetterOrDigit(e.charAt(left)))
            {
                left++;
            }
            while(left<right && !Character.isLetterOrDigit(e.charAt(right)))
            {
                right--;
            }
            if(e.charAt(left)==e.charAt(right))
            {
                left++;
                right--;
            }
            else
            {
                return false;
            }
            
        }
        return true;
    }
}