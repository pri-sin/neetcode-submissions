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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists==null || lists.length==0) return null;
        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));

        for(ListNode list:lists){
            if(list!=null){
                pq.offer(list);
            }
        }

        ListNode res=new ListNode(0);
        ListNode current=res;

        while(!pq.isEmpty()){
            ListNode node=pq.poll();
            current.next=node;
            current=current.next;

            if(node.next!=null){
                pq.offer(node.next);
            }
        }

        return res.next;

    }
}*/

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> minheap=new PriorityQueue<>((a,b)->a.val-b.val);
        if(lists.length==0) return null;

        for(int i=0;i<lists.length;i++){
            if(lists[i]!=null) minheap.offer(lists[i]);
        }

        ListNode dummy=new ListNode(0);
        ListNode head=dummy;

        while(!minheap.isEmpty()){
            ListNode curr=minheap.poll();
            dummy.next=curr;
            curr=curr.next;
            dummy=dummy.next;
            if(curr!=null) minheap.add(curr);
        }

        return head.next;
    }
}
