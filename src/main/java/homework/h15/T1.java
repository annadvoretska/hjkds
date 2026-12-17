package homework.h15;

// base
// https://leetcode.com/problems/invert-binary-tree/description/

public class T1 {

  static class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  public TreeNode invertTree(TreeNode root) {

    if (root == null) {
      return null;
    }

    TreeNode temp = root.left;
    root.left = root.right;
    root.right = temp;

    invertTree(root.left);
    invertTree(root.right);

    return root;
  }

  public static void main(String[] args) {

    T1 solution = new T1();

    TreeNode root = new TreeNode(4);

    root.left = new TreeNode(2);
    root.right = new TreeNode(7);

    root.left.left = new TreeNode(1);
    root.left.right = new TreeNode(3);

    root.right.left = new TreeNode(6);
    root.right.right = new TreeNode(9);

    solution.invertTree(root);

    System.out.println(root.left.val);
    System.out.println(root.right.val);
  }
}
