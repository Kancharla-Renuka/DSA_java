import java.util.*;
public class SerializeDeserializeBinaryTree {
    static class TreeNode{ int val; TreeNode left,right; TreeNode(int v){val=v;} }
    public String serialize(TreeNode root){
        StringBuilder sb=new StringBuilder();
        Deque<TreeNode> q=new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()){
            TreeNode n=q.poll();
            if(n==null){sb.append("null,"); continue;}
            sb.append(n.val).append(',');
            q.offer(n.left); q.offer(n.right);
        }
        return sb.toString();
    }
    public TreeNode deserialize(String data){
        String[] arr=data.split(",");
        if(arr.length==0 || arr[0].equals("null")) return null;
        TreeNode root=new TreeNode(Integer.parseInt(arr[0]));
        Deque<TreeNode> q=new ArrayDeque<>();
        q.offer(root);
        int i=1;
        while(!q.isEmpty() && i<arr.length){
            TreeNode cur=q.poll();
            if(i<arr.length && !arr[i].equals("null")){cur.left=new TreeNode(Integer.parseInt(arr[i])); q.offer(cur.left);} i++;
            if(i<arr.length && !arr[i].equals("null")){cur.right=new TreeNode(Integer.parseInt(arr[i])); q.offer(cur.right);} i++;
        }
        return root;
    }
}
