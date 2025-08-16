public class DiameterOfBinaryTree {
    static class TreeNode{ int val; TreeNode left,right; TreeNode(int v){val=v;} }
    private int ans;
    public int diameterOfBinaryTree(TreeNode root){
        ans=0; depth(root); return ans;
    }
    private int depth(TreeNode n){
        if(n==null) return 0;
        int l=depth(n.left), r=depth(n.right);
        ans=Math.max(ans,l+r);
        return Math.max(l,r)+1;
    }
}
