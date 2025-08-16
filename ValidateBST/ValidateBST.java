public class ValidateBST {
    static class TreeNode{ int val; TreeNode left,right; TreeNode(int v){val=v;} }
    public boolean isValidBST(TreeNode root){
        return valid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    private boolean valid(TreeNode n,long low,long high){
        if(n==null) return true;
        if(n.val<=low || n.val>=high) return false;
        return valid(n.left,low,n.val) && valid(n.right,n.val,high);
    }
}
