class Solution {
public:
    ListNode* removeNthFromEnd(ListNode* head, int n) {
        int size=0;
        ListNode* temp=head;
        while(temp!=NULL){
            size++;
            temp=temp->next;
        }
         if (n == size) {
            ListNode* newHead = head->next;
            delete head;  // free memory
            return newHead;
        }

        ListNode* prev=head;
        for(int i=1;i<(size-n);i++){
            prev=prev->next;
        }
        ListNode* del=prev->next;
        prev->next=prev->next->next;
        delete del;
        return head;
        
    }
};