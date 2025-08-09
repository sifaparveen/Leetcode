/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */git
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        int length = 1;
        ListNode tail = head;

        // Doing edge cases
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        // To traverse to the tail and find no of nodes
        while(tail.next != null){
            tail = tail.next;
            length++;
        }

        //edge case if k is multiple of nodes, which give same head after rotating
        if (k%length == 0) return head;


        tail.next = head;    //making the list circular
        k = k % length;      // reducking the no of k, as take a example of 13 k with 5 nodes, we 3 = 13 % 5
        int j= length - k;   // to reach new tail maths

        //reaching at new tail
        for(int i = 1 ; i<=j; i++){
            tail = tail.next;
        }


        head = tail.next;    //assigning new head which is the next one from new tail
        tail.next = null;    // breaking the circular list after the new tail

        return head;
    }
}