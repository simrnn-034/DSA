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
class Solution {
    public boolean isPalindrome(ListNode head) {

        if(head==null || head.next==null){
            return true;
        }
        boolean isPali=true;
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        // ListNode second=slow.next;        
        // slow.next=null;
        ListNode secondhead=reverse(slow);
        while(head!=null && secondhead!=null){
            if(head.val!=secondhead.val){
                isPali=false;
                break;
            }
            head=head.next;
            secondhead=secondhead.next;
        }
return isPali;
    }

    public ListNode  reverse(ListNode head){
        ListNode curr=head;
        ListNode prev=null;
        ListNode next=null;

        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }
}