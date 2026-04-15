package MergeTwoSortedLists;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        int[] values1 = {1,2,4};
        int[] values2 = {1,3,4};

        ListNode dummy1 = new ListNode(0);
        ListNode current1 = dummy1;

        for (int val : values1) {
            current1.next = new ListNode(val);
            current1 = current1.next;
        }
        ListNode head1 = dummy1.next;

        ListNode dummy2 = new ListNode(0);
        ListNode current2 = dummy2;

        for (int val : values2) {
            current2.next = new ListNode(val);
            current2 = current2.next;
        }
        ListNode head2 = dummy2.next;

        System.out.println(mergeTwoLists(head1, head2));
        System.out.println(mergeTwoListsBruteForce(head1, head2));

    }

    //Optimized Solution (Iterative - Two Pointers)
    //Compare nodes from both lists
    //Always pick the smaller node
    //Build result list
    //m = length of list1, n = length of list2
    //Time Complexity: O(m + n) since each node is processed once
    //Space Complexity: O(1) since we are not creating new nodes except for dummy node
    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;
            }
            else {
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }

        //attach remaining nodes
        if (list1 != null) {
            curr.next = list1;
        }
        else {
            curr.next = list2;
        }

        return dummy.next;

    }

    //Brute Force Approach (Extra Space)
    //Extract values from both lists
    //Store in array/list
    //Build
    //Build a new linked list
    //Time Complexity:
        //m = length of list 1
        //n = length of list 2
        //Collect values -> O(m + n)
        //Sort -> O((m + n) log(m + n)
        //Total = O((m + n) log(m + n))
    public static ListNode mergeTwoListsBruteForce(ListNode list1, ListNode list2) {
        List<Integer> values = new ArrayList<>();

        //collect values
        while (list1 != null) {
            values.add(list1.val);
            list1 = list1.next;
        }

        while (list2 != null) {
            values.add(list2.val);
            list2 = list2.next;
        }

        //sort values
        Collections.sort(values);

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        for (int val : values) {
            curr.next = new ListNode(val);
            curr = curr.next;
        }

        return dummy.next;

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
