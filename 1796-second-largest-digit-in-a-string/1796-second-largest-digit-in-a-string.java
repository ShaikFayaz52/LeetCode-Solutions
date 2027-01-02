class Solution {
    public int secondHighest(String s) 
    {
        int max=-1;
        int smax=-1;
        for(char ch:s.toCharArray())
    {
        if(!Character.isDigit(ch))
        {
            continue;
        }
        int d=ch-'0';
        if(d>max)
        {
            smax=max;
            max=d;
        }
        else if(d>smax && d!=max)
        {
            smax=d;
        }
    
    }
        return smax;
    }
}