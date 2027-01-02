import java.util.HashMap;
import java.util.Map;

public class P889 {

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

    Map<Integer,Integer> mp = new HashMap<>();

    private TreeNode build(int[] pre, int[] post, int l1, int r1, int l2, int r2){
        if(l1 > r1 || l2 > r2) return null;
        TreeNode now = new TreeNode();
        now.val = pre[l1];
        if(l1 == r1){
            return now;
        }
        int md = mp.get(pre[l1 + 1]);
        int ls = md - l2 + 1;
        int rs = r2 - md - 1;
        now.left = build(pre,post,l1 + 1,l1 + ls,l2,md);
        now.right = build(pre,post,r1 - rs + 1,r1,md + 1,r2 - 1);
        return now;
    }
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        for(int i = 0;i < postorder.length;i++){
            mp.put(postorder[i],i);
        }
        return build(preorder,postorder,0,preorder.length - 1,0, postorder.length - 1);
    }
}
