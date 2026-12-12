public class P111 {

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

    int cnt = 0;

    public int minDepth(TreeNode root) {
        if(root == null){
            return cnt > 0 ? Integer.MAX_VALUE : 0;
        }
        cnt++;
        if(root.left == null && root.right == null){
            return 1;
        }
        return Math.min(minDepth(root.left),minDepth(root.right)) + 1;
    }

}
