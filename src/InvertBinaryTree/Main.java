package InvertBinaryTree;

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

        TreeNode root = new TreeNode(4);

        root.left = new TreeNode(2);
        root.right = new TreeNode(7);

        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(9);

        System.out.println(invertTreeBruteForce(root));
        System.out.println(invertTreeBFS(root));
    }

    //Input:
    //        4
    //       / \
    //      2   7
    //     / \ / \
    //    1  3 6  9
    //
    //Output:
    //        4
    //       / \
    //      7   2
    //     / \ / \
    //    9  6 3  1

    //Brute Force Approach (Create New Tree)
    //Create a new tree, recursively build it by swapping left/right
    //Time Complexity: O(n) as we visit each node once
    //Space Complexity:
        //Recursion stack -> depends on tree height (h), balanced tree -> O(log n), skewed tree -> O(n)
        //New tree creation -> you create a new node for each original node
        //O(n) space for the new tree
    public static TreeNode invertTreeBruteForce(TreeNode root) {
        if (root == null) {
            return null;
        }

        TreeNode newRoot = new TreeNode(root.val);

        newRoot.left = invertTreeBruteForce(root.right);
        newRoot.right = invertTreeBruteForce(root.left);

        return newRoot;
    }

    //Iterative BFS Solution
    //Use queue, swap nodes level by level
    //Time Complexity:
        //You visit each node once, at each node you swap left and right -> O(1) and enqueue children -> O(1) each
        //since the tree has n nodes
        //Time Complexity = O(n)
    //Space Complexity: O(n) in the worst case (for a wide tree)
    public static TreeNode invertTreeBFS(TreeNode root) {

        if (root == null) {
            return null;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            //swap
            TreeNode temp = node.left;
            node.left = node.right;
            node.right = temp;

            if (node.left != null) {
                queue.offer(node.left);
            }
            if (node.right != null) {
                queue.offer(node.right);
            }

        }
        return root;

    }


}
