import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class P107 {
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

    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        if(root == null){
            return new ArrayList<>();
        }
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        while(!q.isEmpty()){
            int s = q.size();
            List<Integer> level = new ArrayList<>();
            while(s-- > 0){
                TreeNode now = q.poll();
                level.add(now.val);
                if(now.left != null){
                    q.add(now.left);
                }
                if(now.right != null){
                    q.add(now.right);
                }
            }
            res.add(level);
        }
        return res.reversed();
    }

}
