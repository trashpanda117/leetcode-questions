package ReverseLinkedList;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        int[] values = {1,2,3,4,5};
        ListNode dummy = new ListNode(0);   //Dummy node to simplify head tracking
        ListNode current = dummy;

        for (int val : values) {
            current.next = new ListNode(val);
            current = current.next;
        }
        ListNode head = dummy.next; //The actual list starts after the dummy
        System.out.println(reverseLinkedList(head));

    }

    //Optimal Solution (Iterative - In Place)
    //Reverse the pointers, not the values
    //Use 3 pointers: prev -> previous node, curr -> current node, next -> store next node
    //Time Complexity: O(n) due to single pass through list
    //Space Complexity: O(1) since no extra data structures or recursion are used
    public static ListNode reverseLinkedList(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next; //save next
            curr.next = prev;           //reverse pointer
            prev = curr;                //move prev
            curr = next;                //move curr
        }

        return prev;

    }

    //Brute Force (Using Extra Space)
    //Traverse the list, store values in a list/array
    //Rebuild the linked list in reverse order
    //Time Complexity: Traverse List -> O(n), Reverse Write -> O(n), Total = O(n)
    public static ListNode reverseLinkedListBruteForce(ListNode head) {

        List<Integer> values = new ArrayList<>();

        ListNode curr = head;
        while (curr != null) {
            values.add(curr.val);
            curr = curr.next;
        }

        curr = head;
        for (int i = values.size() - 1; i >= 0; i--) {
            curr.val = values.get(i);
            curr = curr.next;
        }

        return head;

    }

    public static class ListNode {

        int val;
        ListNode next;

        ListNode() {}

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }

    }

}
