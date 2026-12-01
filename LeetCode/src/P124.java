public class P124 {

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    int ans = Integer.MIN_VALUE;

    int dfs(TreeNode node){
        if(node == null){
            return 0;
        }
        int left = Math.max(0,dfs(node.left));
        int right = Math.max(0,dfs(node.right));
        ans = Math.max(ans,left + right + node.val);
        return Math.max(left,right) + node.val;
    }
    
    public int maxPathSum(TreeNode root) {
        if(root == null){
            return 0;
        }
        dfs(root);
        return ans;
    }
}
