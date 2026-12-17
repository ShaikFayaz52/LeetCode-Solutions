class Solution {
    public int[] maxSlidingWindow(int[] a, int k)
     {
        int n=a.length;
        int r[]=new int[n-k+1];
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<n;i++)
        {
                while(!dq.isEmpty() && dq.peekFirst()<=i-k)
                {
                    dq.pollFirst();
                }
                while(!dq.isEmpty() && a[dq.peekLast()]<=a[i])
                {
                    dq.pollLast();
                }
                dq.addLast(i);
                if(i>=k-1)
                {
                    r[i-k+1]=a[dq.peekFirst()];
                }
        }
            return r;
      }
}