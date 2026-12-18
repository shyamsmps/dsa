package algo.trees_and_graphs;

/*
Given the root of a binary tree and an integer target, write a function to determine
if the tree has a root-to-leaf path where all the values along that path sum to the target.
 */
public class DFS_path_sum {

    public static void main(String[] args) {
        Integer[][] inputs = {
                {1,2,3},
                {4,2,7,1,3,6,9},
                {4,2,7,1,3,6,9},
                {1,2,2,3,4,4,3},
                {1,2},
                {5,10,1,null,null,2,3}
        };
        Integer[] targets = {3, 17, 13, 6, 1, 8};
        Boolean[] outputs = {true, true, false, true, false, true};
        for (int i = 0; i < inputs.length; i++) {
            TreeNode root = TreeNode.createTree(inputs[i]);
            boolean output = pathSum(root, targets[i]);
            System.out.println("pass: " + (output == outputs[i]) + ", input: " + TreeNode.getString(root) + " output: " + output);
        }
    }

    public static boolean pathSum(TreeNode root, int target) {

        // to handle the case if one of the child is null
        if (root == null) {
            return false;
        }

        // leaf node
        if (root.left == null && root.right == null) {
            return root.val == target;
        }

        boolean left = pathSum(root.left, target - root.val);
        boolean right = pathSum(root.right, target - root.val);

        return left || right;
    }

}
