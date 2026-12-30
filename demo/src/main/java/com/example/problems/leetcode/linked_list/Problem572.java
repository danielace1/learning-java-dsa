package com.example.problems.leetcode.linked_list;

public class Problem572 {
    class Solution {
        public boolean isSubtree(TreeNode root, TreeNode subRoot) {
            if (root == null)
                return false;

            if (isSame(root, subRoot))
                return true;

            return isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
        }

        private boolean isSame(TreeNode root, TreeNode subRoot) {
            if (root == null && subRoot == null)
                return true;

            if (root == null || subRoot == null)
                return false;

            if (root.val != subRoot.val)
                return false;

            return isSame(root.left, subRoot.left) && isSame(root.right, subRoot.right);
        }
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}