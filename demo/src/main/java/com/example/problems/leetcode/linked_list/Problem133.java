package com.example.problems.leetcode.linked_list;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Problem133 {
    class Solution {
        public Node cloneGraph(Node node) {
            if (node == null)
                return null;

            Map<Node, Node> map = new HashMap<>();

            return dfs(node, map);
        }

        private Node dfs(Node node, Map<Node, Node> map) {
            if (map.containsKey(node)) {
                return map.get(node);
            }

            Node curr = new Node(node.val);
            map.put(node, curr);

            for (Node nei : node.neighbors) {
                curr.neighbors.add(dfs(nei, map));
            }

            return curr;
        }
    }
}

class Node {
    public int val;
    public List<Node> neighbors;

    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }

    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }

    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}