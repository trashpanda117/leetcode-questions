package MaximumDepthOfBinaryTree;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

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

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(9);
        root.right = new TreeNode(20);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println(maxDepthIterativeDFS(root));
        System.out.println(maxDepthRecursiveDFS(root));
        System.out.println(maxDepthBFS(root));
    }

    //Iterative Solution
    public static int maxDepthIterativeDFS(TreeNode root) {

        if (root == null) {
            return 0;
        }

        Stack<TreeNode> stack = new Stack<>();
        Stack<Integer> depths = new Stack<>();

        stack.push(root);
        depths.push(1);

        int maxDepth = 0;

        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            int depth = depths.pop();

            maxDepth = Math.max(maxDepth, depth);

            if (node.left != null) {
                stack.push(node.left);
                depths.push(depth + 1);
            }

            if (node.right != null) {
                stack.push(node.right);
                depths.push(depth + 1);
            }

        }

        return maxDepth;

    }

    //Optimized Solution
    //DFS/Recursion
    //Key Idea: Depth = 1 + max(depth(left), depth(right))
    //Time Complexity: O(n) as each node is visited once
    //        3
    //       / \
    //      9  20
    //         / \
    //        15  7
//    maxDepth(3) = 1 + max(depth(9), depth(20))
//    depth(9) = 1
//    depth(20) = 1 + max(1,1) = 2
//     → 1 + max(1,2) = 3
    //Time Complexity: O(n)
    //Space Complexity: Best case (balanced) = O(log n), Worst Case (skewed tree) -> O(n)
    //Space Complexity: O(h) since it depends on the height of the tree
    public static int maxDepthRecursiveDFS(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftDepth = maxDepthRecursiveDFS(root.left);
        int rightDepth = maxDepthRecursiveDFS(root.right);
        return 1 + Math.max(leftDepth, rightDepth);
    }

    //Brute Force Approach (Level Order/BFS)
    //Traverse level by level
    //Count how many levels exist
//                     3
//                    / \
//                    9  20
    //                    / \
    //                    15  7
//
//    Output: 3
    //Time Complexity: O(n) as we visit each node once
    //Space Complexity: O(n) since in the worst case, the queue holds O(n) nodes
    public static int maxDepthBFS(TreeNode root) {

        if (root == null) {
            return 0;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int depth = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            //process one level
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();

                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            depth++;
        }
        return depth;
    }


}
