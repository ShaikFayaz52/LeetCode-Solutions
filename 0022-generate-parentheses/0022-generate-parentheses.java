class Solution 
{
    public List<String> generateParenthesis(int n) 
    {
        ArrayList<String> r=new ArrayList<>();
        fun(n,0,0,"",r);
        return r;
    }
    static void fun(int n,int open,int close,String s,ArrayList<String> r)
    {
        if(s.length()==n*2)
        {
            r.add(s);
            
            return;
        }
        if(open<n)
          fun(n,open+1,close,s+"(",r);
        
        if(close<open)
          fun(n,open,close+1,s+")",r);
        
        

    }
}