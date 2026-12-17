package homework.h15;

// base
// https://leetcode.com/problems/range-sum-of-bst/description/

public class T2 {

  static class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  public int rangeSumBST(TreeNode root, int low, int high) {

    if (root == null) {
      return 0;
    }

    if (root.val < low) {
      return rangeSumBST(root.right, low, high);
    }

    if (root.val > high) {
      return rangeSumBST(root.left, low, high);
    }

    return root.val + rangeSumBST(root.left, low, high) + rangeSumBST(root.right, low, high);
  }

  public static void main(String[] args) {

    T2 solution = new T2();

    TreeNode root = new TreeNode(10);

    root.left = new TreeNode(5);
    root.right = new TreeNode(15);

    root.left.left = new TreeNode(3);
    root.left.right = new TreeNode(7);

    root.right.right = new TreeNode(18);

    int result = solution.rangeSumBST(root, 7, 15);

    System.out.println(result);
  }
}
