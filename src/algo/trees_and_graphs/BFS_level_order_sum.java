package algo.trees_and_graphs;

import java.util.*;

public class BFS_level_order_sum {

    public static void main(String[] args) {
        Integer[][] inputs = {
                {1, 2, 5, 3, null, null, null, null, 4}
        };
        Integer[][] outputs = {
                {1, 7, 3, 4}
        };
        for (int i = 0; i < inputs.length; i++) {
            TreeNode root = TreeNode.createTree(inputs[i]);
            Integer[] output = levelSum(root).toArray(new Integer[0]);
            System.out.println("pass: " + (Arrays.equals(output, outputs[i])) +
                    ", input: " + TreeNode.getString(root) +
                    " expected output: " + Arrays.toString(outputs[i]) +
                    " actual output: " + Arrays.toString(output));
        }
    }

    public static List<Integer> levelSum(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }
        List<Integer> nodes = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            // start of a new level here
            int levelSize = queue.size();
            int sum = 0;
            // process all nodes in the current level
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                sum += node.val;
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }
            // we are at the end of the level,
            // add the sum of the nodes to the output list
            nodes.add(sum);
        }
        return nodes;
    }

}
