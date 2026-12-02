import java.util.List;
import java.util.ArrayList;

class TreeNode {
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
 
class Solution {
    List<Integer> nodes = new ArrayList<>();

    public TreeNode balanceBST(TreeNode root) {
        traverse(root);
    
        return create(0, nodes.size() - 1);
    }

    void traverse(TreeNode n) {
        if (n != null) {
            traverse(n.left);
            nodes.add(n.val);
            traverse(n.right);
        }
    }

    TreeNode create(int l, int r) {
        if (l > r) return null;
        int mid = l + (r - l) / 2;
        TreeNode left = create(l, mid -1);
        TreeNode right = create(mid + 1, r);

        return new TreeNode(nodes.get(mid), left, right);
    }
}
