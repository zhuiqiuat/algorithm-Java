import java.util.ArrayList;
import java.util.List;

public class P589 {
    class Node {
        public int val;
        public List<Node> children;

        public Node() {}

        public Node(int _val) {
            val = _val;
        }

        public Node(int _val, List<Node> _children) {
            val = _val;
            children = _children;
        }
    };

    public List<Integer> preorder(Node root) {
        List<Integer> ans = new ArrayList<>();
        if(root == null){
            return ans;
        }
        ans.add(root.val);
        for(int i = 0;i < root.children.size();i++){
            ans.addAll(preorder(root.children.get(i)));
        }
        return ans;
    }
}
