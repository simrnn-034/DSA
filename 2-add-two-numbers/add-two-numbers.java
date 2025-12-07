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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode newhead1=l1;
        ListNode newhead2=l2;
        int carry=0;
        ListNode dummy=new ListNode(0);
        ListNode temp=dummy;
        while(newhead1!=null || newhead2!=null ||carry !=0){
            int sum=carry;

            if(newhead1!=null){
                sum+=newhead1.val;
                newhead1=newhead1.next;
            }

            if(newhead2!=null){
                sum+=newhead2.val;
                newhead2=newhead2.next;
            }
            carry=sum/10;
            ListNode newNode=new ListNode(sum%10);
            temp.next=newNode;
            temp=temp.next;
        }
        return dummy.next;
    }

    
}