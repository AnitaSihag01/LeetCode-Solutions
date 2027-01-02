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
    public ListNode mergeKLists(ListNode[] lists) {
        int n = lists.length;  
         if(lists == null || lists.length == 0) return null;
        ListNode head = lists[0];
        for(int i = 1; i < lists.length; i++){
            head = merge(head, lists[i]);
        }
       return head ;
    }

    public ListNode merge(ListNode head1 , ListNode head2){
        ListNode dummy = new ListNode(-1) ;
        ListNode temp1 = head1 ;
        ListNode temp2 = head2 ;
        ListNode head = dummy ;
         while( temp1 != null && temp2 != null) {
             
             if( temp1.val < temp2.val){
                dummy.next = temp1 ;
                temp1 = temp1.next ;
             }
             else{
                dummy.next = temp2 ;
                temp2 = temp2.next ;
             }

             dummy = dummy.next ;
         }

         dummy.next = ( temp1 != null ) ? temp1 : temp2 ;
         return head.next ;
    }
}