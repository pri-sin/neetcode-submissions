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

/*class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast=head;
        while(fast!=null && n!=0){
            fast=fast.next;
            n=n-1;
        }

        ListNode prev=null, slow=head;
        while(fast!=null){
            prev=slow;
            slow=slow.next;
            fast=fast.next;
        }

        if(slow==head){
            head=head.next;
        }else{
            prev.next=slow.next;
        }
        
        return head;
    }
}*/

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast=head;
        ListNode slow=head;
        int i=0;
        ListNode prev=null;

        while(i!=n){
            fast=fast.next;
            i++;
        }

        while(fast!=null){
            fast=fast.next;
            prev=slow;
            slow=slow.next;
        }

        if(slow==head){
            return head.next;
        }

        prev.next=slow.next;
        return head;
    }
}
