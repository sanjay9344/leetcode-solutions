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
// class Solution {
//     public boolean isPalindrome(ListNode head) {
//         ArrayList <Integer> arr = new ArrayList<>();
//         ListNode curr = head;
//         int count =0;
//         while(curr != null){
//             arr.add(curr.val);
//             curr = curr.next;
//             count ++;
//         }
//         int i = 0 , j = count - 1;
//         while(i <= j){
//             if(arr.get(i) == arr.get(j)) {
//                 i++;
//                 j--;
//             }
//             else  return false;
//         }
//         return true;
//     }
// }
class Solution {
    public boolean isPalindrome(ListNode head) {
       ListNode slow  = head;
        ListNode fast  = head;
        while(fast!= null && fast.next !=null){
            fast = fast.next.next;
            slow = slow.next;
        }
      ListNode next  = null;
        ListNode prev  = null;
         ListNode temp  = slow;   
        while(temp!=null){
          next = temp.next;
          temp.next = prev;
         prev = temp;
         temp = next;
        }
        slow = prev;
     while(slow!= null){
        if(head.val != slow.val) return false;
        head= head.next;
        slow = slow.next;
     }
     return true;
    }
}