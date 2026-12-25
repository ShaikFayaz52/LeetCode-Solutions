/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
 import java.util.*;
class Solution {
    public int getDecimalValue(ListNode head) 
    {   
        ListNode temp=head;
        int count=1;
        while(temp.next!=null)
        {
            temp=temp.next;
            count++;
        }
        int a[]=new int[count];
        temp=head;
        for(int i=0;i<count;i++)
        {
            a[i]=temp.val;
            temp=temp.next;
        }
         int sum=0;
         int p=0;
        for(int i=a.length-1;i>=0;i--)
        {
            
            sum=sum+a[i] * (int) Math.pow(2,p);
           p++;
        }
        return sum;
    }
}