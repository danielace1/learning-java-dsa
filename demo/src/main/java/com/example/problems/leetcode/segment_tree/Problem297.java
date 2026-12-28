package com.example.problems.leetcode.segment_tree;

public class Problem297 {
    public class Codec {

        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            StringBuilder sb = new StringBuilder();
            doSerialize(root, sb);
            return sb.toString();
        }

        void doSerialize(TreeNode root, StringBuilder sb) {
            if (root == null) {
                sb.append("null").append(",");
                return;
            }
            sb.append(root.val).append(",");
            doSerialize(root.left, sb);
            doSerialize(root.right, sb);
        }

        int index = 0;

        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            index = 0;
            String[] arr = data.split(",");
            return buildTree(arr);
        }

        TreeNode buildTree(String[] arr) {
            if (arr[index].equals("null")) {
                index++;
                return null;
            }

            TreeNode node = new TreeNode(Integer.parseInt(arr[index++]));
            node.left = buildTree(arr);
            node.right = buildTree(arr);
            return node;
        }
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
    }
}
