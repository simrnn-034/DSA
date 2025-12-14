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
    public ListNode rotateRight(ListNode head, int k) {
     int n=1;
     if(head==null || head.next==null || k==0){
        return head;
     }
     ListNode temp=head;
     while(temp.next!=null){
        temp=temp.next;
        n++;
     }
        k=k%n;
        if(k==0){
            return head;
        }
     temp.next=head;
        ListNode swap=head;
    for(int i=1;i<n-k;i++){
        swap=swap.next;
    }

    ListNode curr=swap.next;
    swap.next=null;
    return curr;
    }
}