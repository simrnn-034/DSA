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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
      
        ListNode merge=new ListNode(-1);
        ListNode dummy=merge;
        ListNode temp1=list1;
        ListNode temp2=list2;
        while(temp1!=null && temp2!=null){
            if(temp1.val<=temp2.val){
                dummy.next=new ListNode(temp1.val);
                
                 temp1=temp1.next;
            }
            else{
                dummy.next=new ListNode(temp2.val);
             
                  temp2=temp2.next;
            }
               dummy=dummy.next;
           
          
        }

        while(temp1!=null){
            dummy.next=new ListNode(temp1.val);
            dummy=dummy.next;
            temp1=temp1.next;
        }

        while(temp2!=null){
            dummy.next=new ListNode(temp2.val);
            dummy=dummy.next;
            temp2=temp2.next;
        }
        ListNode newHead=merge.next;
        return newHead;
    }
}