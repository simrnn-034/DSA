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
    public ListNode oddEvenList(ListNode head) {
     ListNode odd= new ListNode(-1);
     ListNode even=new ListNode(-1);
     ListNode dummyeven=even;
     ListNode dummyodd=odd;

    ListNode temp=head;
    int count=1;
    while(temp!=null){
        if((count)%2==0){
            dummyeven.next=new ListNode(temp.val);
            dummyeven=dummyeven.next;

        }
        else{
            dummyodd.next=new ListNode(temp.val);
            dummyodd=dummyodd.next;
        }
        temp=temp.next;
        count++;
    }
    ListNode newHead=odd.next;
    dummyodd.next=even.next;
    dummyeven.next=null;
    return newHead;

    }
}