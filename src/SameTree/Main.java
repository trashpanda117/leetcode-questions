package SameTree;

import java.util.LinkedList;
import java.util.Queue;

public class Main {

    public static class TreeNode {

        int val;

        TreeNode left;
        TreeNode right;

        TreeNode() {}

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }

    }

    public static void main(String[] args) {

        //Build tree p
        TreeNode p = new TreeNode(1);
        p.left = new TreeNode(2);
        p.right = new TreeNode(3);

        //Build tree q
        TreeNode q = new TreeNode(1);
        q.left = new TreeNode(2);
        q.right = new TreeNode(3);

        System.out.println(isSameTreeBFS(p, q));
        System.out.println(isSameTreeDFSRecursion(p, q));

    }

    //Iterative BFS Solution (Alternative)
    //Time Complexity: O(n)
    public static boolean isSameTreeBFS(TreeNode p, TreeNode q) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(p);
        queue.offer(q);

        while (!queue.isEmpty()) {
            TreeNode n1 = queue.poll();
            TreeNode n2 = queue.poll();

            if (n1 == null && n2 == null) {
                continue;
            }
            if (n1 == null || n2 == null) {
                return false;
            }
            if (n1.val != n2.val) {
                return false;
            }

            queue.offer(n1.left);
            queue.offer(n2.left);
            queue.offer(n1.right);
            queue.offer(n2.right);

        }
        return true;

    }

    //Optimized Solution (DFS Recursion)
    //Compare nodes directly while traversing
    //Uses recursion to compare corresponding nodes directly. If both nodes are null, they're equal, if one is null
    //or values differ, they are not. Otherwise, we recursively compare left and right subtrees
    //Time Complexity: O(n) as we visit each node once
    //Space Complexity: O(n) since skewed tree would be worst case and it is O(n)
    public static boolean isSameTreeDFSRecursion(TreeNode p, TreeNode q) {

        //both null -> same
        if (p == null && q == null) {
            return true;
        }

        //one null -> not same
        if (p == null || q == null) {
            return false;
        }

        //values differ -> not same
        if (p.val != q.val) {
            return false;
        }

        //check left and right
        return isSameTreeDFSRecursion(p.left, q.left) &&
                isSameTreeDFSRecursion(p.right, q.right);

    }

}
