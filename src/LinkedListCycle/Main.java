package LinkedListCycle;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        //Create Nodes
        ListNode n1 = new ListNode(3);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(0);
        ListNode n4 = new ListNode(-4);

        // Link nodes
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;

        // Create cycle (pos = 1 → node with value 2)
        n4.next = n2;

        System.out.println(hasCycle(n1));

    }

    //Brute Force Approach (HashSet)
    //Traverse the list, store each visited node in a set, if you see a node again -> cycle exists
    //Time Complexity: O(n) since we traverse list once
    //Space Complexity: O(n) since you store each visited node in a hashset and in the worst case, you store all n nodes
    public static boolean hasCycle(ListNode head) {

        Set<ListNode> visited = new HashSet<>();

        ListNode curr = head;

        while (curr != null) {
            if (visited.contains(curr)) {
                return true;
            }

            visited.add(curr);
            curr = curr.next;

        }
        return false;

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
