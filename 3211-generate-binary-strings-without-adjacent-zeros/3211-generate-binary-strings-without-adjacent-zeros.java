class Solution {
    public List<String> validStrings(int n)
     {
        List<String> r=new ArrayList<>();
       fun(n,"",r);
        return r;

    }
    static void fun(int n, String s,List<String> r)
    {
        if(s.length()==n)
        {

            r.add(s);
            return ;
        }
       if(s.isEmpty() || s.charAt(s.length()-1)=='1' )
       {
        fun(n,s+"0",r);
       }
        fun(n,s+"1",r);

    }
}