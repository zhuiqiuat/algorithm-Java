import java.util.HashMap;
import java.util.Map;

public class P106 {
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

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        for(int i = 0;i < inorder.length;i++){
            mp.put(inorder[i],i);
        }
        return build(postorder,inorder,0,postorder.length - 1,0, inorder.length - 1);
    }
    private TreeNode build(int[] post, int[] in, int l1, int r1, int l2, int r2){
        if(l1 > r1 || l2 > r2) return null;
        TreeNode now = new TreeNode();
        now.val = post[r1];
        int md = mp.get(post[r1]);
        int ls = md - l2;
        int rs = r2 - md;
        now.left = build(post,in,l1,l1 + ls - 1,l2,md - 1);
        now.right = build(post,in,r1 - rs,r1 - 1,md + 1,r2);
        return now;
    }
}
