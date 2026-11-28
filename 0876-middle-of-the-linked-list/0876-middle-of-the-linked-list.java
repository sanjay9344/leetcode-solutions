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
    public ListNode middleNode(ListNode head) {
        ListNode curr = head;
        int count =1;
        while(curr.next != null){
            curr = curr.next;
            count ++;
        }
        int sum = count/2 + 1;
        count = 1;
        ListNode temp = head;
         curr = head;
         while(curr!= null){
         if(sum == count ) temp = curr;
            curr = curr.next;
           count ++;
        }
        return temp;
    }
}