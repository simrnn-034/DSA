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
    public ListNode partition(ListNode head, int x) {
         ListNode smallHead=new ListNode(-1);
        ListNode largeHead=new ListNode(-1);

        ListNode small=smallHead;
        ListNode large=largeHead;

        ListNode temp=head;
        while(temp!=null){
            if(temp.val<x){
                small.next=temp;
                small=small.next;
            }
            else if(temp.val>=x){
                large.next=temp;
                large=large.next;
            }
            temp=temp.next;
        }

        large.next=null;
        small.next=largeHead.next;
        ListNode newHead=smallHead.next;
        return newHead;
       
    }
}