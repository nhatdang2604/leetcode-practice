package com.nhatdang2604.problem_515;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    private List<Integer> result = new ArrayList<>();
    private int currentDepth;

    public List<Integer> largestValues(TreeNode root) {
        dfs(root);
        return result;
    }

    private void dfs(TreeNode currentNode) {
        if (null == currentNode) {
            return;
        }

        if (currentDepth >= result.size()) {
            result.add(currentNode.val);
        } else {
            int alreadySet = result.get(currentDepth);
            result.set(currentDepth, Math.max(currentNode.val, alreadySet));
        }

        ++this.currentDepth;
        dfs(currentNode.left);
        dfs(currentNode.right);
        --this.currentDepth;
    }
}