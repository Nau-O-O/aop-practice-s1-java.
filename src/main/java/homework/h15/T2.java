package homework.h15;

import java.util.ArrayDeque;
import java.util.Deque;

// https://leetcode.com/problems/range-sum-of-bst/
public class T2 {
  public static class TreeNode {
    public int val;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(int val) {
      this.val = val;
    }

    public TreeNode(int val, TreeNode left, TreeNode right) {
      this.val = val;
      this.left = left;
      this.right = right;
    }
  }

  public int rangeSumBST(TreeNode root, int low, int high) {
    Deque<TreeNode> pending = new ArrayDeque<>();
    pending.push(root);
    int sum = 0;
    while (!pending.isEmpty()) {
      TreeNode node = pending.pop();
      if (node.val >= low && node.val <= high) {
        sum += node.val;
      }
      if (node.left != null && node.val > low) {
        pending.push(node.left);
      }
      if (node.right != null && node.val < high) {
        pending.push(node.right);
      }
    }
    return sum;
  }
}
